package m0;

/* renamed from: m0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1335b {

    /* renamed from: a, reason: collision with root package name */
    public static final long f13322a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final long f13323b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final long f13324c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final long f13325d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f13326e = 0;

    static {
        long r02 = 3;
        long r32 = r02 << 32;
        f13322a = (0 & 4294967295L) | r32;
        f13323b = (1 & 4294967295L) | r32;
        f13324c = r32 | (2 & 4294967295L);
        f13325d = (r02 & 4294967295L) | (4 << 32);
    }

    public static final boolean a(long r02, long r22) {
        if (r02 != r22) goto L5;
        return true;
    L5:
        return false;
    }

    public static String b(long r22) {
        if (a(r22, f13322a) == false) goto L6;
        return "Rgb";
    L6:
        if (a(r22, f13323b) == false) goto L9;
        return "Xyz";
    L9:
        if (a(r22, f13324c) == false) goto L12;
        return "Lab";
    L12:
        if (a(r22, f13325d) == false) goto L14;
        return "Cmyk";
    L14:
        return "Unknown";
    }
}
