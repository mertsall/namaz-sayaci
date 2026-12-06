package tr.namazsayaci;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private Spinner city;
    private TextView info;
    private SharedPreferences prefs;
    private LinearLayout box;

    private void add(View v) {
        box.addView(v, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
    }

    private void heading(String text) {
        TextView t = new TextView(this);
        t.setText(text);
        t.setTextSize(18);
        t.setPadding(0, (int) (20 * getResources().getDisplayMetrics().density), 0, 0);
        add(t);
    }

    private void check(String text, String key) {
        CheckBox c = new CheckBox(this);
        c.setText(text);
        c.setChecked(prefs.getBoolean(key, false));
        c.setOnCheckedChangeListener((b, on) -> prefs.edit().putBoolean(key, on).apply());
        add(c);
    }

    /** Seçilince hemen kaydeden açılır liste. */
    private void picker(String title, String[] names, String key, int def) {
        TextView t = new TextView(this);
        t.setText(title);
        add(t);
        Spinner sp = new Spinner(this);
        sp.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, names));
        sp.setSelection(Math.max(0, Math.min(prefs.getInt(key, def), names.length - 1)));
        sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> p, View v, int pos, long id) {
                prefs.edit().putInt(key, pos).apply();
            }
            @Override public void onNothingSelected(AdapterView<?> p) { }
        });
        add(sp);
    }

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("ayar", MODE_PRIVATE);
        box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (20 * getResources().getDisplayMetrics().density);
        box.setPadding(pad, pad * 2, pad, pad);

        TextView label = new TextView(this);
        label.setText("Ezan Sayacı\nŞehrinizi seçin, sonra Başlat'a basın. Ayarlar anında uygulanır.");
        add(label);

        city = new Spinner(this);
        city.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, Times.LABELS));
        city.setSelection(Math.max(0, Times.indexOf(prefs.getString("il", "İstanbul"))));
        add(city);

        Button start = new Button(this);
        start.setText("Başlat");
        start.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Toast.makeText(this, "\"Diğer uygulamaların üzerinde göster\" iznini açın, geri dönüp Başlat'a basın.",
                    Toast.LENGTH_LONG).show();
                try {
                    startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:" + getPackageName())));
                } catch (Exception e) {
                    info.setText("Bu TV izin ekranını açamıyor. Bilgisayardan şunu çalıştırın:\n"
                        + "adb shell appops set tr.namazsayaci.tv SYSTEM_ALERT_WINDOW allow");
                }
                return;
            }
            prefs.edit().putString("il", (String) city.getSelectedItem()).putBoolean("acik", true).apply();
            startForegroundService(new Intent(this, OverlayService.class));
            refresh();
        });
        add(start);

        Button reset = new Button(this);
        reset.setText("Konumları sıfırla (sağ üst köşe)");
        reset.setOnClickListener(v -> {
            if (Settings.canDrawOverlays(this) && prefs.getBoolean("acik", false)) {
                startForegroundService(new Intent(this, OverlayService.class).putExtra("reset", true));
            } else {
                prefs.edit().remove("x").remove("y").remove("sx").remove("sy").apply();
            }
        });
        add(reset);

        Button stop = new Button(this);
        stop.setText("Durdur");
        stop.setOnClickListener(v -> {
            prefs.edit().putBoolean("acik", false).apply();
            stopService(new Intent(this, OverlayService.class));
            refresh();
        });
        add(stop);

        heading("Geri sayım");
        check("Geri sayımda saniyeyi göster", "saniye");
        picker("Geri sayım rengi", Style.COLOR_NAMES, "renk", 0);
        picker("Geri sayım boyutu", Style.SIZE_NAMES, "sayacBoyut", Style.NORMAL);

        heading("Saat ve gün (isteğe bağlı)");
        check("Saati göster", "saat");
        check("Saatin saniyesini göster", "saatSaniye");
        check("Günün adını göster (Pazartesi, Salı...)", "gun");
        picker("Gün adı nerede olsun?", new String[]{"Saatin yanında", "Saatin altında"}, "gunYeri", 0);
        picker("Saat rengi", Style.COLOR_NAMES, "saatRenk", 0);
        picker("Saat boyutu", Style.SIZE_NAMES, "saatBoyut", Style.NORMAL);

        info = new TextView(this);
        info.setPadding(0, pad, 0, 0);
        add(info);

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
        info.setText("Teşhis:\n"
            + "Son açılış sinyali: " + prefs.getString("son", "hiç gelmedi") + "\n"
            + "Servis son çalışma: " + prefs.getString("servis", "hiç çalışmadı") + "\n"
            + "Üstte gösterme izni: " + (Settings.canDrawOverlays(this) ? "var" : "yok"));
    }
}
