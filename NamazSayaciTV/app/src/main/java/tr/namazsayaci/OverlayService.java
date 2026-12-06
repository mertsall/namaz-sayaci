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

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/** Geri sayım ve (isteğe bağlı) saat/gün yazıları. İkisi de ekranda sürüklenir, konumları hatırlanır. */
public class OverlayService extends Service {
    private static final String[] DAYS = {"Pazar", "Pazartesi", "Salı", "Çarşamba", "Perşembe", "Cuma", "Cumartesi"};

    private final Handler handler = new Handler(Looper.getMainLooper());
    private WindowManager wm;
    private SharedPreferences prefs;
    private Box counter, clock;

    private int dp(float v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }

    /** Ekranda parmakla/kumandayla taşınabilen tek bir yazı penceresi. */
    private final class Box {
        final TextView view;
        final WindowManager.LayoutParams lp;
        final String keyX, keyY;
        boolean attached;
        int sig = -1;

        Box(String keyX, String keyY) {
            this.keyX = keyX;
            this.keyY = keyY;
            view = new TextView(OverlayService.this);
            view.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
            view.setFontFeatureSettings("tnum");
            view.setLetterSpacing(0.08f);
            view.setIncludeFontPadding(false);
            view.setGravity(Gravity.CENTER_HORIZONTAL);
            view.setPadding(dp(8), dp(6), dp(8), dp(6));   // tutması kolay olsun
            lp = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                    | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN
                    | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                PixelFormat.TRANSLUCENT);
            lp.gravity = Gravity.TOP | Gravity.START;
            lp.alpha = 1.0f;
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
                            prefs.edit().putInt(Box.this.keyX, lp.x).putInt(Box.this.keyY, lp.y).apply();
                            return true;
                    }
                    return false;
                }
            });
        }

        void measure() { view.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED); }

        /** Ekranın dışına taşmasın. */
        void fit() {
            if (!attached || view.getWidth() == 0) return;
            DisplayMetrics d = getResources().getDisplayMetrics();
            int x = Math.max(0, Math.min(lp.x, d.widthPixels - view.getWidth()));
            int y = Math.max(0, Math.min(lp.y, d.heightPixels - view.getHeight()));
            if (x != lp.x || y != lp.y) {
                lp.x = x;
                lp.y = y;
                wm.updateViewLayout(view, lp);
            }
        }

        /** Elle taşınmadıysa: sağ üst köşe (saat, geri sayımın hemen altı). */
        void autoPlace() {
            DisplayMetrics d = getResources().getDisplayMetrics();
            measure();
            int x = d.widthPixels - view.getMeasuredWidth() - dp(4);
            int y = dp(28);
            if (this == clock && counter != null) {
                counter.measure();
                y += counter.view.getMeasuredHeight() + dp(6);
            }
            if (x != lp.x || y != lp.y) {
                lp.x = x;
                lp.y = y;
                if (attached) wm.updateViewLayout(view, lp);
            }
        }

        void show() {
            if (prefs.contains(keyX)) {
                lp.x = prefs.getInt(keyX, 0);
                lp.y = prefs.getInt(keyY, 0);
            } else {
                autoPlace();
            }
            wm.addView(view, lp);
            attached = true;
        }

        void hide() {
            if (attached) wm.removeView(view);
            attached = false;
        }

        void style(int color, int size, int layoutKey) {
            int now = (color * 10 + size) * 8 + layoutKey;
            if (now == sig) return;
            sig = now;
            view.setTextColor(Style.color(color));
            view.setTextSize(Style.size(size));
        }
    }

    private String clockText(long now) {
        boolean time = prefs.getBoolean("saat", false), day = prefs.getBoolean("gun", false);
        String t = new SimpleDateFormat(prefs.getBoolean("saatSaniye", false) ? "HH:mm:ss" : "HH:mm", Locale.ROOT)
            .format(new Date(now));
        Calendar c = Calendar.getInstance();
        c.setTimeInMillis(now);
        String d = DAYS[c.get(Calendar.DAY_OF_WEEK) - 1];
        if (time && day) return prefs.getInt("gunYeri", 0) == 0 ? d + "  " + t : t + "\n" + d;
        return time ? t : d;
    }

    private final Runnable tick = new Runnable() {
        @Override public void run() {
            long now = System.currentTimeMillis();
            int city = Math.max(0, Times.indexOf(prefs.getString("il", "İstanbul")));
            boolean sec = prefs.getBoolean("saniye", false);

            counter.view.setText(Times.countdown(now, city, sec));
            counter.style(prefs.getInt("renk", 0), prefs.getInt("sayacBoyut", Style.NORMAL), sec ? 1 : 0);
            if (!prefs.contains(counter.keyX)) counter.autoPlace();
            counter.fit();

            boolean wantClock = prefs.getBoolean("saat", false) || prefs.getBoolean("gun", false);
            if (wantClock && clock == null) {
                clock = new Box("sx", "sy");
                clock.view.setText(clockText(now));
                clock.style(prefs.getInt("saatRenk", 0), prefs.getInt("saatBoyut", Style.NORMAL), 0);
                clock.show();
            } else if (!wantClock && clock != null) {
                clock.hide();
                clock = null;
            }
            if (clock != null) {
                clock.view.setText(clockText(now));
                int layout = (prefs.getBoolean("saat", false) ? 1 : 0) + (prefs.getBoolean("gun", false) ? 2 : 0)
                    + (prefs.getBoolean("saatSaniye", false) ? 4 : 0);
                clock.style(prefs.getInt("saatRenk", 0), prefs.getInt("saatBoyut", Style.NORMAL), layout & 7);
                if (!prefs.contains(clock.keyX)) clock.autoPlace();
                clock.fit();
            }
            handler.postDelayed(this, 1000 - now % 1000);
        }
    };

    @Override public IBinder onBind(Intent intent) { return null; }

    @Override public int onStartCommand(Intent intent, int flags, int startId) {
        prefs = getSharedPreferences("ayar", MODE_PRIVATE);
        NotificationChannel channel = new NotificationChannel("sayac", "Ezan Sayacı",
            NotificationManager.IMPORTANCE_MIN);
        getSystemService(NotificationManager.class).createNotificationChannel(channel);
        Notification note = new Notification.Builder(this, "sayac")
            .setSmallIcon(R.drawable.ic_notif).setContentTitle("Ezan Sayacı çalışıyor").build();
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
        if (reset) prefs.edit().remove("x").remove("y").remove("sx").remove("sy").apply();
        if (counter == null) {
            wm = getSystemService(WindowManager.class);
            counter = new Box("x", "y");
            counter.view.setText("00:00");
            counter.style(prefs.getInt("renk", 0), prefs.getInt("sayacBoyut", Style.NORMAL), 0);
            counter.show();
        } else if (reset) {
            counter.autoPlace();
            if (clock != null) clock.autoPlace();
        }
        handler.removeCallbacks(tick);
        tick.run();
        return START_STICKY;
    }

    @Override public void onDestroy() {
        handler.removeCallbacks(tick);
        if (counter != null) counter.hide();
        if (clock != null) clock.hide();
        counter = null;
        clock = null;
        super.onDestroy();
    }
}
