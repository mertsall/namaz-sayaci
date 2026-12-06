package tr.namazsayaci;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;

/** Vakit hesabı: Diyanet yöntemi, Windows sürümüyle aynı. */
final class Times {
    static final ZoneOffset TR = ZoneOffset.ofHours(3);
    static final String[] CITIES = {"Adana","Adıyaman","Afyonkarahisar","Ağrı","Aksaray","Amasya","Ankara","Antalya","Ardahan","Artvin","Aydın","Balıkesir","Bartın","Batman","Bayburt","Bilecik","Bingöl","Bitlis","Bolu","Burdur","Bursa","Çanakkale","Çankırı","Çorum","Denizli","Diyarbakır","Düzce","Edirne","Elazığ","Erzincan","Erzurum","Eskişehir","Gaziantep","Giresun","Gümüşhane","Hakkari","Hatay","Iğdır","Isparta","İstanbul","İzmir","Kahramanmaraş","Karabük","Karaman","Kars","Kastamonu","Kayseri","Kırıkkale","Kırklareli","Kırşehir","Kilis","Kocaeli","Konya","Kütahya","Malatya","Manisa","Mardin","Mersin","Muğla","Muş","Nevşehir","Niğde","Ordu","Osmaniye","Rize","Sakarya","Samsun","Siirt","Sinop","Sivas","Şanlıurfa","Şırnak","Tekirdağ","Tokat","Trabzon","Tunceli","Uşak","Van","Yalova","Yozgat","Zonguldak"};
    private static final double[][] COORDS = {{37.00,35.32},{37.76,38.28},{38.76,30.54},{39.72,43.05},{38.37,34.03},{40.65,35.83},{39.93,32.86},{36.89,30.70},{41.11,42.70},{41.18,41.82},{37.85,27.84},{39.65,27.88},{41.64,32.34},{37.88,41.13},{40.26,40.23},{40.14,29.98},{38.89,40.50},{38.40,42.11},{40.74,31.61},{37.72,30.29},{40.19,29.06},{40.15,26.41},{40.60,33.62},{40.55,34.95},{37.78,29.09},{37.91,40.23},{40.84,31.16},{41.68,26.56},{38.68,39.22},{39.75,39.49},{39.90,41.27},{39.78,30.52},{37.07,37.38},{40.91,38.39},{40.46,39.48},{37.57,43.74},{36.20,36.16},{39.92,44.04},{37.76,30.55},{41.0082,28.9784},{38.42,27.14},{37.58,36.93},{41.20,32.63},{37.18,33.22},{40.60,43.10},{41.38,33.78},{38.73,35.48},{39.85,33.51},{41.73,27.22},{39.15,34.16},{36.72,37.12},{40.77,29.92},{37.87,32.48},{39.42,29.98},{38.35,38.31},{38.61,27.43},{37.31,40.74},{36.80,34.63},{37.22,28.36},{38.73,41.49},{38.62,34.71},{37.97,34.68},{40.98,37.88},{37.07,36.25},{41.02,40.52},{40.77,30.40},{41.29,36.33},{37.93,41.94},{42.03,35.15},{39.75,37.02},{37.17,38.79},{37.52,42.46},{40.98,27.51},{40.31,36.55},{41.00,39.72},{39.11,39.55},{38.68,29.41},{38.49,43.38},{40.65,29.28},{39.82,34.81},{41.45,31.79}};
    /** Yayımlanan İstanbul vakitleri. */
    private static final String[] TABLE = {
        "2026-12-01 0631 0802 1258 1522 1744 1909",
        "2026-12-02 0632 0803 1258 1522 1743 1909",
        "2026-12-03 0633 0804 1259 1522 1743 1909",
        "2026-12-04 0634 0805 1259 1522 1743 1909",
        "2026-12-05 0635 0806 1259 1522 1743 1909",
        "2026-12-06 0636 0807 1300 1522 1743 1909",
        "2026-12-07 0637 0808 1300 1522 1743 1909",
        "2026-12-08 0637 0809 1301 1522 1743 1909",
        "2026-12-09 0638 0810 1301 1522 1743 1909",
        "2026-12-10 0639 0811 1302 1522 1743 1909",
        "2026-12-11 0640 0812 1302 1522 1743 1909",
        "2026-12-12 0640 0812 1303 1522 1743 1909",
        "2026-12-13 0641 0813 1303 1522 1743 1909",
        "2026-12-14 0642 0814 1304 1522 1743 1910",
        "2026-12-15 0642 0815 1304 1523 1743 1910",
        "2026-12-16 0643 0815 1304 1523 1744 1910",
        "2026-12-17 0644 0816 1305 1523 1744 1911",
        "2026-12-18 0644 0817 1305 1524 1744 1911",
        "2026-12-19 0645 0817 1306 1524 1745 1911",
        "2026-12-20 0645 0818 1306 1525 1745 1912",
        "2026-12-21 0646 0818 1307 1525 1746 1912",
        "2026-12-22 0647 0819 1307 1526 1746 1913",
        "2026-12-23 0647 0819 1308 1526 1747 1913",
        "2026-12-24 0647 0820 1308 1527 1747 1914",
        "2026-12-25 0648 0820 1309 1527 1748 1914",
        "2026-12-26 0648 0821 1309 1528 1748 1915",
        "2026-12-27 0649 0821 1310 1528 1749 1916",
        "2026-12-28 0649 0821 1310 1529 1750 1916",
        "2026-12-29 0649 0821 1311 1530 1750 1917",
        "2026-12-30 0650 0822 1311 1530 1751 1918",
        "2026-12-31 0650 0822 1312 1531 1752 1918",
        "2027-01-01 0650 0822 1312 1532 1753 1919",
        "2027-01-02 0650 0822 1313 1533 1754 1920"};

