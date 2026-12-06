package tr.namazsayaci;

/** Seçilebilir renkler ve yazı boyutları. */
final class Style {
    static final String[] COLOR_NAMES = {
        "Beyaz", "Sarı", "Turuncu", "Kırmızı", "Pembe", "Mor",
        "Mavi", "Açık mavi", "Yeşil", "Açık yeşil", "Gri"};
    static final int[] COLORS = {
        0xFFFFFFFF, 0xFFFFD700, 0xFFFF9800, 0xFFFF3B30, 0xFFFF4FA3, 0xFFB388FF,
        0xFF4FA3FF, 0xFF00E5FF, 0xFF2ECC71, 0xFFB2FF59, 0xFFC0C0C0};
    /** 3 adım küçük, normal, 3 adım büyük. Normal, sıfırdan sayılınca 3. sıradadır. */
    static final String[] SIZE_NAMES = {
        "3 adım küçük", "2 adım küçük", "1 adım küçük", "Normal",
        "1 adım büyük", "2 adım büyük", "3 adım büyük"};
    static final float[] SIZES = {9, 10.5f, 12, 14, 18, 23, 29};
    static final int NORMAL = 3;

    static int color(int i) { return COLORS[Math.max(0, Math.min(i, COLORS.length - 1))]; }
    static float size(int i) { return SIZES[Math.max(0, Math.min(i, SIZES.length - 1))]; }
}
