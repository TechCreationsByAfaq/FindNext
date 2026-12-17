package y;

import B3.C0092q;
import L5.F;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.AbstractC1751d;
import u.C1760m;
import u.C1761n;
import u.C1770x;
import u.U;
import u.m0;
import u.n0;
import u5.AbstractC1783c;
import x.C1875e;
import x.C1894n0;
import x.InterfaceC1862M;
import x.W;
import x3.E;

/* loaded from: classes.dex */
public final class h implements InterfaceC1862M {

    /* renamed from: a, reason: collision with root package name */
    public final E f17012a;

    /* renamed from: b, reason: collision with root package name */
    public final C1770x f17013b;

    /* renamed from: c, reason: collision with root package name */
    public final U f17014c;

    /* renamed from: d, reason: collision with root package name */
    public final W f17015d;

    public h(E r12, C1770x r22, U r32) {
        this.f17012a = r12;
        this.f17013b = r22;
        this.f17014c = r32;
        this.f17015d = androidx.compose.foundation.gestures.a.f8963b;
    }

    public static final Object b(h r7, C1894n0 r8, float r9, float r10, d r11, AbstractC1783c r12) {
        r7.getClass();
        if ((r12 instanceof g) == false) goto L8;
        g r02 = (g) r12;
        int r13 = r02.f17011c;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L8;
        r02.f17011c = r13 - Integer.MIN_VALUE;
    L7:
        g r6 = r02;
        Object r122 = r6.f17009a;
        EnumC1740a r03 = EnumC1740a.f15587a;
        int r14 = r6.f17011c;
        if (r14 == 0) goto L15;
        if (r14 != 1) goto L14;
        K2.h.R(r122);
    L29:
        C1760m r72 = ((C1951a) r122).f16992b;
    L30:
        return r72;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        K2.h.R(r122);
        if (Math.abs(r9) != 0.0f) goto L19;
    L20:
        r72 = AbstractC1751d.b(r9, r10);
        goto L30
    L19:
        if (Math.abs(r10) == 0.0f) goto L20;
        r6.f17011c = 1;
        m0 r123 = n0.f15798a;
        C1770x r22 = r7.f17013b;
        if (Math.abs(((C1761n) new C0092q(r22.f15863a, 16).D(new C1761n(0.0f), new C1761n(r10))).f15797a) < Math.abs(r9)) goto L25;
        InterfaceC1952b r15 = new C2.f(r22, 29);
    L26:
        r122 = r15.c(r8, new Float(r9), new Float(r10), r11, r6);
        if (r122 != r03) goto L29;
        return r03;
    L25:
        r15 = new x3.l(r7.f17014c);
    L8:
        r02 = new g(r7, r12);
        goto L7
    }

    @Override // x.InterfaceC1862M
    public final Object a(C1894n0 r22, float r32, InterfaceC1690d r42) {
        return d(r22, r32, C1875e.f16533d, (AbstractC1783c) r42);
    }

    public final Object c(C1894n0 r11, float r12, B5.c r13, AbstractC1783c r14) {
        if ((r14 instanceof c) == false) goto L7;
        c r02 = (c) r14;
        int r15 = r02.f16996d;
        if ((r15 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16996d = r15 - Integer.MIN_VALUE;
    L8:
        Object r142 = r02.f16994b;
        EnumC1740a r16 = EnumC1740a.f15587a;
        int r22 = r02.f16996d;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        r13 = r02.f16993a;
        K2.h.R(r142);
    L17:
        C1951a r143 = (C1951a) r142;
        r13.invoke(new Float(0.0f));
        return r143;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r142);
        W r144 = this.f17015d;
        e r23 = new e(this, r12, r13, r11, null);
        r02.f16993a = r13;
        r02.f16996d = 1;
        r142 = F.G(r144, r23, r02);
        if (r142 != r16) goto L17;
        return r16;
    L7:
        r02 = new c(this, r14);
        goto L8
    }

    public final Object d(C1894n0 r52, float r6, B5.c r7, AbstractC1783c r8) {
        if ((r8 instanceof f) == false) goto L7;
        f r02 = (f) r8;
        int r12 = r02.f17008c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f17008c = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.f17006a;
        Object r13 = EnumC1740a.f15587a;
        int r22 = r02.f17008c;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        K2.h.R(r82);
    L17:
        C1951a r83 = (C1951a) r82;
        float r62 = 0.0f;
        if (r83.f16991a.floatValue() == 0.0f) goto L22;
        r62 = ((Number) r83.f16992b.b()).floatValue();
    L22:
        return new Float(r62);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r82);
        r02.f17008c = 1;
        r82 = c(r52, r6, r7, r02);
        if (r82 != r13) goto L17;
        return r13;
    L7:
        r02 = new f(this, r8);
        goto L8
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof h) == false) goto L12;
        h r43 = (h) r42;
        if (r43.f17014c.equals(this.f17014c) == true) goto L7;
        return false;
    L7:
        if (kotlin.jvm.internal.l.c(r43.f17013b, this.f17013b) == true) goto L9;
        return false;
    L9:
        if (r43.f17012a.equals(this.f17012a) == false) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f17014c.hashCode() * 31;
        int r12 = (this.f17013b.hashCode() + r02) * 31;
        return this.f17012a.hashCode() + r12;
    }
}
