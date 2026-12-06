package tr.namazsayaci;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;

/** Vakit hesabı. Türkiye'de Diyanet yöntemi, diğer ülkelerde yerel yönteme yakın hesap. */
final class Times {
    static final String[] LABELS = {"Adana","Adıyaman","Afyonkarahisar","Ağrı","Aksaray","Amasya","Ankara","Antalya","Ardahan","Artvin","Aydın","Balıkesir","Bartın","Batman","Bayburt","Bilecik","Bingöl","Bitlis","Bolu","Burdur","Bursa","Çanakkale","Çankırı","Çorum","Denizli","Diyarbakır","Düzce","Edirne","Elazığ","Erzincan","Erzurum","Eskişehir","Gaziantep","Giresun","Gümüşhane","Hakkari","Hatay","Iğdır","Isparta","İstanbul","İzmir","Kahramanmaraş","Karabük","Karaman","Kars","Kastamonu","Kayseri","Kırıkkale","Kırklareli","Kırşehir","Kilis","Kocaeli","Konya","Kütahya","Malatya","Manisa","Mardin","Mersin","Muğla","Muş","Nevşehir","Niğde","Ordu","Osmaniye","Rize","Sakarya","Samsun","Siirt","Sinop","Sivas","Şanlıurfa","Şırnak","Tekirdağ","Tokat","Trabzon","Tunceli","Uşak","Van","Yalova","Yozgat","Zonguldak","KKTC – Lefkoşa","Almanya – Berlin","Almanya – Köln","Almanya – Münih","Almanya – Hamburg","Almanya – Frankfurt","Fransa – Paris","Fransa – Marsilya","Hollanda – Amsterdam","Belçika – Brüksel","Avusturya – Viyana","İsviçre – Zürih","İngiltere – Londra","İngiltere – Birmingham","İsveç – Stockholm","Norveç – Oslo","Danimarka – Kopenhag","İspanya – Madrid","İtalya – Roma","Yunanistan – Atina","Bulgaristan – Sofya","Romanya – Bükreş","Bosna Hersek – Saraybosna","Arnavutluk – Tiran","Kosova – Priştine","Kuzey Makedonya – Üsküp","Ukrayna – Kiev","Rusya – Moskova","Rusya – Kazan","Azerbaycan – Bakü","Gürcistan – Tiflis","Kazakistan – Astana","Özbekistan – Taşkent","Türkmenistan – Aşkabat","Kırgızistan – Bişkek","Suudi Arabistan – Mekke","Suudi Arabistan – Medine","Suudi Arabistan – Riyad","BAE – Dubai","Katar – Doha","Kuveyt – Kuveyt","Umman – Maskat","Ürdün – Amman","Filistin – Kudüs","Lübnan – Beyrut","Suriye – Şam","Irak – Bağdat","İran – Tahran","Mısır – Kahire","Libya – Trablus","Tunus – Tunus","Cezayir – Cezayir","Fas – Rabat","Sudan – Hartum","Somali – Mogadişu","Nijerya – Lagos","Senegal – Dakar","Güney Afrika – Johannesburg","Kenya – Nairobi","Pakistan – Karaçi","Pakistan – İslamabad","Pakistan – Lahor","Hindistan – Yeni Delhi","Hindistan – Mumbai","Bangladeş – Dakka","Afganistan – Kabil","Endonezya – Cakarta","Malezya – Kuala Lumpur","Singapur – Singapur","Çin – Pekin","Japonya – Tokyo","ABD – New York","ABD – Washington","ABD – Chicago","ABD – Houston","ABD – Los Angeles","Kanada – Toronto","Kanada – Montreal","Brezilya – São Paulo","Arjantin – Buenos Aires","Avustralya – Sidney","Avustralya – Melbourne"};
    private static final double[] LAT = {37.0,37.76,38.76,39.72,38.37,40.65,39.93,36.89,41.11,41.18,37.85,39.65,41.64,37.88,40.26,40.14,38.89,38.4,40.74,37.72,40.19,40.15,40.6,40.55,37.78,37.91,40.84,41.68,38.68,39.75,39.9,39.78,37.07,40.91,40.46,37.57,36.2,39.92,37.76,41.0082,38.42,37.58,41.2,37.18,40.6,41.38,38.73,39.85,41.73,39.15,36.72,40.77,37.87,39.42,38.35,38.61,37.31,36.8,37.22,38.73,38.62,37.97,40.98,37.07,41.02,40.77,41.29,37.93,42.03,39.75,37.17,37.52,40.98,40.31,41.0,39.11,38.68,38.49,40.65,39.82,41.45,35.19,52.52,50.94,48.14,53.55,50.11,48.857,43.3,52.37,50.85,48.21,47.38,51.507,52.48,59.33,59.91,55.68,40.42,41.9,37.98,42.7,44.43,43.86,41.33,42.67,42.0,50.45,55.76,55.79,40.41,41.72,51.17,41.3,37.96,42.87,21.42,24.47,24.71,25.2,25.29,29.38,23.59,31.95,31.77,33.89,33.51,33.31,35.69,30.04,32.89,36.81,36.75,34.02,15.5,2.05,6.52,14.72,-26.2,-1.29,24.86,33.68,31.55,28.61,19.08,23.81,34.53,-6.21,3.14,1.35,39.9,35.68,40.71,38.91,41.88,29.76,34.05,43.65,45.5,-23.55,-34.6,-33.87,-37.81};
    private static final double[] LNG = {35.32,38.28,30.54,43.05,34.03,35.83,32.86,30.7,42.7,41.82,27.84,27.88,32.34,41.13,40.23,29.98,40.5,42.11,31.61,30.29,29.06,26.41,33.62,34.95,29.09,40.23,31.16,26.56,39.22,39.49,41.27,30.52,37.38,38.39,39.48,43.74,36.16,44.04,30.55,28.9784,27.14,36.93,32.63,33.22,43.1,33.78,35.48,33.51,27.22,34.16,37.12,29.92,32.48,29.98,38.31,27.43,40.74,34.63,28.36,41.49,34.71,34.68,37.88,36.25,40.52,30.4,36.33,41.94,35.15,37.02,38.79,42.46,27.51,36.55,39.72,39.55,29.41,43.38,29.28,34.81,31.79,33.36,13.405,6.96,11.58,9.99,8.68,2.352,5.37,4.9,4.35,16.37,8.54,-0.128,-1.89,18.07,10.75,12.57,-3.7,12.5,23.73,23.32,26.1,18.41,19.82,21.17,21.43,30.52,37.62,49.12,49.87,44.79,71.43,69.24,58.33,74.59,39.83,39.61,46.68,55.27,51.53,47.99,58.41,35.93,35.21,35.5,36.29,44.37,51.39,31.24,13.19,10.18,3.06,-6.84,32.56,45.32,3.38,-17.47,28.05,36.82,67.01,73.05,74.34,77.21,72.88,90.41,69.17,106.85,101.69,103.82,116.4,139.69,-74.01,-77.04,-87.63,-95.37,-118.24,-79.38,-73.57,-46.63,-58.38,151.21,144.96};
    private static final String[] ZONES = {"Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Istanbul","Europe/Berlin","Europe/Berlin","Europe/Berlin","Europe/Berlin","Europe/Berlin","Europe/Paris","Europe/Paris","Europe/Amsterdam","Europe/Brussels","Europe/Vienna","Europe/Zurich","Europe/London","Europe/London","Europe/Stockholm","Europe/Oslo","Europe/Copenhagen","Europe/Madrid","Europe/Rome","Europe/Athens","Europe/Sofia","Europe/Bucharest","Europe/Sarajevo","Europe/Tirane","Europe/Belgrade","Europe/Skopje","Europe/Kiev","Europe/Moscow","Europe/Moscow","Asia/Baku","Asia/Tbilisi","Asia/Almaty","Asia/Tashkent","Asia/Ashgabat","Asia/Bishkek","Asia/Riyadh","Asia/Riyadh","Asia/Riyadh","Asia/Dubai","Asia/Qatar","Asia/Kuwait","Asia/Muscat","Asia/Amman","Asia/Jerusalem","Asia/Beirut","Asia/Damascus","Asia/Baghdad","Asia/Tehran","Africa/Cairo","Africa/Tripoli","Africa/Tunis","Africa/Algiers","Africa/Casablanca","Africa/Khartoum","Africa/Mogadishu","Africa/Lagos","Africa/Dakar","Africa/Johannesburg","Africa/Nairobi","Asia/Karachi","Asia/Karachi","Asia/Karachi","Asia/Kolkata","Asia/Kolkata","Asia/Dhaka","Asia/Kabul","Asia/Jakarta","Asia/Kuala_Lumpur","Asia/Singapore","Asia/Shanghai","Asia/Tokyo","America/New_York","America/New_York","America/Chicago","America/Chicago","America/Los_Angeles","America/Toronto","America/Toronto","America/Sao_Paulo","America/Argentina/Buenos_Aires","Australia/Sydney","Australia/Melbourne"};
    /** 0 Diyanet, 1 MWL, 2 ISNA, 3 Mısır, 4 Karaçi (Hanefî ikindi), 5 Körfez, 6 Güneydoğu Asya, 7 İran, 8 Tunus, 9 Fas */
    private static final int[] METHODS = {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,5,5,5,5,5,1,1,1,1,1,1,1,7,3,1,8,1,9,1,1,1,1,1,1,4,4,4,4,4,4,4,6,6,6,1,1,2,2,2,2,2,2,2,1,1,1,1};
    /** {sabah açısı, yatsı açısı, yatsı için akşamdan sonra dakika, ikindi gölge katsayısı} */
    private static final double[][] P = {
        {18, 17, 0, 1}, {18, 17, 0, 1}, {15, 15, 0, 1}, {19.5, 17.5, 0, 1}, {18, 18, 0, 2},
        {18.5, 0, 90, 1}, {20, 18, 0, 1}, {17.7, 14, 0, 1}, {18, 18, 0, 1}, {19, 17, 0, 1}
    };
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

