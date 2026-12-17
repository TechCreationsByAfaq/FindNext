package G;

import B.C0045n;
import E0.C0170a0;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import e0.C1003n;
import e0.InterfaceC1006q;
import o5.C1514n;
import w.C1833a;
import x.C1897p;
import x.EnumC1865P;
import x.InterfaceC1890l0;

/* loaded from: classes.dex */
public final class u0 extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2641a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2642b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2643c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2644d;

    /* JADX WARN: Multi-variable type inference failed */
    public u0(C0240l r22, boolean r32, B5.a r42) {
        this.f2641a = 1;
        this.f2643c = r22;
        this.f2642b = r32;
        this.f2644d = (kotlin.jvm.internal.m) r42;
        super(3);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // B5.f
    public final Object invoke(Object r18, Object r19, Object r20) {
        switch(this.f2641a) {
            case 0: goto L24;
            default: goto L4;
        };
    L4:
        C1833a r42 = (C1833a) r18;
        C0488p r6 = (C0488p) r19;
        int r12 = ((Number) r20).intValue();
        if ((r12 & 6) != 0) goto L12;
        if (r6.f(r42) == false) goto L9;
        int r22 = 4;
    L10:
        r12 = r12 | r22;
        goto L12
    L9:
        r22 = 2;
    L12:
        if ((r12 & 19) == 18) goto L14;
    L17:
        String r23 = (String) ((C0240l) this.f2643c).invoke(r6, 0);
        if (K5.f.t0(r23) == true) goto L23;
        ?? r52 = (kotlin.jvm.internal.m) this.f2644d;
        w.n.b(r23, this.f2642b, r42, r52, r6, (r12 << 6) & 896);
    L21:
        return C1514n.f14137a;
    L23:
        throw new IllegalStateException("Label must not be blank");
    L14:
        if (r6.z() == false) goto L17;
        r6.N();
        goto L21
    L24:
        InterfaceC1006q r13 = (InterfaceC1006q) r18;
        C0488p r14 = (C0488p) r19;
        ((Number) r20).intValue();
        r14.T(805428266);
        if (r14.k(E0.A0.f1710l) != Y0.k.f7361b) goto L27;
        boolean r24 = true;
    L28:
        w0 r32 = (w0) this.f2643c;
        if (((EnumC1865P) r32.f2666e.getValue()) == EnumC1865P.f16471a) goto L33;
        if (r24 == false) goto L33;
        boolean r132 = false;
    L34:
        boolean r25 = r14.f(r32);
        Object r62 = r14.I();
        Object r7 = C0480l.f6456a;
        if (r25 == true) goto L37;
        if (r62 == r7) goto L37;
    L38:
        S.X r26 = C0464d.P((B5.c) r62, r14);
        Object r63 = r14.I();
        if (r63 != r7) goto L41;
        Object r27 = new C1897p(new C0170a0(r26, 2));
        r14.c0(r27);
        r63 = r27;
    L41:
        InterfaceC1890l0 r64 = (InterfaceC1890l0) r63;
        boolean r28 = r14.f(r64) | r14.f(r32);
        Object r8 = r14.I();
        if (r28 == true) goto L44;
        if (r8 == r7) goto L44;
    L45:
        t0 r9 = (t0) r8;
        C1003n r82 = C1003n.f11167a;
        EnumC1865P r10 = (EnumC1865P) r32.f2666e.getValue();
        if (this.f2642b == true) goto L48;
    L51:
        boolean r122 = false;
    L52:
        InterfaceC1006q r29 = androidx.compose.foundation.gestures.a.b(r82, r9, r10, null, r122, r132, null, (z.j) this.f2644d, null);
        r14.p(false);
        return r29;
    L48:
        if (r32.f2663b.f() == 0.0f) goto L51;
        r122 = true;
    L44:
        r8 = new t0(r64, r32);
        r14.c0(r8);
    L37:
        r62 = new C0045n(r32, 14);
        r14.c0(r62);
    L33:
        r132 = true;
        goto L34
    L27:
        r24 = false;
        goto L28
    }

    public u0(w0 r22, boolean r32, z.j r42) {
        this.f2641a = 0;
        this.f2643c = r22;
        this.f2642b = r32;
        this.f2644d = r42;
        super(3);
    }
}
