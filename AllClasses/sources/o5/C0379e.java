package O5;

import o5.C1514n;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: O5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0379e implements InterfaceC0383i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4694a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4695b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4696c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f4697d;

    public C0379e(C0380f r22, kotlin.jvm.internal.x r32, InterfaceC0383i r42) {
        this.f4694a = 0;
        this.f4696c = r22;
        this.f4697d = r32;
        this.f4695b = r42;
    }

    /* JADX WARN: Type inference failed for: r9v14, types: [B5.e, u5.i] */
    @Override // O5.InterfaceC0383i
    public final Object b(Object r8, InterfaceC1690d r9) {
        switch(this.f4694a) {
            case 0: goto L41;
            case 1: goto L10;
            default: goto L4;
        };
    L4:
        Object r82 = P5.c.b((InterfaceC1696j) this.f4696c, r8, this.f4697d, (P5.z) this.f4695b, r9);
        if (r82 != EnumC1740a.f15587a) goto L8;
        return r82;
    L8:
        return C1514n.f14137a;
    L10:
        if ((r9 instanceof C0389o) == false) goto L14;
        C0389o r02 = (C0389o) r9;
        int r12 = r02.f4727e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L14;
        r02.f4727e = r12 - Integer.MIN_VALUE;
    L15:
        Object r92 = r02.f4725c;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f4727e;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L25;
        if (r22 == 1) goto L24;
        if (r22 == 2) goto L23;
        if (r22 == 3) goto L24;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L23:
        r8 = r02.f4724b;
        C0379e r23 = r02.f4723a;
        K2.h.R(r92);
    L36:
        if (((Boolean) r92).booleanValue() == true) goto L39;
        ((kotlin.jvm.internal.t) r23.f4696c).f12977a = true;
        r02.f4723a = null;
        r02.f4724b = null;
        r02.f4727e = 3;
        if (((InterfaceC0383i) r23.f4695b).b(r8, r02) != r13) goto L39;
        return r13;
    L39:
        return r32;
    L24:
        K2.h.R(r92);
        goto L39
    L25:
        K2.h.R(r92);
        if (((kotlin.jvm.internal.t) this.f4696c).f12977a == false) goto L31;
        r02.f4727e = 1;
        if (((InterfaceC0383i) this.f4695b).b(r8, r02) != r13) goto L39;
        return r13;
    L31:
        r02.f4723a = this;
        r02.f4724b = r8;
        r02.f4727e = 2;
        r92 = ((AbstractC1789i) this.f4697d).invoke(r8, r02);
        if (r92 == r13) goto L64;
        r23 = this;
        goto L36
    L64:
        return r13;
    L14:
        r02 = new C0389o(this, r9);
        goto L15
    L41:
        if ((r9 instanceof C0378d) == false) goto L45;
        C0378d r03 = (C0378d) r9;
        int r14 = r03.f4693c;
        if ((r14 & Integer.MIN_VALUE) == 0) goto L45;
        r03.f4693c = r14 - Integer.MIN_VALUE;
    L46:
        Object r93 = r03.f4691a;
        EnumC1740a r15 = EnumC1740a.f15587a;
        int r24 = r03.f4693c;
        C1514n r33 = C1514n.f14137a;
        if (r24 == 0) goto L52;
        if (r24 != 1) goto L51;
        K2.h.R(r93);
    L60:
        return r33;
    L51:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L52:
        K2.h.R(r93);
        ((C0380f) this.f4696c).getClass();
        kotlin.jvm.internal.x r94 = (kotlin.jvm.internal.x) this.f4697d;
        Object r25 = r94.f12981a;
        if (r25 != P5.c.f5608b) goto L55;
    L58:
        r94.f12981a = r8;
        r03.f4693c = 1;
        if (((InterfaceC0383i) this.f4695b).b(r8, r03) != r15) goto L60;
        return r15;
    L55:
        if (kotlin.jvm.internal.l.c(r25, r8) == true) goto L60;
    L45:
        r03 = new C0378d(this, r9);
        goto L46
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0379e(kotlin.jvm.internal.t r22, InterfaceC0383i r32, B5.e r42) {
        this.f4694a = 1;
        this.f4696c = r22;
        this.f4695b = r32;
        this.f4697d = (AbstractC1789i) r42;
    }

    public C0379e(InterfaceC0383i r22, InterfaceC1696j r32) {
        this.f4694a = 2;
        this.f4696c = r32;
        this.f4697d = Q5.a.m(r32);
        this.f4695b = new P5.z(r22, null);
    }
}
