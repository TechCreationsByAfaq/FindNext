package B0;

import P.E0;
import P.T0;
import P.r1;
import S.C0464d;
import S.C0479k0;
import S.C0488p;
import e0.InterfaceC1006q;
import java.util.Arrays;
import o5.C1514n;
import u.f0;
import v.AbstractC1817x;

/* loaded from: classes.dex */
public final class V extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f438a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f439b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f440c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f441d;

    public V(T0 r32, InterfaceC1006q r42, int r52) {
        this.f438a = 2;
        a0.a r12 = P.L.f4916a;
        this.f441d = r32;
        this.f440c = r42;
        this.f439b = r52;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r6, Object r7) {
        C1514n r02 = C1514n.f14137a;
        Object r12 = this.f441d;
        Object r22 = this.f440c;
        int r32 = this.f439b;
        switch(this.f438a) {
            case 0: goto L22;
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            default: goto L4;
        };
    L4:
        ((Number) r7).intValue();
        InterfaceC1006q r23 = (InterfaceC1006q) r22;
        B5.c r13 = (B5.c) r12;
        AbstractC1817x.a(r23, r13, (C0488p) r6, C0464d.W(r32 | 1));
        return r02;
    L6:
        ((Number) r7).intValue();
        f0 r24 = (f0) r22;
        r24.a(r12, (C0488p) r6, C0464d.W(r32 | 1));
        return r02;
    L8:
        ((Number) r7).intValue();
        a0.a r14 = (a0.a) r12;
        InterfaceC1006q r25 = (InterfaceC1006q) r22;
        v0.c.d(r25, r14, (C0488p) r6, C0464d.W(r32 | 1));
        return r02;
    L10:
        ((Number) r7).intValue();
        a0.a r26 = (a0.a) r22;
        r26.b(r12, (C0488p) r6, C0464d.W(r32) | 1);
        return r02;
    L12:
        ((Number) r7).intValue();
        C0479k0 r27 = (C0479k0) r22;
        B5.e r15 = (B5.e) r12;
        C0464d.a(r27, r15, (C0488p) r6, C0464d.W(r32 | 1));
        return r02;
    L14:
        ((Number) r7).intValue();
        C0479k0[] r28 = (C0479k0[]) r22;
        C0479k0[] r72 = (C0479k0[]) Arrays.copyOf(r28, r28.length);
        B5.e r16 = (B5.e) r12;
        C0464d.b(r72, r16, (C0488p) r6, C0464d.W(r32 | 1));
        return r02;
    L16:
        ((Number) r7).intValue();
        a0.a r17 = (a0.a) r12;
        M0.J r29 = (M0.J) r22;
        r1.a(r29, r17, (C0488p) r6, C0464d.W(r32 | 1));
        return r02;
    L18:
        ((Number) r7).intValue();
        int r73 = C0464d.W(r32 | 1);
        a0.a r33 = P.L.f4916a;
        T0 r18 = (T0) r12;
        InterfaceC1006q r210 = (InterfaceC1006q) r22;
        E0.c(r18, r210, (C0488p) r6, r73);
        return r02;
    L20:
        ((Number) r7).intValue();
        K.O r211 = (K.O) r22;
        a0.a r19 = (a0.a) r12;
        G.T.b(r211, r19, (C0488p) r6, C0464d.W(r32 | 1));
        return r02;
    L22:
        ((Number) r7).intValue();
        InterfaceC1006q r212 = (InterfaceC1006q) r22;
        B5.e r110 = (B5.e) r12;
        W.c(r212, r110, (C0488p) r6, C0464d.W(r32 | 1));
        return r02;
    }

    public /* synthetic */ V(Object r12, int r22, int r32, Object r42) {
        this.f438a = r32;
        this.f440c = r12;
        this.f441d = r42;
        this.f439b = r22;
        super(2);
    }
}
