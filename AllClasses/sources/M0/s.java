package M0;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final int f3779a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3780b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3781c;

    /* renamed from: d, reason: collision with root package name */
    public final X0.p f3782d;

    /* renamed from: e, reason: collision with root package name */
    public final u f3783e;

    /* renamed from: f, reason: collision with root package name */
    public final X0.g f3784f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f3785h;

    /* renamed from: i, reason: collision with root package name */
    public final X0.q f3786i;

    public s(int r12, int r22, long r32, X0.p r52, u r6, X0.g r7, int r8, int r9, X0.q r10) {
        this.f3779a = r12;
        this.f3780b = r22;
        this.f3781c = r32;
        this.f3782d = r52;
        this.f3783e = r6;
        this.f3784f = r7;
        this.g = r8;
        this.f3785h = r9;
        this.f3786i = r10;
        if (Y0.m.a(r32, Y0.m.f7365c) == false) goto L5;
        return;
    L5:
        if (Y0.m.c(r32) < 0.0f) goto L8;
        return;
    L8:
        throw new IllegalStateException(("lineHeight can't be negative (" + Y0.m.c(r32) + ')').toString());
    }

    public final s a(s r12) {
        if (r12 != null) goto L4;
        return this;
    L4:
        int r9 = r12.f3785h;
        X0.q r10 = r12.f3786i;
        return t.a(this, r12.f3779a, r12.f3780b, r12.f3781c, r12.f3782d, r12.f3783e, r12.f3784f, r12.g, r9, r10);
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof s) == true) goto L8;
        return false;
    L8:
        s r82 = (s) r8;
        int r12 = r82.f3779a;
        if (X0.i.a(this.f3779a, r12) == true) goto L12;
        return false;
    L12:
        if (X0.k.a(this.f3780b, r82.f3780b) == true) goto L15;
        return false;
    L15:
        if (Y0.m.a(this.f3781c, r82.f3781c) == true) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f3782d, r82.f3782d) == true) goto L21;
        return false;
    L21:
        if (kotlin.jvm.internal.l.c(this.f3783e, r82.f3783e) == true) goto L24;
        return false;
    L24:
        if (kotlin.jvm.internal.l.c(this.f3784f, r82.f3784f) == true) goto L27;
        return false;
    L27:
        if (this.g == r82.g) goto L29;
        return false;
    L29:
        if (X0.d.a(this.f3785h, r82.f3785h) == true) goto L32;
        return false;
    L32:
        if (kotlin.jvm.internal.l.c(this.f3786i, r82.f3786i) == true) goto L34;
        return false;
    L34:
        return true;
    }

    public final int hashCode() {
        int r12 = (Y0.m.d(this.f3781c) + (((this.f3779a * 31) + this.f3780b) * 31)) * 31;
        int r02 = 0;
        X0.p r22 = this.f3782d;
        if (r22 == null) goto L5;
        int r23 = r22.hashCode();
    L6:
        int r13 = (r12 + r23) * 31;
        u r24 = this.f3783e;
        if (r24 == null) goto L9;
        int r25 = r24.hashCode();
    L10:
        int r14 = (r13 + r25) * 31;
        X0.g r26 = this.f3784f;
        if (r26 == null) goto L13;
        int r27 = r26.hashCode();
    L14:
        int r15 = (((((r14 + r27) * 31) + this.g) * 31) + this.f3785h) * 31;
        X0.q r28 = this.f3786i;
        if (r28 == null) goto L18;
        r02 = r28.hashCode();
    L18:
        return r15 + r02;
    L13:
        r27 = 0;
        goto L14
    L9:
        r25 = 0;
        goto L10
    L5:
        r23 = 0;
        goto L6
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + X0.i.b(this.f3779a) + ", textDirection=" + X0.k.b(this.f3780b) + ", lineHeight=" + Y0.m.e(this.f3781c) + ", textIndent=" + this.f3782d + ", platformStyle=" + this.f3783e + ", lineHeightStyle=" + this.f3784f + ", lineBreak=" + X0.e.a(this.g) + ", hyphens=" + X0.d.b(this.f3785h) + ", textMotion=" + this.f3786i + ')';
    }
}
