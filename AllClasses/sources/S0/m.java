package S0;

/* loaded from: classes.dex */
public final class m {
    public static final m g = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6692a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6693b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6694c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6695d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6696e;

    /* renamed from: f, reason: collision with root package name */
    public final T0.b f6697f;

    static {
        g = new m(false, 0, true, 1, 1, T0.b.f6861c);
    }

    public m(boolean r12, int r22, boolean r32, int r42, int r52, T0.b r6) {
        this.f6692a = r12;
        this.f6693b = r22;
        this.f6694c = r32;
        this.f6695d = r42;
        this.f6696e = r52;
        this.f6697f = r6;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof m) == true) goto L8;
        return false;
    L8:
        m r53 = (m) r52;
        boolean r12 = r53.f6692a;
        if (this.f6692a == r12) goto L12;
        return false;
    L12:
        if (n.a(this.f6693b, r53.f6693b) == true) goto L15;
        return false;
    L15:
        if (this.f6694c == r53.f6694c) goto L18;
        return false;
    L18:
        if (o.a(this.f6695d, r53.f6695d) == true) goto L21;
        return false;
    L21:
        if (l.a(this.f6696e, r53.f6696e) == true) goto L24;
        return false;
    L24:
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L27;
        return false;
    L27:
        if (kotlin.jvm.internal.l.c(this.f6697f, r53.f6697f) == true) goto L29;
        return false;
    L29:
        return true;
    }

    public final int hashCode() {
        int r12 = 1237;
        if (this.f6692a == false) goto L5;
        int r02 = 1231;
    L6:
        int r03 = ((r02 * 31) + this.f6693b) * 31;
        if (this.f6694c == false) goto L10;
        r12 = 1231;
    L10:
        return this.f6697f.f6862a.hashCode() + ((((((r03 + r12) * 31) + this.f6695d) * 31) + this.f6696e) * 961);
    L5:
        r02 = 1237;
        goto L6
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.f6692a + ", capitalization=" + n.b(this.f6693b) + ", autoCorrect=" + this.f6694c + ", keyboardType=" + o.b(this.f6695d) + ", imeAction=" + l.b(this.f6696e) + ", platformImeOptions=null, hintLocales=" + this.f6697f + ')';
    }
}
