package x;

import G.C0243o;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import x0.C1920i;
import x0.C1927p;

/* loaded from: classes.dex */
public final class N0 extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public Object f16452b;

    /* renamed from: c, reason: collision with root package name */
    public Object f16453c;

    /* renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.x f16454d;

    /* renamed from: e, reason: collision with root package name */
    public long f16455e;

    /* renamed from: f, reason: collision with root package name */
    public int f16456f;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f16457l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ L5.D f16458m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ B5.f f16459n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0243o f16460o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ T f16461p;

    public N0(L5.D r12, B5.f r22, C0243o r32, T r42, InterfaceC1690d r52) {
        this.f16458m = r12;
        this.f16459n = r22;
        this.f16460o = r32;
        this.f16461p = r42;
        super(r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        C0243o r32 = this.f16460o;
        T r42 = this.f16461p;
        N0 r6 = new N0(this.f16458m, this.f16459n, r32, r42, r9);
        r6.f16457l = r8;
        return r6;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((N0) create((x0.y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v30, types: [s5.a, s5.d] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r5v13, types: [s5.a, s5.d] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r19) {
        EnumC1740a r12 = EnumC1740a.f15587a;
        int r22 = this.f16456f;
        C0243o r52 = this.f16460o;
        T r9 = this.f16461p;
        L5.D r10 = this.f16458m;
        B5.f r32 = this.f16459n;
        K.O r13 = r52.f2562b;
        switch(r22) {
            case 0: goto L34;
            case 1: goto L33;
            case 2: goto L29;
            case 3: goto L28;
            case 4: goto L11;
            case 5: goto L7;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        K2.h.R(r19);
        L5.D r17 = r10;
        ?? r23 = 0;
    L27:
        L5.F.x(r17, r23, new B0(r9, r23), 3);
    L61:
        return C1514n.f14137a;
    L7:
        C1927p r24 = (C1927p) this.f16453c;
        kotlin.jvm.internal.x r25 = (kotlin.jvm.internal.x) this.f16452b;
        x0.y r33 = (x0.y) this.f16457l;
        K2.h.R(r19);     // Catch: C1920i -> L10
    L10:
        r17 = r10;
    L24:
        long r42 = ((C1927p) r25.f12981a).f16750c;
        r13.o();
        r23 = 0;
        this.f16457l = null;
        this.f16452b = null;
        this.f16453c = null;
        this.f16456f = 6;
        if (Q0.a(r33, this) != r12) goto L27;
        return r12;
    L11:
        long r14 = this.f16455e;
        r25 = (kotlin.jvm.internal.x) this.f16452b;
        x0.y r8 = (x0.y) this.f16457l;
        K2.h.R(r19);
        C1927p r7 = (C1927p) r19;
        if (r7 != null) goto L14;
        long r15 = ((C1927p) r25.f12981a).f16750c;
        r13.o();
        goto L61
    L14:
        L5.F.x(r10, null, new I0(r9, null), 3);
        if (r32 == Q0.f16482a) goto L64;
        L5.F.x(r10, null, new J0(r32, r9, r7, null), 3);
    L64:
        r17 = r10;
        x0.y r102 = r8;
        M0 r6 = new M0(this.f16458m, r52, r25, r9, null);     // Catch: C1920i -> L62
        this.f16457l = r102;     // Catch: C1920i -> L62
        this.f16452b = r25;     // Catch: C1920i -> L62
        this.f16453c = r7;     // Catch: C1920i -> L62
        this.f16456f = 5;     // Catch: C1920i -> L62
        if (r102.g(r14, r6, this) != r12) goto L61;
        return r12;
    L22:
        r33 = r102;
    L23:
        r17 = r10;
        r102 = r8;
        goto L22
    L28:
        L5.D r43 = r10;
        kotlin.jvm.internal.x r16 = (kotlin.jvm.internal.x) this.f16452b;
        x0.y r26 = (x0.y) this.f16457l;
        K2.h.R(r19);
        int r27 = 3;
        ?? r53 = 0;
    L56:
        L5.F.x(r43, r53, new H0(r9, r53), r27);
        kotlin.jvm.internal.x r72 = r16;
    L57:
        Object r18 = r72.f12981a;
        if (r18 == null) goto L61;
        C1927p r110 = (C1927p) r18;
        r13.o();
        goto L61
    L29:
        r43 = r10;
        long r28 = this.f16455e;
        kotlin.jvm.internal.x r54 = this.f16454d;
        kotlin.jvm.internal.x r62 = (kotlin.jvm.internal.x) this.f16453c;
        C1927p r73 = (C1927p) this.f16452b;
        x0.y r74 = (x0.y) this.f16457l;
        K2.h.R(r19);     // Catch: C1920i -> L32
        x0.y r82 = r74;
        r72 = r62;
        Object r63 = r19;
    L73:
        r54.f12981a = r63;     // Catch: C1920i -> L63
        Object r55 = r72.f12981a;     // Catch: C1920i -> L63
        if (r55 != null) goto L49;
        L5.F.x(r43, null, new F0(r9, null), 3);     // Catch: C1920i -> L63
    L72:
    L49:
        ((C1927p) r55).a();     // Catch: C1920i -> L63
        L5.F.x(r43, null, new G0(r9, null), 3);     // Catch: C1920i -> L63
    L52:
        this.f16457l = r82;
        this.f16452b = r72;
        r53 = 0;
        this.f16453c = null;
        this.f16454d = null;
        this.f16455e = r28;
        r27 = 3;
        this.f16456f = 3;
        if (Q0.a(r82, this) != r12) goto L55;
        return r12;
    L55:
        r16 = r72;
    L32:
        r82 = r74;
        r72 = r62;
        goto L52
    L33:
        r43 = r10;
        x0.y r29 = (x0.y) this.f16457l;
        K2.h.R(r19);
        Object r64 = r19;
        x0.y r75 = r29;
        int r56 = 3;
    L38:
        C1927p r65 = (C1927p) r64;
        r65.a();
        L5.F.x(r43, null, new C0(r9, null), r56);
        if (r32 == Q0.f16482a) goto L41;
        L5.F.x(r43, null, new D0(r32, r9, r65, null), r56);
    L41:
        r54 = new kotlin.jvm.internal.x();
        r28 = 4611686018427387903L;
        E0 r103 = new E0(null);     // Catch: C1920i -> L51
        this.f16457l = r75;     // Catch: C1920i -> L51
        this.f16452b = r65;     // Catch: C1920i -> L51
        this.f16453c = r54;     // Catch: C1920i -> L51
        this.f16454d = r54;     // Catch: C1920i -> L51
        this.f16455e = 4611686018427387903L;     // Catch: C1920i -> L51
        this.f16456f = 2;     // Catch: C1920i -> L51
        r63 = r75.g(4611686018427387903L, r103, this);     // Catch: C1920i -> L51
        if (r63 != r12) goto L45;
        return r12;
    L45:
        r82 = r75;
        r72 = r54;
    L51:
        r82 = r75;
        r72 = r54;
        goto L52
    L34:
        r43 = r10;
        K2.h.R(r19);
        x0.y r210 = (x0.y) this.f16457l;
        this.f16457l = r210;
        this.f16456f = 1;
        r56 = 3;
        r64 = Q0.c(r210, this, 3);
        if (r64 != r12) goto L37;
        return r12;
    L37:
        r75 = r210;
        goto L38
    L5:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
