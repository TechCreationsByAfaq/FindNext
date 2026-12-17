package androidx.compose.foundation.gestures;

import C.U;
import D0.AbstractC0124f;
import D0.V;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import v.m0;
import x.C1875e;
import x.C1887k;
import x.C1888k0;
import x.C1903s0;
import x.EnumC1865P;
import x.InterfaceC1862M;
import x.InterfaceC1873d;
import x.InterfaceC1890l0;
import x0.C1911A;
import z.j;

/* loaded from: classes.dex */
final class ScrollableElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1890l0 f8955a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC1865P f8956b;

    /* renamed from: c, reason: collision with root package name */
    public final m0 f8957c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8958d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f8959e;

    /* renamed from: f, reason: collision with root package name */
    public final U f8960f;
    public final j g;

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC1873d f8961h;

    public ScrollableElement(U r12, m0 r22, InterfaceC1873d r32, EnumC1865P r42, InterfaceC1890l0 r52, j r6, boolean r7, boolean r8) {
        this.f8955a = r52;
        this.f8956b = r42;
        this.f8957c = r22;
        this.f8958d = r7;
        this.f8959e = r8;
        this.f8960f = r12;
        this.g = r6;
        this.f8961h = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof ScrollableElement) == true) goto L8;
        return false;
    L8:
        ScrollableElement r53 = (ScrollableElement) r52;
        InterfaceC1890l0 r12 = r53.f8955a;
        if (l.c(this.f8955a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f8956b == r53.f8956b) goto L15;
        return false;
    L15:
        if (l.c(this.f8957c, r53.f8957c) == true) goto L18;
        return false;
    L18:
        if (this.f8958d == r53.f8958d) goto L21;
        return false;
    L21:
        if (this.f8959e == r53.f8959e) goto L24;
        return false;
    L24:
        if (l.c(this.f8960f, r53.f8960f) == true) goto L27;
        return false;
    L27:
        if (l.c(this.g, r53.g) == true) goto L30;
        return false;
    L30:
        if (l.c(this.f8961h, r53.f8961h) == true) goto L32;
        return false;
    L32:
        return true;
    }

    public final int hashCode() {
        int r12 = (this.f8956b.hashCode() + (this.f8955a.hashCode() * 31)) * 31;
        int r02 = 0;
        m0 r22 = this.f8957c;
        if (r22 == null) goto L5;
        int r23 = r22.hashCode();
    L6:
        int r13 = (r12 + r23) * 31;
        int r32 = 1237;
        if (this.f8958d == false) goto L9;
        int r24 = 1231;
    L10:
        int r14 = (r13 + r24) * 31;
        if (this.f8959e == false) goto L13;
        r32 = 1231;
    L13:
        int r15 = (r14 + r32) * 31;
        U r25 = this.f8960f;
        if (r25 == null) goto L16;
        int r26 = r25.hashCode();
    L17:
        int r16 = (r15 + r26) * 31;
        j r27 = this.g;
        if (r27 == null) goto L20;
        int r28 = r27.hashCode();
    L21:
        int r17 = (r16 + r28) * 31;
        InterfaceC1873d r29 = this.f8961h;
        if (r29 == null) goto L25;
        r02 = r29.hashCode();
    L25:
        return r17 + r02;
    L20:
        r28 = 0;
        goto L21
    L16:
        r26 = 0;
        goto L17
    L9:
        r24 = 1237;
        goto L10
    L5:
        r23 = 0;
        goto L6
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        j r6 = this.g;
        InterfaceC1873d r32 = this.f8961h;
        InterfaceC1890l0 r52 = this.f8955a;
        m0 r22 = this.f8957c;
        return new C1888k0(this.f8960f, r22, r32, this.f8956b, r52, r6, this.f8958d, this.f8959e);
    }

    @Override // D0.V
    public final void k(AbstractC1005p r12) {
        C1888k0 r122 = (C1888k0) r12;
        boolean r02 = r122.f16591w;
        boolean r13 = this.f8958d;
        boolean r22 = true;
        boolean r32 = false;
        if (r02 == r13) goto L5;
        r122.f16586I.f6266b = r13;
        r122.f16583F.f16505s = r13;
        boolean r03 = true;
    L6:
        U r42 = this.f8960f;
        if (r42 != null) goto L9;
        InterfaceC1862M r52 = r122.f16584G;
    L10:
        C1903s0 r6 = r122.f16585H;
        InterfaceC1890l0 r7 = r6.f16642a;
        InterfaceC1890l0 r8 = this.f8955a;
        if (l.c(r7, r8) == true) goto L13;
        r6.f16642a = r8;
        r32 = true;
    L13:
        m0 r72 = this.f8957c;
        r6.f16643b = r72;
        EnumC1865P r82 = r6.f16645d;
        EnumC1865P r9 = this.f8956b;
        if (r82 == r9) goto L16;
        r6.f16645d = r9;
        r32 = true;
    L16:
        boolean r83 = r6.f16646e;
        boolean r10 = this.f8959e;
        if (r83 == r10) goto L19;
        r6.f16646e = r10;
        r32 = true;
    L19:
        r6.f16644c = r52;
        r6.f16647f = r122.f16582E;
        C1887k r53 = r122.f16587J;
        r53.f16570s = r9;
        r53.f16572u = r10;
        r53.f16573v = this.f8961h;
        r122.f16580C = r72;
        r122.f16581D = r42;
        C1875e r43 = C1875e.f16532c;
        EnumC1865P r54 = r6.f16645d;
        EnumC1865P r62 = EnumC1865P.f16471a;
        if (r54 == r62) goto L23;
        r62 = EnumC1865P.f16472b;
    L23:
        r122.f16590v = r43;
        if (r122.f16591w == r13) goto L32;
        r122.f16591w = r13;
        if (r13 == true) goto L31;
        r122.A0();
        C1911A r14 = r122.f16579B;
        if (r14 == null) goto L30;
        r122.v0(r14);
    L30:
        r122.f16579B = null;
    L31:
        r32 = true;
    L32:
        j r15 = r122.f16592x;
        j r44 = this.g;
        if (l.c(r15, r44) == true) goto L36;
        r122.A0();
        r122.f16592x = r44;
    L36:
        if (r122.f16589u == r62) goto L38;
        r122.f16589u = r62;
    L39:
        if (r22 == false) goto L43;
        C1911A r16 = r122.f16579B;
        if (r16 == null) goto L43;
        r16.w0();
    L43:
        if (r03 == false) goto L46;
        r122.L = null;
        r122.M = null;
        AbstractC0124f.p(r122);
        return;
    L46:
        return;
    L38:
        r22 = r32;
        goto L39
    L9:
        r52 = r42;
        goto L10
    L5:
        r03 = false;
        goto L6
    }
}
