package tr.namazsayaci;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ServiceInfo;
import android.graphics.PixelFormat;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;

/** Sarı geri sayım. Parmakla istenen yere sürüklenir, konum hatırlanır. */
public class OverlayService extends Service {
    private final Handler handler = new Handler(Looper.getMainLooper());
    private TextView view;
    private WindowManager wm;
    private WindowManager.LayoutParams lp;
    private SharedPreferences prefs;
    private int sig = -1;

    private final Runnable tick = new Runnable() {
        @Override public void run() {
            long now = System.currentTimeMillis();
            int city = Math.max(0, Times.indexOf(prefs.getString("il", "İstanbul")));
            view.setText(Times.countdown(now, city, prefs.getBoolean("saniye", false)));
            style();
            fit();
            handler.postDelayed(this, 1000 - now % 1000);
        }
    };

    @Override public IBinder onBind(Intent intent) { return null; }

    private int dp(float v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }

    /** Ekranın dışına taşmasın (döndürme, ekran değişimi). */
    private void fit() {
        if (view == null || view.getWidth() == 0) return;
        DisplayMetrics d = getResources().getDisplayMetrics();
        int x = Math.max(0, Math.min(lp.x, d.widthPixels - view.getWidth()));
        int y = Math.max(0, Math.min(lp.y, d.heightPixels - view.getHeight()));
        if (x != lp.x || y != lp.y) {
            lp.x = x;
            lp.y = y;
            wm.updateViewLayout(view, lp);
        }
    }

    /** Renk, boyut veya saniye seçimi değişince uygular. */
    private void style() {
        int color = prefs.getInt("renk", 0), size = prefs.getInt("boyut", 0);
        int now = (color * 10 + size) * 2 + (prefs.getBoolean("saniye", false) ? 1 : 0);
        if (now == sig) return;
        sig = now;
        view.setTextColor(Style.color(color));
        view.setTextSize(Style.size(size));
        if (!prefs.contains("x")) {      // elle taşınmadıysa sağ üst köşede kalsın
            defaultPosition();
            wm.updateViewLayout(view, lp);
        }
    }

    private void defaultPosition() {
        DisplayMetrics d = getResources().getDisplayMetrics();
        view.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);
        lp.x = d.widthPixels - view.getMeasuredWidth() - dp(4);
        lp.y = dp(28);
    }

    @Override public int onStartCommand(Intent intent, int flags, int startId) {
        prefs = getSharedPreferences("ayar", MODE_PRIVATE);
        NotificationChannel channel = new NotificationChannel("sayac", "Namaz Sayacı",
            NotificationManager.IMPORTANCE_MIN);
        getSystemService(NotificationManager.class).createNotificationChannel(channel);
        Notification note = new Notification.Builder(this, "sayac")
            .setSmallIcon(R.drawable.icon).setContentTitle("Namaz Sayacı çalışıyor").build();
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(1, note, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE);
        } else {
            startForeground(1, note);
        }
        Log.put(this, "servis", "sayaç servisi çalıştı");

        if (!Settings.canDrawOverlays(this)) {
            stopSelf();
            return START_NOT_STICKY;
        }
        boolean reset = intent != null && intent.getBooleanExtra("reset", false);
        if (view == null) {
            wm = getSystemService(WindowManager.class);
            view = new TextView(this);
            view.setTextColor(Style.color(prefs.getInt("renk", 0)));   // kontursuz
            view.setTextSize(Style.size(prefs.getInt("boyut", 0)));
            view.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
            view.setFontFeatureSettings("tnum");
            view.setLetterSpacing(0.08f);
            view.setIncludeFontPadding(false);
            view.setPadding(dp(8), dp(6), dp(8), dp(6));   // parmakla tutması kolay olsun
            view.setText("00:00");

            lp = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                    | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN
                    | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                PixelFormat.TRANSLUCENT);
            lp.gravity = Gravity.TOP | Gravity.START;
            lp.alpha = 1.0f;
            if (prefs.contains("x") && !reset) {
                lp.x = prefs.getInt("x", 0);
                lp.y = prefs.getInt("y", 0);
            } else {
                defaultPosition();
            }
            view.setOnTouchListener(new View.OnTouchListener() {
                private int startX, startY;
                private float downX, downY;

                @Override public boolean onTouch(View v, MotionEvent e) {
                    switch (e.getActionMasked()) {
                        case MotionEvent.ACTION_DOWN:
                            startX = lp.x; startY = lp.y;
                            downX = e.getRawX(); downY = e.getRawY();
                            return true;
                        case MotionEvent.ACTION_MOVE:
                            lp.x = startX + (int) (e.getRawX() - downX);
                            lp.y = startY + (int) (e.getRawY() - downY);
                            wm.updateViewLayout(view, lp);
                            fit();
                            return true;
                        case MotionEvent.ACTION_UP:
                        case MotionEvent.ACTION_CANCEL:
                            prefs.edit().putInt("x", lp.x).putInt("y", lp.y).apply();
                            return true;
                    }
                    return false;
                }
            });
            wm.addView(view, lp);
        } else if (reset) {
            prefs.edit().remove("x").remove("y").apply();
            defaultPosition();
            wm.updateViewLayout(view, lp);
        }
        handler.removeCallbacks(tick);
        tick.run();
        return START_STICKY;
    }

    @Override public void onDestroy() {
        handler.removeCallbacks(tick);
        if (view != null) wm.removeView(view);
        view = null;
        super.onDestroy();
    }
}
