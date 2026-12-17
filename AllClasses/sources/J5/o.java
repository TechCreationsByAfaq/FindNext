package J5;

import L5.AbstractC0288c0;
import L5.AbstractC0321z;
import a.AbstractC0552a;
import k0.C1246f;
import l0.C1292u;
import l0.M;
import n0.InterfaceC1389d;
import o5.C1514n;
import s5.InterfaceC1694h;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3153a;

    public /* synthetic */ o(int r12) {
        this.f3153a = r12;
    }

    @Override // B5.c
    public final Object invoke(Object r19) {
        switch(this.f3153a) {
            case 0: goto L27;
            case 1: goto L22;
            case 2: goto L17;
            case 3: goto L12;
            default: goto L4;
        };
    L4:
        InterfaceC1389d r12 = (InterfaceC1389d) r19;
        kotlin.jvm.internal.l.g(r12, "$this$Canvas");
        long r22 = r12.e();
        float r13 = C1246f.d(r22);
        float r23 = C1246f.b(r22);
        int r14 = 0;
        int r15 = 0;
    L5:
        int r122 = 8;
        int r11 = 5;
        float r10 = 0.0f;
        if (r15 >= 5) goto L8;
        float r32 = (((r15 * 78) + 36) * r13) / 350.0f;
        f5.f.h(r12, C1292u.f13067c, I2.b.j(r32, 0.0f), I2.b.j(r32, r23), r12.t(8), 0, 496);
        r15 = r15 + 1;
    L8:
        if (r14 >= r11) goto L10;
        float r24 = r12.t((r14 * 53) + 26);
        f5.f.h(r12, C1292u.f13067c, I2.b.j(r10, r24), I2.b.j(r13, r24), r12.t(r122), 0, 496);
        r14 = r14 + 1;
        r11 = r11;
        r122 = r122;
        r10 = r10;
        goto L8
    L10:
        long r42 = M.d(4291356119L);
        long r6 = I2.b.j(0.71f * r13, r12.t(25));
        long r8 = AbstractC0552a.r(r13 * 0.245f, r12.t(60));
        float r25 = r12.t(12);
        f5.f.m(r12, r42, r6, r8, v0.c.a(r25, r25), 240);
        return C1514n.f14137a;
    L12:
        InterfaceC1694h r16 = (InterfaceC1694h) r19;
        if ((r16 instanceof AbstractC0288c0) == true) goto L31;
        return null;
    L31:
        return (AbstractC0288c0) r16;
    L17:
        InterfaceC1694h r17 = (InterfaceC1694h) r19;
        if ((r17 instanceof AbstractC0321z) == true) goto L32;
        return null;
    L32:
        return (AbstractC0321z) r17;
    L22:
        if (r19 != null) goto L24;
        boolean r18 = true;
    L26:
        return Boolean.valueOf(r18);
    L24:
        r18 = false;
        goto L26
    L27:
        kotlin.jvm.internal.l.g(r19, "it");
        return f.g.f11878a.invoke();
    }
}
