package Y3;

/* loaded from: classes.dex */
public enum i extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final i f7505a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ i[] f7506b = null;

    static {
        i r9 = new i("UNKNOWN", 0);
        f7505a = r9;
        f7506b = new i[]{r9, new i("BASE", 1), new i("TRANSLATE", 2), new i("ENTITY_EXTRACTION", 3), new i("CUSTOM", 4), new i("DIGITAL_INK", 5), new i("DIGITAL_INK_SEGMENTATION", 6), new i("TOXICITY_DETECTION", 7), new i("IMAGE_CAPTIONING", 8)};
    }

    public static i[] values() {
        return (i[]) f7506b.clone();
    }
}
