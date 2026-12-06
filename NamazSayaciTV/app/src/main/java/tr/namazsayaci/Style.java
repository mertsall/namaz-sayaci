package tr.namazsayaci;

/** Seçilebilir renkler ve yazı boyutları. */
final class Style {
    static final String[] COLOR_NAMES = {
        "Beyaz", "Sarı", "Turuncu", "Kırmızı", "Pembe", "Mor",
        "Mavi", "Açık mavi", "Yeşil", "Açık yeşil", "Gri"};
    static final int[] COLORS = {
        0xFFFFFFFF, 0xFFFFD700, 0xFFFF9800, 0xFFFF3B30, 0xFFFF4FA3, 0xFFB388FF,
        0xFF4FA3FF, 0xFF00E5FF, 0xFF2ECC71, 0xFFB2FF59, 0xFFC0C0C0};
    static final String[] SIZE_NAMES = {"Normal", "Büyük (1. adım)", "Daha büyük (2. adım)", "En büyük (3. adım)"};
    static final float[] SIZES = {14, 18, 23, 29};

    static int color(int i) { return COLORS[Math.max(0, Math.min(i, COLORS.length - 1))]; }
    static float size(int i) { return SIZES[Math.max(0, Math.min(i, SIZES.length - 1))]; }
}
