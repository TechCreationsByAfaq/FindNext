package C3;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f940d = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f941a;

    /* renamed from: b, reason: collision with root package name */
    public final n f942b;

    /* renamed from: c, reason: collision with root package name */
    public final String f943c;

    static {
        f940d = new n(null, null, 0);
    }

    public n(n r12, String r22, int r32) {
        this.f942b = r12;
        this.f943c = r22;
        this.f941a = r32;
    }

    public final String toString() {
        int r02 = this.f941a;
        if (r02 != 0) goto L6;
        return "";
    L6:
        String r22 = this.f943c;
        if (r02 != 1) goto L10;
        return r22;
    L10:
        return this.f942b.toString() + "." + r22;
    }
}
