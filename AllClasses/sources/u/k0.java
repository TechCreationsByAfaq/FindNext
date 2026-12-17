package u;

import S.C0459a0;
import S.C0464d;
import S.C0467e0;
import S.C0480l;
import S.C0488p;
import l0.C1286n;
import o5.EnumC1506f;

/* loaded from: classes.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f15785a = 0;

    static {
        EnumC1506f[] r02 = EnumC1506f.f14125a;
        I2.b.K(h0.f15769a);
    }

    public static final c0 a(f0 r7, Object r8, Object r9, InterfaceC1743B r10, m0 r11, C0488p r12, int r13) {
        boolean r132 = r12.f(r7);
        boolean r02 = true;
        Object r22 = r12.I();
        Object r32 = C0480l.f6456a;
        if (r132 == true) goto L5;
        if (r22 == r32) goto L5;
    L6:
        c0 r23 = (c0) r22;
        if (((Boolean) r7.f15747i.getValue()).booleanValue() == false) goto L15;
        r23.f15705b.setValue(r9);
        r23.f15706c.setValue(r10);
        if (kotlin.jvm.internal.l.c(r23.b().f15687d, r8) == true) goto L11;
    L13:
        r23.c(r8, false);
    L39:
        boolean r82 = r12.f(r7) | r12.f(r23);
        Object r92 = r12.I();
        if (r82 == true) goto L42;
        if (r92 == r32) goto L42;
    L43:
        C0464d.c(r23, (B5.c) r92, r12);
        return r23;
    L42:
        r92 = new C1286n(4, r7, r23);
        r12.c0(r92);
        goto L43
    L11:
        if (kotlin.jvm.internal.l.c(r23.b().f15686c, r9) == false) goto L13;
    L15:
        if (r23.f15710l == true) goto L17;
    L19:
        C0467e0 r83 = r23.f15705b;
        boolean r112 = kotlin.jvm.internal.l.c(r83.getValue(), r9);
        C0459a0 r133 = r23.f15709f;
        if (r112 == true) goto L22;
    L24:
        r83.setValue(r9);
        r23.f15706c.setValue(r10);
        float r84 = r133.f();
        C0467e0 r113 = r23.f15711m;
        if (r84 != (-3.0f)) goto L27;
        Object r85 = r9;
    L28:
        C0467e0 r52 = r23.f15708e;
        r23.c(r85, !((Boolean) r52.getValue()).booleanValue());
        if (r133.f() == (-3.0f)) goto L32;
        r02 = false;
    L32:
        r52.setValue(Boolean.valueOf(r02));
        if (r133.f() < 0.0f) goto L36;
        long r86 = r23.b().d();
        r113.setValue(r23.b().c((long) (r133.f() * r86)));
    L38:
        r23.f15710l = false;
        r133.g(-1.0f);
        goto L39
    L36:
        if (r133.f() != (-3.0f)) goto L38;
        r113.setValue(r9);
        goto L38
    L27:
        r85 = r113.getValue();
        goto L28
    L22:
        if (r133.f() != (-1.0f)) goto L24;
    L17:
        if (r9.equals(null) == false) goto L19;
    L5:
        r r134 = (r) r11.f15795a.invoke(r9);
        r134.d();
        r22 = new c0(r7, r8, r134, r11);
        r12.c0(r22);
        goto L6
    }
}
