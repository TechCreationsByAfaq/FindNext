package B;

import A.x0;
import B0.W;
import B0.Z;
import K.InterfaceC0271l;
import S.C0464d;
import S.C0488p;
import androidx.lifecycle.InterfaceC0703t;
import b0.C0719g;
import e0.C1003n;
import e0.InterfaceC0993d;
import e0.InterfaceC1006q;
import o5.C1514n;
import o5.InterfaceC1503c;
import s5.AbstractC1693g;
import v.AbstractC1817x;
import w.C1838f;

/* loaded from: classes.dex */
public final class H extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f283a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f284b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f285c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f286d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1503c f287e;

    public H(a0.a r22, Object r32, Comparable r42, int r52) {
        this.f283a = 4;
        this.f287e = r22;
        this.f286d = r32;
        this.f285c = r42;
        this.f284b = r52;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r7, Object r8) {
        switch(this.f283a) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        ((Number) r8).intValue();
        int r82 = C0464d.W(this.f284b | 1);
        x0 r02 = (x0) this.f287e;
        C1838f r12 = (C1838f) this.f285c;
        B5.a r22 = (B5.a) this.f286d;
        w.n.c(r12, r22, r02, (C0488p) r7, r82);
        return C1514n.f14137a;
    L6:
        C0488p r42 = (C0488p) r7;
        ((Number) r8).intValue();
        int r52 = C0464d.W(this.f284b | 1);
        C1003n r23 = C1003n.f11167a;
        x0 r32 = (x0) this.f287e;
        AbstractC1817x.b((w.l) this.f285c, (B5.a) this.f286d, r23, r32, r42, r52);
        return C1514n.f14137a;
    L8:
        ((Number) r8).intValue();
        int r83 = C0464d.W(this.f284b | 1);
        B5.c r03 = (B5.c) this.f285c;
        InterfaceC1006q r13 = (InterfaceC1006q) this.f286d;
        B5.c r24 = (B5.c) this.f287e;
        androidx.compose.ui.viewinterop.a.a(r03, r13, r24, (C0488p) r7, r83);
        return C1514n.f14137a;
    L10:
        ((Number) r8).intValue();
        int r84 = C0464d.W(this.f284b | 1);
        a0.a r04 = (a0.a) this.f287e;
        C0719g r14 = (C0719g) this.f285c;
        Object r25 = this.f286d;
        r14.a(r25, r04, (C0488p) r7, r84);
        return C1514n.f14137a;
    L12:
        ((Number) r8).intValue();
        int r85 = C0464d.W(this.f284b) | 1;
        Comparable r05 = (Comparable) this.f285c;
        a0.a r15 = (a0.a) this.f287e;
        Object r26 = this.f286d;
        r15.c(r26, r05, (C0488p) r7, r85);
        return C1514n.f14137a;
    L14:
        ((Number) r8).intValue();
        int r86 = C0464d.W(this.f284b | 1);
        O1.d r06 = (O1.d) this.f286d;
        B5.c r16 = (B5.c) this.f287e;
        InterfaceC0703t r27 = (InterfaceC0703t) this.f285c;
        AbstractC1693g.g(r27, r06, r16, (C0488p) r7, r86);
        return C1514n.f14137a;
    L16:
        ((Number) r8).intValue();
        int r87 = C0464d.W(this.f284b | 1);
        InterfaceC0993d r07 = (InterfaceC0993d) this.f286d;
        a0.a r17 = (a0.a) this.f287e;
        InterfaceC0271l r28 = (InterfaceC0271l) this.f285c;
        T3.A.b(r28, r07, r17, (C0488p) r7, r87);
        return C1514n.f14137a;
    L18:
        ((Number) r8).intValue();
        int r88 = C0464d.W(this.f284b | 1);
        B5.e r08 = (B5.e) this.f287e;
        Z r18 = (Z) this.f285c;
        InterfaceC1006q r29 = (InterfaceC1006q) this.f286d;
        W.b(r18, r29, r08, (C0488p) r7, r88);
        return C1514n.f14137a;
    L20:
        ((Number) r8).intValue();
        int r89 = C0464d.W(this.f284b | 1);
        a0.a r09 = (a0.a) this.f287e;
        I r19 = (I) this.f285c;
        Object r210 = this.f286d;
        r19.a(r210, r09, (C0488p) r7, r89);
        return C1514n.f14137a;
    }

    public /* synthetic */ H(Object r12, Object r22, InterfaceC1503c r32, int r42, int r52) {
        this.f283a = r52;
        this.f285c = r12;
        this.f286d = r22;
        this.f287e = r32;
        this.f284b = r42;
        super(2);
    }
}
