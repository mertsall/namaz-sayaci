package tr.namazsayaci;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private Spinner city;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        SharedPreferences prefs = getSharedPreferences("ayar", MODE_PRIVATE);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (24 * getResources().getDisplayMetrics().density);
        box.setPadding(pad, pad * 3, pad, pad);

        TextView label = new TextView(this);
        label.setText("İlinizi seçin, sonra Başlat'a basın.");
        box.addView(label);

        city = new Spinner(this);
        city.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, Times.CITIES));
        city.setSelection(Math.max(0, Times.indexOf(prefs.getString("il", "İstanbul"))));
        box.addView(city);

        Button start = new Button(this);
        start.setText("Başlat");
        start.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Toast.makeText(this, "\"Diğer uygulamaların üzerinde göster\" iznini açın, geri dönüp Başlat'a basın.",
                    Toast.LENGTH_LONG).show();
                startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName())));
                return;
            }
            prefs.edit().putString("il", (String) city.getSelectedItem()).putBoolean("acik", true).apply();
            startForegroundService(new Intent(this, OverlayService.class));
        });
        box.addView(start);

        Button stop = new Button(this);
        stop.setText("Durdur");
        stop.setOnClickListener(v -> {
            prefs.edit().putBoolean("acik", false).apply();
            stopService(new Intent(this, OverlayService.class));
        });
        box.addView(stop);
        setContentView(box);

        if (Build.VERSION.SDK_INT >= 33) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
        }
    }
}
