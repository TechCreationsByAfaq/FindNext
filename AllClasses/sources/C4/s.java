package C4;

/* loaded from: classes.dex */
public enum s extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final s f1012a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final s f1013b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ s[] f1014c = null;

    static {
        s r22 = new s("HEADING", 0);
        f1012a = r22;
        s r32 = new s("COURSE", 1);
        f1013b = r32;
        f1014c = new s[]{r22, r32};
    }

    public static s valueOf(String r12) {
        return (s) Enum.valueOf(s.class, r12);
    }

    public static s[] values() {
        return (s[]) f1014c.clone();
    }
}
