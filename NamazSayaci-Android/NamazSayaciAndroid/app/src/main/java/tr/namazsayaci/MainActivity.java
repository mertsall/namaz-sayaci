package tr.namazsayaci;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private Spinner city;
    private TextView info;
    private SharedPreferences prefs;

    private void add(LinearLayout box, android.view.View v) {
        box.addView(v, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
    }

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("ayar", MODE_PRIVATE);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (20 * getResources().getDisplayMetrics().density);
        box.setPadding(pad, pad * 2, pad, pad);

        TextView label = new TextView(this);
        label.setText("Ülke ve şehrinizi seçin (önce 81 il, sonra diğer ülkeler), sonra Başlat'a basın. "
            + "Sayacı ekranda parmağınızla istediğiniz yere sürükleyebilirsiniz.");
        add(box, label);

        city = new Spinner(this);
        city.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, Times.LABELS));
        city.setSelection(Math.max(0, Times.indexOf(prefs.getString("il", "İstanbul"))));
        add(box, city);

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
            refresh();
        });
        add(box, start);

        Button reset = new Button(this);
        reset.setText("Konumu sıfırla (sağ üst köşe)");
        reset.setOnClickListener(v -> {
            if (Settings.canDrawOverlays(this) && prefs.getBoolean("acik", false)) {
                startForegroundService(new Intent(this, OverlayService.class).putExtra("reset", true));
            } else {
                prefs.edit().remove("x").remove("y").apply();
            }
        });
        add(box, reset);

        Button stop = new Button(this);
        stop.setText("Durdur");
        stop.setOnClickListener(v -> {
            prefs.edit().putBoolean("acik", false).apply();
            stopService(new Intent(this, OverlayService.class));
            refresh();
        });
        add(box, stop);

        info = new TextView(this);
        info.setPadding(0, pad, 0, 0);
        add(box, info);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(box);
        setContentView(scroll);

        if (Build.VERSION.SDK_INT >= 33) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
        }
    }

    @Override protected void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        info.setText("Teşhis (telefon açılınca otomatik başlamazsa bu iki satırı yazıp gönderin):\n"
            + "Son açılış sinyali: " + prefs.getString("son", "hiç gelmedi") + "\n"
            + "Sayaç servisi son çalışma: " + prefs.getString("servis", "hiç çalışmadı") + "\n"
            + "Üstte gösterme izni: " + (Settings.canDrawOverlays(this) ? "var" : "yok"));
    }
}
