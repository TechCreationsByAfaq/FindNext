package S;

/* renamed from: S.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0481l0 {

    /* renamed from: a, reason: collision with root package name */
    public int f6457a;

    /* renamed from: b, reason: collision with root package name */
    public C0495t f6458b;

    /* renamed from: c, reason: collision with root package name */
    public C0462c f6459c;

    /* renamed from: d, reason: collision with root package name */
    public B5.e f6460d;

    /* renamed from: e, reason: collision with root package name */
    public int f6461e;

    /* renamed from: f, reason: collision with root package name */
    public r.w f6462f;
    public r.z g;

    public C0481l0(C0495t r12) {
        this.f6458b = r12;
    }

    public static boolean a(C r22, r.z r32) {
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        F0 r02 = r22.f6323c;
        if (r02 != null) goto L6;
        r02 = Q.f6396f;
    L6:
        return !r02.a(r22.g().f6320f, r32.e(r22));
    }

    public final boolean b() {
        if (this.f6458b == null) goto L11;
        C0462c r02 = this.f6459c;
        if (r02 == null) goto L7;
        boolean r03 = r02.a();
    L8:
        if (r03 == false) goto L12;
        return true;
    L12:
        return false;
    L7:
        r03 = false;
        goto L8
    L11:
        return false;
    }

    public final int c(Object r22) {
        C0495t r02 = this.f6458b;
        if (r02 == null) goto L6;
        int r23 = r02.p(this, r22);
        if (r23 == 0) goto L6;
        return r23;
    L6:
        return 1;
    }

    public final void d() {
        C0495t r02 = this.f6458b;
        if (r02 == null) goto L5;
        r02.f6583t = true;
    L5:
        this.f6458b = null;
        this.f6462f = null;
        this.g = null;
    }

    public final void e(boolean r12) {
        if (r12 == false) goto L4;
        this.f6457a |= 32;
        return;
    L4:
        this.f6457a &= -33;
    }
}
