package tr.namazsayaci;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.graphics.PixelFormat;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.Settings;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.TextView;

/** Sağ üst köşedeki sarı geri sayım. Dokunuşları alttaki uygulamaya geçirir. */
public class OverlayService extends Service {
    private final Handler handler = new Handler(Looper.getMainLooper());
    private TextView view;

    private final Runnable tick = new Runnable() {
        @Override public void run() {
            long now = System.currentTimeMillis();
            int city = Math.max(0, Times.indexOf(
                getSharedPreferences("ayar", MODE_PRIVATE).getString("il", "İstanbul")));
            view.setText(Times.countdown(now, city));
            handler.postDelayed(this, 1000 - now % 1000);
        }
    };

    @Override public IBinder onBind(Intent intent) { return null; }

    @Override public int onStartCommand(Intent intent, int flags, int startId) {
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

        if (!Settings.canDrawOverlays(this)) {
            stopSelf();
            return START_NOT_STICKY;
        }
        if (view == null) {
            view = new TextView(this);
            view.setTextColor(0xFFFFD700);   // sarı, kontursuz
            view.setTextSize(14);
            view.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
            view.setFontFeatureSettings("tnum");
            view.setLetterSpacing(0.08f);
            view.setIncludeFontPadding(false);

            WindowManager.LayoutParams p = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                    | WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
                    | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                PixelFormat.TRANSLUCENT);
            p.gravity = Gravity.TOP | Gravity.END;
            float d = getResources().getDisplayMetrics().density;
            p.x = (int) (8 * d);
            p.y = (int) (28 * d);            // durum çubuğunun hemen altı
            p.alpha = 0.8f;                  // Android 12+ dokunuş geçirmek için en çok 0.8
            getSystemService(WindowManager.class).addView(view, p);
        }
        handler.removeCallbacks(tick);
        tick.run();
        return START_STICKY;
    }

    @Override public void onDestroy() {
        handler.removeCallbacks(tick);
        if (view != null) getSystemService(WindowManager.class).removeView(view);
        view = null;
        super.onDestroy();
    }
}
