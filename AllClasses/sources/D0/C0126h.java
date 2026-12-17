package D0;

import E0.A0;
import E0.i1;
import S.C0464d;
import S.InterfaceC0499v;
import S.R0;
import e0.AbstractC1005p;
import e0.InterfaceC1006q;
import i0.C1179b;
import o5.C1514n;

/* renamed from: D0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0126h extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public static final C0126h f1271b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0126h f1272c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0126h f1273d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0126h f1274e = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1275a;

    static {
        f1271b = new C0126h(2, 0);
        f1272c = new C0126h(2, 1);
        f1273d = new C0126h(2, 2);
        f1274e = new C0126h(2, 3);
    }

    public /* synthetic */ C0126h(int r12, int r22) {
        this.f1275a = r22;
        super(r12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [U.d] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [U.d] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [U.d] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24, types: [U.d] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    @Override // B5.e
    public final Object invoke(Object r9, Object r10) {
        switch(this.f1275a) {
            case 0: goto L123;
            case 1: goto L121;
            case 2: goto L119;
            default: goto L4;
        };
    L4:
        InterfaceC0499v r102 = (InterfaceC0499v) r10;
        F r92 = (F) ((InterfaceC0129k) r9);
        r92.f1082z = r102;
        R0 r02 = A0.f1706f;
        a0.d r103 = (a0.d) r102;
        r103.getClass();
        r92.W((Y0.b) C0464d.N(r103, r02));
        Y0.k r03 = (Y0.k) C0464d.N(r103, A0.f1710l);
        if (r92.f1080x == r03) goto L45;
        r92.f1080x = r03;
        r92.B();
        F r04 = r92.s();
        if (r04 == null) goto L9;
        r04.z();
    L9:
        r92.A();
        AbstractC1005p r05 = (AbstractC1005p) r92.f1052B.f1205f;
        if ((r05.f11171d & 4) == 0) goto L45;
    L11:
        if (r05 == null) goto L45;
        if ((r05.f11170c & 4) == 0) goto L43;
        AbstractC0132n r22 = r05;
        ?? r32 = 0;
    L15:
        if (r22 == 0) goto L43;
        if ((r22 instanceof InterfaceC0133o) == true) goto L18;
        if ((r22.f11170c & 4) == 0) goto L41;
        if ((r22 instanceof AbstractC0132n) == false) goto L41;
        AbstractC1005p r42 = r22.f1296t;
        int r52 = 0;
        r22 = r22;
        r32 = r32;
    L27:
        if (r42 == null) goto L39;
        if ((r42.f11170c & 4) == 0) goto L38;
        r52 = r52 + 1;
        r32 = r32;
        if (r52 != 1) goto L33;
        r22 = r42;
        goto L38
    L33:
        if (r32 != 0) goto L35;
        r32 = new U.d(new AbstractC1005p[16]);
    L35:
        if (r22 == 0) goto L37;
        r32.b(r22);
        r22 = 0;
    L37:
        r32.b(r42);
    L38:
        r42 = r42.f11173f;
        r22 = r22;
        r32 = r32;
        goto L27
    L39:
        if (r52 == 1) goto L15;
    L41:
        r22 = AbstractC0124f.f(r32);
        goto L15
    L18:
        InterfaceC0133o r23 = (InterfaceC0133o) r22;
        if ((r23 instanceof C1179b) == false) goto L41;
        ((C1179b) r23).u0();
    L43:
        if ((r05.f11171d & 4) == 0) goto L45;
        r05 = r05.f11173f;
    L45:
        i1 r104 = (i1) C0464d.N(r103, A0.f1715q);
        if (kotlin.jvm.internal.l.c(r92.f1081y, r104) == true) goto L81;
        r92.f1081y = r104;
        AbstractC1005p r105 = (AbstractC1005p) r92.f1052B.f1205f;
        if ((r105.f11171d & 16) == 0) goto L81;
    L49:
        if (r105 == null) goto L81;
        if ((r105.f11170c & 16) == 0) goto L79;
        AbstractC0132n r24 = r105;
        ?? r33 = 0;
    L53:
        if (r24 == 0) goto L79;
        if ((r24 instanceof o0) == true) goto L56;
        if ((r24.f11170c & 16) == 0) goto L77;
        if ((r24 instanceof AbstractC0132n) == false) goto L77;
        AbstractC1005p r43 = r24.f1296t;
        int r53 = 0;
        r24 = r24;
        r33 = r33;
    L63:
        if (r43 == null) goto L75;
        if ((r43.f11170c & 16) == 0) goto L74;
        r53 = r53 + 1;
        r33 = r33;
        if (r53 != 1) goto L69;
        r24 = r43;
        goto L74
    L69:
        if (r33 != 0) goto L71;
        r33 = new U.d(new AbstractC1005p[16]);
    L71:
        if (r24 == 0) goto L73;
        r33.b(r24);
        r24 = 0;
    L73:
        r33.b(r43);
    L74:
        r43 = r43.f11173f;
        r24 = r24;
        r33 = r33;
        goto L63
    L75:
        if (r53 == 1) goto L53;
    L77:
        r24 = AbstractC0124f.f(r33);
        goto L53
    L56:
        ((o0) r24).P();
    L79:
        if ((r105.f11171d & 16) == 0) goto L81;
        r105 = r105.f11173f;
    L81:
        AbstractC1005p r93 = (AbstractC1005p) r92.f1052B.f1205f;
        if ((r93.f11171d & 32768) == 0) goto L118;
    L83:
        if (r93 == null) goto L118;
        if ((r93.f11170c & 32768) == 0) goto L115;
        AbstractC0132n r12 = r93;
        ?? r25 = 0;
    L87:
        if (r12 == 0) goto L115;
        if ((r12 instanceof InterfaceC0130l) == true) goto L90;
        if ((r12.f11170c & 32768) == 0) goto L113;
        if ((r12 instanceof AbstractC0132n) == false) goto L113;
        AbstractC1005p r34 = r12.f1296t;
        int r54 = 0;
        r12 = r12;
        r25 = r25;
    L99:
        if (r34 == null) goto L111;
        if ((r34.f11170c & 32768) == 0) goto L110;
        r54 = r54 + 1;
        r25 = r25;
        if (r54 != 1) goto L105;
        r12 = r34;
        goto L110
    L105:
        if (r25 != 0) goto L107;
        r25 = new U.d(new AbstractC1005p[16]);
    L107:
        if (r12 == 0) goto L109;
        r25.b(r12);
        r12 = 0;
    L109:
        r25.b(r34);
    L110:
        r34 = r34.f11173f;
        r12 = r12;
        r25 = r25;
        goto L99
    L111:
        if (r54 == 1) goto L87;
    L113:
        r12 = AbstractC0124f.f(r25);
        goto L87
    L90:
        AbstractC1005p r13 = ((AbstractC1005p) ((InterfaceC0130l) r12)).f11168a;
        if (r13.f11180r == false) goto L93;
        e0.d(r13);
        goto L113
    L93:
        r13.f11177o = true;
    L115:
        if ((r93.f11171d & 32768) == 0) goto L118;
        r93 = r93.f11173f;
    L118:
        return C1514n.f14137a;
    L119:
        ((F) ((InterfaceC0129k) r9)).Z((InterfaceC1006q) r10);
        return C1514n.f14137a;
    L121:
        ((F) ((InterfaceC0129k) r9)).Y((B0.F) r10);
        return C1514n.f14137a;
    L123:
        ((Number) r10).intValue();
        ((InterfaceC0129k) r9).getClass();
        return C1514n.f14137a;
    }
}