    static int indexOf(String name) {
        for (int i = 0; i < CITIES.length; i++) if (CITIES[i].equals(name)) return i;
        return -1;
    }

    private static double[] sun(double jd) {
        double d = jd - 2451545.0;
        double g = Math.toRadians((357.529 + 0.98560028 * d) % 360);
        double q = (280.459 + 0.98564736 * d) % 360;
        double l = Math.toRadians((q + 1.915 * Math.sin(g) + 0.020 * Math.sin(2 * g)) % 360);
        double e = Math.toRadians(23.439 - 0.00000036 * d);
        double ra = Math.toDegrees(Math.atan2(Math.cos(e) * Math.sin(l), Math.cos(l))) / 15;
        double eqt = (q / 15 - ra + 48) % 24;
        if (eqt > 12) eqt -= 24;
        return new double[]{Math.toDegrees(Math.asin(Math.sin(e) * Math.sin(l))), eqt};
    }

    private static double noon(double jd0, double lng, double h) {
        return 12 - sun(jd0 + h / 24)[1] + 3 - lng / 15;
    }

    /** alt NaN ise ikindi açısı kullanılır. */
    private static double at(double jd0, double lat, double lng, double h, double alt, int dir) {
        for (int i = 0; i < 3; i++) {
            double dec = sun(jd0 + h / 24)[0];
            double a = Double.isNaN(alt)
                ? Math.toDegrees(Math.atan(1 / (1 + Math.tan(Math.toRadians(Math.abs(lat - dec)))))) : alt;
            double c = (Math.sin(Math.toRadians(a)) - Math.sin(Math.toRadians(lat)) * Math.sin(Math.toRadians(dec)))
                / (Math.cos(Math.toRadians(lat)) * Math.cos(Math.toRadians(dec)));
            h = noon(jd0, lng, h) + dir * Math.toDegrees(Math.acos(c)) / 15;
        }
        return h;
    }

    /** Günün altı vakti, epoch saniyesi. */
    static long[] forDay(LocalDate day, int city) {
        long midnight = day.atStartOfDay(TR).toEpochSecond();
        long[] out = new long[6];
        if (CITIES[city].equals("İstanbul")) {
            for (String row : TABLE) {
                if (!row.startsWith(day.toString())) continue;
                String[] f = row.split(" ");
                for (int i = 0; i < 6; i++) {
                    int v = Integer.parseInt(f[i + 1]);
                    out[i] = midnight + (v / 100) * 3600L + (v % 100) * 60L;
                }
                return out;
            }
        }
        double lat = COORDS[city][0], lng = COORDS[city][1];
        double jd0 = day.atStartOfDay(ZoneOffset.UTC).toEpochSecond() / 86400.0 + 2440587.5 - lng / 360;
        double[] h = {
            at(jd0, lat, lng, 5, -18, -1),
            at(jd0, lat, lng, 6, -0.833, -1) - 7.0 / 60,
            noon(jd0, lng, 12) + 5.0 / 60,
            at(jd0, lat, lng, 15, Double.NaN, 1) + 4.0 / 60,
            at(jd0, lat, lng, 18, -0.833, 1) + 7.0 / 60,
            at(jd0, lat, lng, 19, -17, 1)
        };
        for (int i = 0; i < 6; i++) out[i] = midnight + Math.round(h[i] * 60) * 60;
        return out;
    }

    /** Sıradaki vakte kalan süre, "SS:DD:ss". */
    static String countdown(long nowMillis, int city) {
        LocalDate day = Instant.ofEpochMilli(nowMillis).atOffset(TR).toLocalDate();
        long now = nowMillis / 1000;
        long next = 0;
        for (long t : forDay(day, city)) {
            if (t > now) { next = t; break; }
        }
        if (next == 0) next = forDay(day.plusDays(1), city)[0];
        long s = next - now;
        return String.format(java.util.Locale.ROOT, "%02d:%02d:%02d", s / 3600, s / 60 % 60, s % 60);
    }
}
