package tr.namazsayaci;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** Küçük teşhis kaydı: telefon açılınca ne olduğunu ana ekranda gösterir. */
final class Log {
    static String now() { return new SimpleDateFormat("dd.MM HH:mm:ss", Locale.ROOT).format(new Date()); }

    static void put(Context c, String key, String text) {
        c.getSharedPreferences("ayar", Context.MODE_PRIVATE).edit().putString(key, now() + "  " + text).apply();
    }
}
