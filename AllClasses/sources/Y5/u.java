package Y5;

import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f7583a;

    /* renamed from: b, reason: collision with root package name */
    public int f7584b;

    /* renamed from: c, reason: collision with root package name */
    public int f7585c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7586d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f7587e;

    /* renamed from: f, reason: collision with root package name */
    public u f7588f;
    public u g;

    public u() {
        this.f7583a = new byte[8192];
        this.f7587e = true;
        this.f7586d = false;
    }

    public final u a() {
        u r02 = this.f7588f;
        if (r02 != this) goto L6;
        r02 = null;
    L6:
        u r22 = this.g;
        kotlin.jvm.internal.l.d(r22);
        r22.f7588f = this.f7588f;
        u r23 = this.f7588f;
        kotlin.jvm.internal.l.d(r23);
        r23.g = this.g;
        this.f7588f = null;
        this.g = null;
        return r02;
    }

    public final void b(u r22) {
        kotlin.jvm.internal.l.g(r22, "segment");
        r22.g = this;
        r22.f7588f = this.f7588f;
        u r02 = this.f7588f;
        kotlin.jvm.internal.l.d(r02);
        r02.g = r22;
        this.f7588f = r22;
    }

    public final u c() {
        this.f7586d = true;
        int r32 = this.f7584b;
        int r42 = this.f7585c;
        return new u(this.f7583a, r32, r42, true, false);
    }

    public final void d(u r6, int r7) {
        kotlin.jvm.internal.l.g(r6, "sink");
        if (r6.f7587e == false) goto L18;
        int r02 = r6.f7585c;
        int r12 = r02 + r7;
        byte[] r22 = r6.f7583a;
        if (r12 > 8192) goto L7;
    L15:
        int r03 = r6.f7585c;
        int r13 = this.f7584b;
        AbstractC1544j.W(this.f7583a, r03, r22, r13, r13 + r7);
        r6.f7585c += r7;
        this.f7584b += r7;
        return;
    L7:
        if (r6.f7586d == true) goto L14;
        int r42 = r6.f7584b;
        if ((r12 - r42) > 8192) goto L12;
        AbstractC1544j.W(r22, 0, r22, r42, r02);
        r6.f7585c -= r6.f7584b;
        r6.f7584b = 0;
        goto L15
    L12:
        throw new IllegalArgumentException();
    L14:
        throw new IllegalArgumentException();
    L18:
        throw new IllegalStateException("only owner can write");
    }

    public u(byte[] r22, int r32, int r42, boolean r52, boolean r6) {
        kotlin.jvm.internal.l.g(r22, "data");
        this.f7583a = r22;
        this.f7584b = r32;
        this.f7585c = r42;
        this.f7586d = r52;
        this.f7587e = r6;
    }
}
