package tr.namazsayaci;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;

/** Telefon açılınca sayacı kendiliğinden başlatır. */
public class BootReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        String a = intent.getAction();
        if (!Intent.ACTION_BOOT_COMPLETED.equals(a) && !Intent.ACTION_MY_PACKAGE_REPLACED.equals(a)) return;
        boolean on = context.getSharedPreferences("ayar", Context.MODE_PRIVATE).getBoolean("acik", false);
        if (on && Settings.canDrawOverlays(context)) {
            context.startForegroundService(new Intent(context, OverlayService.class));
        }
    }
}
