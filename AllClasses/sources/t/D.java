package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;
import S.C0464d;
import d4.AbstractC0984a;
import java.util.Arrays;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class D extends AbstractC0984a {
    public C[] j;

    /* renamed from: k, reason: collision with root package name */
    public int f6816k;

    /* renamed from: l, reason: collision with root package name */
    public int[] f6817l;

    /* renamed from: m, reason: collision with root package name */
    public int f6818m;

    /* renamed from: n, reason: collision with root package name */
    public Object[] f6819n;

    /* renamed from: o, reason: collision with root package name */
    public int f6820o;

    /* renamed from: p, reason: collision with root package name */
    public int f6821p;

    /* renamed from: q, reason: collision with root package name */
    public int f6822q;

    public D() {
        this.j = new C[16];
        this.f6817l = new int[16];
        this.f6819n = new Object[16];
    }

    public static final int a0(D r02, int r12) {
        r02.getClass();
        if (r12 != 0) goto L6;
        return 0;
    L6:
        return (-1) >>> (32 - r12);
    }

    public final void b0() {
        this.f6816k = 0;
        this.f6818m = 0;
        AbstractC1544j.c0(this.f6819n, 0, this.f6820o);
        this.f6820o = 0;
    }

    public final void c0(O r6, A0 r7, Y r8) {
        if (e0() == false) goto L11;
        C0272m r02 = new C0272m(this);
    L5:
        D r12 = (D) r02.f3279e;
        C r22 = r12.j[r02.f3276b];
        kotlin.jvm.internal.l.d(r22);
        r22.a(r02, r6, r7, r8);
        int r23 = r02.f3276b;
        if (r23 >= r12.f6816k) goto L11;
        C r24 = r12.j[r23];
        kotlin.jvm.internal.l.d(r24);
        r02.f3277c += r24.f6814a;
        r02.f3278d += r24.f6815b;
        int r25 = r02.f3276b + 1;
        r02.f3276b = r25;
        if (r25 < r12.f6816k) goto L5;
    L11:
        b0();
    }

    public final boolean d0() {
        if (this.f6816k != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean e0() {
        if (this.f6816k == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final C f0() {
        C r02 = this.j[this.f6816k - 1];
        kotlin.jvm.internal.l.d(r02);
        return r02;
    }

    public final void g0(C r52) {
        int r02 = r52.f6814a;
        int r12 = r52.f6815b;
        if (r02 != 0) goto L7;
        if (r12 != 0) goto L7;
        h0(r52);
        return;
    L7:
        C0464d.U("Cannot push " + r52 + " without arguments because it expects " + r02 + " ints and " + r12 + " objects.");
        throw null;
    }

    public final void h0(C r7) {
        this.f6821p = 0;
        this.f6822q = 0;
        int r02 = this.f6816k;
        C[] r12 = this.j;
        int r32 = 1024;
        if (r02 != r12.length) goto L8;
        if (r02 <= 1024) goto L6;
        int r22 = 1024;
    L7:
        Object[] r03 = Arrays.copyOf(r12, r02 + r22);
        kotlin.jvm.internal.l.f(r03, "copyOf(this, newSize)");
        this.j = (C[]) r03;
        goto L8
    L6:
        r22 = r02;
    L8:
        int r04 = this.f6818m + r7.f6814a;
        int[] r13 = this.f6817l;
        int r23 = r13.length;
        if (r04 <= r23) goto L18;
        if (r23 <= 1024) goto L12;
        int r52 = 1024;
    L13:
        int r24 = r23 + r52;
        if (r24 < r04) goto L17;
        r04 = r24;
    L17:
        int[] r05 = Arrays.copyOf(r13, r04);
        kotlin.jvm.internal.l.f(r05, "copyOf(this, newSize)");
        this.f6817l = r05;
        goto L18
    L12:
        r52 = r23;
    L18:
        int r06 = this.f6820o;
        int r14 = r7.f6815b;
        int r07 = r06 + r14;
        Object[] r25 = this.f6819n;
        int r53 = r25.length;
        if (r07 <= r53) goto L28;
        if (r53 > 1024) goto L23;
        r32 = r53;
    L23:
        int r54 = r53 + r32;
        if (r54 < r07) goto L27;
        r07 = r54;
    L27:
        Object[] r08 = Arrays.copyOf(r25, r07);
        kotlin.jvm.internal.l.f(r08, "copyOf(this, newSize)");
        this.f6819n = r08;
    L28:
        C[] r09 = this.j;
        int r26 = this.f6816k;
        this.f6816k = r26 + 1;
        r09[r26] = r7;
        this.f6818m += r7.f6814a;
        this.f6820o += r14;
    }
}
