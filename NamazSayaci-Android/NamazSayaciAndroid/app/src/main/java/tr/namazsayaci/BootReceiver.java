package tr.namazsayaci;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;

/** Telefon açılınca sayacı kendiliğinden başlatır ve ne olduğunu kaydeder. */
public class BootReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        String action = intent.getAction() == null ? "?" : intent.getAction();
        String short_ = action.substring(action.lastIndexOf('.') + 1);
        String result;
        try {
            if (!context.getSharedPreferences("ayar", Context.MODE_PRIVATE).getBoolean("acik", false)) {
                result = "kapalı (Başlat'a basılmamış)";
            } else if (!Settings.canDrawOverlays(context)) {
                result = "\"üstte göster\" izni yok";
            } else {
                context.startForegroundService(new Intent(context, OverlayService.class));
                result = "başlatma isteği gönderildi";
            }
        } catch (Throwable t) {
            result = "HATA: " + t;
        }
        Log.put(context, "son", short_ + " → " + result);
    }
}
