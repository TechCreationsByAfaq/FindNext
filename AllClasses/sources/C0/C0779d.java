package c0;

import java.util.Arrays;
import java.util.HashMap;
import p5.AbstractC1544j;
import r.C1585C;

/* renamed from: c0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0779d extends C0778c {

    /* renamed from: o, reason: collision with root package name */
    public final C0778c f9663o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f9664p;

    public C0779d(int r12, k r22, B5.c r32, B5.c r42, C0778c r52) {
        super(r12, r22, r32, r42);
        this.f9663o = r52;
        r52.k();
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final void c() {
        if (this.f9671c == true) goto L8;
        super.c();
        if (this.f9664p == true) goto L9;
        this.f9664p = true;
        this.f9663o.l();
        return;
    L9:
        return;
    }

    @Override // c0.C0778c
    public final r v() {
        C0778c r02 = this.f9663o;
        if (r02.f9662m == true) goto L53;
        if (r02.f9671c == true) goto L53;
        C1585C r12 = this.f9658h;
        int r22 = this.f9670b;
        if (r12 == null) goto L10;
        HashMap r03 = m.c(r02, this, r02.e());
    L11:
        Object r42 = m.f9689b;
        monitor-enter(r42);
        m.d(this);     // Catch: Throwable -> L26
        if (r12 != null) goto L16;
    L28:
        a();     // Catch: Throwable -> L26
    L30:
        if (this.f9663o.d() >= r22) goto L32;
        this.f9663o.u();     // Catch: Throwable -> L26
    L32:
        C0778c r04 = this.f9663o;     // Catch: Throwable -> L26
        r04.r(r04.e().e(r22).c(this.j));     // Catch: Throwable -> L26
        this.f9663o.z(r22);     // Catch: Throwable -> L26
        C0778c r05 = this.f9663o;     // Catch: Throwable -> L26
        int r13 = this.f9672d;     // Catch: Throwable -> L26
        this.f9672d = -1;     // Catch: Throwable -> L26
        if (r13 < 0) goto L35;
        int[] r23 = r05.f9660k;     // Catch: Throwable -> L26
        kotlin.jvm.internal.l.g(r23, "<this>");     // Catch: Throwable -> L26
        int r32 = r23.length;     // Catch: Throwable -> L26
        int[] r24 = Arrays.copyOf(r23, r32 + 1);     // Catch: Throwable -> L26
        r24[r32] = r13;     // Catch: Throwable -> L26
        r05.f9660k = r24;     // Catch: Throwable -> L26
    L36:
        this.f9663o.A(this.j);     // Catch: Throwable -> L26
        C0778c r06 = this.f9663o;     // Catch: Throwable -> L26
        int[] r14 = this.f9660k;     // Catch: Throwable -> L26
        r06.getClass();     // Catch: Throwable -> L26
        if (r14.length == 0) goto L44;
        int[] r25 = r06.f9660k;     // Catch: Throwable -> L26
        if (r25.length == 0) goto L43;
        r14 = AbstractC1544j.i0(r25, r14);     // Catch: Throwable -> L26
    L43:
        r06.f9660k = r14;     // Catch: Throwable -> L26
    L44:
        monitor-exit(r42);
        this.f9662m = true;
        if (this.f9664p == true) goto L49;
        this.f9664p = true;
        this.f9663o.l();
    L49:
        return i.f9673c;
    L35:
        r05.getClass();     // Catch: Throwable -> L26
        goto L36
    L16:
        if (r12.f14999d == 0) goto L28;
        r r07 = y(this.f9663o.d(), r03, this.f9663o.e());     // Catch: Throwable -> L26
        if (r07.equals(i.f9673c) == true) goto L22;
        monitor-exit(r42);
        return r07;
    L22:
        C1585C r08 = this.f9663o.w();     // Catch: Throwable -> L26
        if (r08 == null) goto L25;
        r08.i(r12);     // Catch: Throwable -> L26
        goto L30
    L25:
        this.f9663o.B(r12);     // Catch: Throwable -> L26
        this.f9658h = null;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    L10:
        r03 = null;
    L53:
        return new h();
    }
}