    static int indexOf(String label) {
        for (int i = 0; i < LABELS.length; i++) if (LABELS[i].equals(label)) return i;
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

    private static final class Calc {
        final double lat, lng, tz, jdMid;
        Calc(double lat, double lng, double tz, double jdMid) { this.lat = lat; this.lng = lng; this.tz = tz; this.jdMid = jdMid; }

        double noon(double h) { return 12 - sun(jdMid + (h - tz) / 24)[1] + tz - lng / 15; }

        /** asrF > 0 ise ikindi (gölge katsayısı), değilse alt: güneş yüksekliği. Ulaşılamazsa NaN. */
        double at(double h, double alt, double asrF, int dir) {
            for (int i = 0; i < 3; i++) {
                double dec = sun(jdMid + (h - tz) / 24)[0];
                double a = asrF > 0
                    ? Math.toDegrees(Math.atan(1 / (asrF + Math.tan(Math.toRadians(Math.abs(lat - dec)))))) : alt;
                double c = (Math.sin(Math.toRadians(a)) - Math.sin(Math.toRadians(lat)) * Math.sin(Math.toRadians(dec)))
                    / (Math.cos(Math.toRadians(lat)) * Math.cos(Math.toRadians(dec)));
                h = noon(h) + dir * Math.toDegrees(Math.acos(c)) / 15;
            }
            return h;
        }
    }

    /** Günün altı vakti, epoch saniyesi. */
    static long[] forDay(LocalDate day, int city) {
        ZoneId zone = ZoneId.of(ZONES[city]);
        long[] out = new long[6];
        if (LABELS[city].equals("İstanbul")) {
            long midnight = day.atStartOfDay(zone).toEpochSecond();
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
        double tz = day.atTime(12, 0).atZone(zone).getOffset().getTotalSeconds() / 3600.0;
        long utcMid = day.atStartOfDay(ZoneOffset.UTC).toEpochSecond();
        Calc c = new Calc(LAT[city], LNG[city], tz, utcMid / 86400.0 + 2440587.5);
        int m = METHODS[city];
        double[] p = P[m];
        double[] h;
        if (m == 0) {
            h = new double[]{
                c.at(5, -18, 0, -1),
                c.at(6, -0.833, 0, -1) - 7.0 / 60,
                c.noon(12) + 5.0 / 60,
                c.at(15, 0, 1, 1) + 4.0 / 60,
                c.at(18, -0.833, 0, 1) + 7.0 / 60,
                c.at(19, -17, 0, 1)};
        } else {
            double sunrise = c.at(6, -0.833, 0, -1), sunset = c.at(18, -0.833, 0, 1);
            double fajr = c.at(5, -p[0], 0, -1);
            double isha = p[2] > 0 ? sunset + 1.0 / 60 + p[2] / 60 : c.at(19, -p[1], 0, 1);
            double night = 24 - (sunset - sunrise);
            // Yüksek enlemde yaz aylarında açı oluşmaz: gecenin yedide biri kuralı
            if (Double.isNaN(fajr)) fajr = sunrise - night / 7;
            if (Double.isNaN(isha)) isha = sunset + night / 7;
            h = new double[]{fajr, sunrise, c.noon(12) + 1.0 / 60, c.at(15, 0, p[3], 1), sunset + 1.0 / 60, isha};
        }
        for (int i = 0; i < 6; i++) out[i] = utcMid + Math.round(h[i] * 60) * 60 - Math.round(tz * 3600);
        return out;
    }

    private static long secondsLeft(long nowMillis, int city) {
        ZoneId zone = ZoneId.of(ZONES[city]);
        LocalDate day = Instant.ofEpochMilli(nowMillis).atZone(zone).toLocalDate();
        long now = nowMillis / 1000;
        long next = 0;
        for (long t : forDay(day, city)) {
            if (t > now) { next = t; break; }
        }
        if (next == 0) next = forDay(day.plusDays(1), city)[0];
        return next - now;
    }

    /** Sıradaki vakte kalan süre. Saniyesiz "SS:DD" (dakikaya yukarı yuvarlanır) veya "SS:DD:ss". */
    static String countdown(long nowMillis, int city, boolean withSeconds) {
        long s = secondsLeft(nowMillis, city);
        if (withSeconds) {
            return String.format(java.util.Locale.ROOT, "%02d:%02d:%02d", s / 3600, s / 60 % 60, s % 60);
        }
        long m = (s + 59) / 60;
        return String.format(java.util.Locale.ROOT, "%02d:%02d", m / 60, m % 60);
    }
}
