package w0;

import D0.AbstractC0124f;
import D0.t0;
import K2.h;
import L5.D;
import S0.E;
import Y0.o;
import e0.AbstractC1005p;
import k0.C1243c;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class g extends AbstractC1005p implements t0, InterfaceC1843a {

    /* renamed from: s, reason: collision with root package name */
    public InterfaceC1843a f16335s;

    /* renamed from: t, reason: collision with root package name */
    public d f16336t;

    /* renamed from: u, reason: collision with root package name */
    public final String f16337u;

    public g(InterfaceC1843a r12, d r22) {
        this.f16335s = r12;
        if (r22 != null) goto L5;
        r22 = new d();
    L5:
        this.f16336t = r22;
        this.f16337u = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // w0.InterfaceC1843a
    public final long C(int r11, long r12, long r14) {
        long r02 = this.f16335s.C(r11, r12, r14);
        boolean r22 = this.f11180r;
        g r32 = null;
        if (r22 == false) goto L6;
        if (r22 == false) goto L6;
        r32 = (g) AbstractC0124f.k(this);
    L6:
        g r42 = r32;
        if (r42 == null) goto L9;
        long r112 = r42.C(r11, C1243c.i(r12, r02), C1243c.h(r14, r02));
    L11:
        return C1243c.i(r02, r112);
    L9:
        r112 = 0;
        goto L11
    }

    @Override // w0.InterfaceC1843a
    public final long Y(int r42, long r52) {
        boolean r02 = this.f11180r;
        g r12 = null;
        if (r02 == false) goto L6;
        if (r02 == false) goto L6;
        r12 = (g) AbstractC0124f.k(this);
    L6:
        if (r12 == null) goto L8;
        long r03 = r12.Y(r42, r52);
    L10:
        return C1243c.i(r03, this.f16335s.Y(r42, C1243c.h(r52, r03)));
    L8:
        r03 = 0;
        goto L10
    }

    @Override // w0.InterfaceC1843a
    public final Object e0(long r16, long r18, InterfaceC1690d r20) {
        if ((r20 instanceof e) == false) goto L7;
        e r22 = (e) r20;
        int r32 = r22.f16329f;
        if ((r32 & Integer.MIN_VALUE) == 0) goto L7;
        r22.f16329f = r32 - Integer.MIN_VALUE;
    L8:
        Object r12 = r22.f16327d;
        EnumC1740a r9 = EnumC1740a.f15587a;
        int r33 = r22.f16329f;
        if (r33 == 0) goto L16;
        if (r33 == 1) goto L15;
        if (r33 != 2) goto L14;
        long r23 = r22.f16325b;
        h.R(r12);
    L30:
        long r42 = ((o) r12).f7368a;
        long r13 = r23;
    L33:
        return new o(o.e(r13, r42));
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        long r34 = r22.f16326c;
        long r52 = r22.f16325b;
        g r7 = r22.f16324a;
        h.R(r12);
        long r132 = r34;
        long r11 = r52;
    L20:
        long r43 = ((o) r12).f7368a;
        boolean r14 = r7.f11180r;
        if (r14 == false) goto L24;
        if (r14 == false) goto L24;
        g r15 = (g) AbstractC0124f.k(r7);
    L25:
        if (r15 == null) goto L31;
        long r6 = o.e(r11, r43);
        long r112 = o.d(r132, r43);
        r22.f16324a = null;
        r22.f16325b = r43;
        r22.f16329f = 2;
        r12 = r15.e0(r6, r112, r22);
        if (r12 != r9) goto L29;
        return r9;
    L29:
        r23 = r43;
        goto L30
    L31:
        r13 = r43;
        r42 = 0;
    L24:
        r15 = null;
        goto L25
    L16:
        h.R(r12);
        InterfaceC1843a r35 = this.f16335s;
        r22.f16324a = this;
        r11 = r16;
        r22.f16325b = r11;
        r132 = r18;
        r22.f16326c = r132;
        r22.f16329f = 1;
        r12 = r35.e0(r16, r18, r22);
        if (r12 != r9) goto L19;
        return r9;
    L19:
        r7 = this;
    L7:
        r22 = new e(this, (AbstractC1783c) r20);
        goto L8
    }

    @Override // e0.AbstractC1005p
    public final void m0() {
        d r02 = this.f16336t;
        r02.f16321a = this;
        r02.f16322b = new E(this, 12);
        r02.f16323c = i0();
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
        d r02 = this.f16336t;
        if (r02.f16321a != this) goto L6;
        r02.f16321a = null;
        return;
    }

    @Override // D0.t0
    public final Object o() {
        return this.f16337u;
    }

    public final D u0() {
        if (this.f11180r == false) goto L5;
        g r02 = (g) AbstractC0124f.k(this);
    L6:
        if (r02 != null) goto L10;
        D r03 = this.f16336t.f16323c;
        if (r03 == null) goto L12;
        return r03;
    L12:
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    L10:
        return r02.u0();
    L5:
        r02 = null;
        goto L6
    }

    @Override // w0.InterfaceC1843a
    public final Object v(long r10, InterfaceC1690d r12) {
        if ((r12 instanceof f) == false) goto L7;
        f r02 = (f) r12;
        int r13 = r02.f16334e;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16334e = r13 - Integer.MIN_VALUE;
    L8:
        Object r122 = r02.f16332c;
        EnumC1740a r14 = EnumC1740a.f15587a;
        int r22 = r02.f16334e;
        if (r22 == 0) goto L16;
        if (r22 == 1) goto L15;
        if (r22 != 2) goto L14;
        long r102 = r02.f16331b;
        h.R(r122);
    L33:
        return new o(o.e(r102, ((o) r122).f7368a));
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        r10 = r02.f16331b;
        g r23 = r02.f16330a;
        h.R(r122);
    L26:
        long r52 = ((o) r122).f7368a;
    L27:
        long r7 = r10;
        r102 = r52;
        InterfaceC1843a r123 = r23.f16335s;
        long r53 = o.d(r7, r102);
        r02.f16330a = null;
        r02.f16331b = r102;
        r02.f16334e = 2;
        r122 = r123.v(r53, r02);
        if (r122 != r14) goto L33;
        return r14;
    L16:
        h.R(r122);
        boolean r124 = this.f11180r;
        if (r124 == false) goto L20;
        if (r124 == false) goto L20;
        g r125 = (g) AbstractC0124f.k(this);
    L21:
        if (r125 == null) goto L28;
        r02.f16330a = this;
        r02.f16331b = r10;
        r02.f16334e = 1;
        r122 = r125.v(r10, r02);
        if (r122 != r14) goto L25;
        return r14;
    L25:
        r23 = this;
        goto L26
    L28:
        r52 = 0;
        r23 = this;
    L20:
        r125 = null;
    L7:
        r02 = new f(this, (AbstractC1783c) r12);
        goto L8
    }
}
