package D1;

import B.C0045n;
import B3.C0092q;
import L5.C0316u;
import L5.D0;
import L5.InterfaceC0315t;
import O5.InterfaceC0382h;
import java.util.List;
import n3.C1397a;
import o5.C1507g;
import o5.C1510j;
import o5.C1511k;
import o5.C1514n;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1783c;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class Q implements InterfaceC0152i {

    /* renamed from: a, reason: collision with root package name */
    public final V f1396a;

    /* renamed from: b, reason: collision with root package name */
    public final L3.c f1397b;

    /* renamed from: c, reason: collision with root package name */
    public final L5.D f1398c;

    /* renamed from: d, reason: collision with root package name */
    public final x2.i f1399d;

    /* renamed from: e, reason: collision with root package name */
    public final U5.d f1400e;

    /* renamed from: f, reason: collision with root package name */
    public int f1401f;
    public D0 g;

    /* renamed from: h, reason: collision with root package name */
    public final C2.f f1402h;

    /* renamed from: i, reason: collision with root package name */
    public final C0092q f1403i;
    public final C1511k j;

    /* renamed from: k, reason: collision with root package name */
    public final C1511k f1404k;

    /* renamed from: l, reason: collision with root package name */
    public final C0092q f1405l;

    public Q(V r22, List r32, L3.c r42, L5.D r52) {
        this.f1396a = r22;
        this.f1397b = r42;
        this.f1398c = r52;
        this.f1399d = new x2.i(new C0163u(this, null));
        this.f1400e = new U5.d();
        this.f1402h = new C2.f(1);
        this.f1403i = new C0092q(this, r32);
        this.j = I2.b.L(new C0157n(this, 1));
        this.f1404k = I2.b.L(new C0157n(this, 0));
        this.f1405l = new C0092q(r52, new C0045n(this, 6), new N(this, null));
    }

    public static final Object c(Q r42, AbstractC1783c r52) {
        r42.getClass();
        if ((r52 instanceof C0164v) == false) goto L7;
        C0164v r02 = (C0164v) r52;
        int r12 = r02.f1541e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1541e = r12 - Integer.MIN_VALUE;
    L8:
        Object r53 = r02.f1539c;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f1541e;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        U5.d r43 = r02.f1538b;
        Q r03 = r02.f1537a;
        K2.h.R(r53);
        U5.d r54 = r43;
        r42 = r03;
    L31:
        int r14 = r42.f1401f - 1;
        r42.f1401f = r14;     // Catch: Throwable -> L25
        if (r14 != 0) goto L27;
        D0 r15 = r42.g;     // Catch: Throwable -> L25
        if (r15 == null) goto L23;
        r15.cancel(null);     // Catch: Throwable -> L25
    L23:
        r42.g = null;     // Catch: Throwable -> L25
    L27:
        r54.e(null);
        return C1514n.f14137a;
    L25:
        th = move-exception;
        r54.e(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r53);
        r02.f1537a = r42;
        r54 = r42.f1400e;
        r02.f1538b = r54;
        r02.f1541e = 1;
        if (r54.c(r02) != r13) goto L31;
        return r13;
    L7:
        r02 = new C0164v(r42, r52);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [B5.e, u5.i] */
    /* JADX WARN: Type inference failed for: r2v9, types: [B5.e, u5.i] */
    /* JADX WARN: Type inference failed for: r9v12 */
    public static final Object d(Q r9, c0 r10, AbstractC1783c r11) {
        r9.getClass();
        if ((r11 instanceof C0166x) == false) goto L7;
        C0166x r02 = (C0166x) r11;
        int r12 = r02.f1549f;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1549f = r12 - Integer.MIN_VALUE;
    L8:
        Object r112 = r02.f1547d;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f1549f;
        boolean r6 = true;
        if (r22 != 0) goto L73;
        K2.h.R(r112);
        C0316u r113 = r10.f1443b;
        k0 r23 = r9.f1402h.n();     // Catch: Throwable -> L36
        if ((r23 instanceof C0147d) == false) goto L39;
        ?? r24 = r10.f1442a;     // Catch: Throwable -> L36
        InterfaceC1696j r102 = r10.f1445d;     // Catch: Throwable -> L36
        r02.f1544a = r113;     // Catch: Throwable -> L36
        r02.f1549f = 1;     // Catch: Throwable -> L36
        Object r92 = r9.h().b(new K(r9, r102, r24, null), r02);     // Catch: Throwable -> L33
        if (r92 == r13) goto L76;
    L31:
        C0316u r8 = r113;
        r112 = r92;
        InterfaceC0315t r93 = r8;
    L63:
        Throwable r103 = C1510j.a(r112);
        C0316u r94 = (C0316u) r93;
        if (r103 != null) goto L66;
        r94.J(r112);
    L68:
        return C1514n.f14137a;
    L66:
        r94.X(r103);
        goto L68
    L76:
        return r13;
    L33:
        th = th;
    L32:
        th = th;
    L35:
        r9 = r113;
    L62:
        r112 = K2.h.s(th);
        r93 = r9;
        goto L63
    L39:
        if ((r23 instanceof d0) == true) goto L42;
        r6 = r23 instanceof l0;     // Catch: Throwable -> L36
    L42:
        if (r6 == false) goto L57;
        if (r23 != r10.f1444c) goto L54;
        r02.f1544a = r10;     // Catch: Throwable -> L36
        r02.f1545b = r9;     // Catch: Throwable -> L36
        r02.f1546c = r113;     // Catch: Throwable -> L36
        r02.f1549f = 2;     // Catch: Throwable -> L36
        Object r25 = r9.i(r02);     // Catch: Throwable -> L36
        Q r95 = r9;
        if (r25 == r13) goto L75;
    L48:
        ?? r26 = r10.f1442a;     // Catch: Throwable -> L36
        InterfaceC1696j r104 = r10.f1445d;     // Catch: Throwable -> L36
        r02.f1544a = r113;     // Catch: Throwable -> L36
        r02.f1545b = null;     // Catch: Throwable -> L36
        r02.f1546c = null;     // Catch: Throwable -> L36
        r02.f1549f = 3;     // Catch: Throwable -> L36
        r92 = r95.h().b(new K(r95, r104, r26, null), r02);     // Catch: Throwable -> L52
        if (r92 != r13) goto L31;
        return r13;
    L52:
        th = th;
        goto L32
    L75:
        return r13;
    L54:
        kotlin.jvm.internal.l.e(r23, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");     // Catch: Throwable -> L36
        throw ((d0) r23).f1448b;     // Catch: Throwable -> L36
    L57:
        if ((r23 instanceof b0) == false) goto L61;
        throw ((b0) r23).f1441b;     // Catch: Throwable -> L36
    L61:
        throw new I0.f();     // Catch: Throwable -> L36
    L36:
        th = th;
        goto L35
    L73:
        if (r22 == 1) goto L23;
        if (r22 == 2) goto L20;
        if (r22 != 3) goto L19;
        InterfaceC0315t r96 = (InterfaceC0315t) r02.f1544a;
    L14:
        K2.h.R(r112);     // Catch: Throwable -> L16
        r93 = r96;
        goto L63
    L19:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L20:
        C0316u r97 = r02.f1546c;
        Q r105 = r02.f1545b;
        c0 r27 = (c0) r02.f1544a;
        K2.h.R(r112);     // Catch: Throwable -> L16
        r113 = r97;
        r95 = r105;
        r10 = r27;
        goto L48
    L23:
        r96 = (InterfaceC0315t) r02.f1544a;
    L16:
        th = th;
    L7:
        r02 = new C0166x(r9, r11);
        goto L8
    }

    public static final Object e(Q r42, AbstractC1783c r52) {
        r42.getClass();
        if ((r52 instanceof C0167y) == false) goto L7;
        C0167y r02 = (C0167y) r52;
        int r12 = r02.f1554e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1554e = r12 - Integer.MIN_VALUE;
    L8:
        Object r53 = r02.f1552c;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f1554e;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        U5.d r43 = r02.f1551b;
        Q r03 = r02.f1550a;
        K2.h.R(r53);
        U5.d r54 = r43;
        r42 = r03;
    L28:
        int r14 = r42.f1401f + 1;     // Catch: Throwable -> L22
        r42.f1401f = r14;     // Catch: Throwable -> L22
        if (r14 != 1) goto L24;
        r42.g = L5.F.x(r42.f1398c, null, new A(r42, null), 3);     // Catch: Throwable -> L22
    L24:
        r54.e(null);
        return C1514n.f14137a;
    L22:
        th = move-exception;
        r54.e(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r53);
        r02.f1550a = r42;
        r54 = r42.f1400e;
        r02.f1551b = r54;
        r02.f1554e = 1;
        if (r54.c(r02) != r13) goto L28;
        return r13;
    L7:
        r02 = new C0167y(r42, r52);
        goto L8
    }

    public static final Object f(Q r8, boolean r9, InterfaceC1690d r10) {
        r8.getClass();
        if ((r10 instanceof C) == false) goto L7;
        C r02 = (C) r10;
        int r12 = r02.f1339f;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1339f = r12 - Integer.MIN_VALUE;
    L8:
        Object r102 = r02.f1337d;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f1339f;
        if (r22 == 0) goto L18;
        if (r22 == 1) goto L17;
        if (r22 == 2) goto L16;
        if (r22 != 3) goto L15;
        Q r82 = r02.f1334a;
        K2.h.R(r102);
    L42:
        C1507g r103 = (C1507g) r102;
    L43:
        k0 r14 = (k0) r103.f14126a;
        if (((Boolean) r103.f14127b).booleanValue() == false) goto L50;
        r82.f1402h.w(r14);
        return r14;
    L50:
        return r14;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r82 = r02.f1334a;
        K2.h.R(r102);
    L37:
        r103 = (C1507g) r102;
        goto L43
    L17:
        r9 = r02.f1336c;
        k0 r83 = r02.f1335b;
        Q r23 = r02.f1334a;
        K2.h.R(r102);
    L24:
        int r104 = ((Number) r102).intValue();
        boolean r52 = r83 instanceof C0147d;
        if (r52 == false) goto L27;
        int r6 = r83.f1498a;
    L28:
        if (r52 == false) goto L32;
        if (r104 != r6) goto L32;
        return r83;
    L32:
        if (r9 == false) goto L38;
        j0 r92 = r23.h();
        D r105 = new D(r23, null);
        r02.f1334a = r23;
        r02.f1335b = null;
        r02.f1339f = 2;
        r102 = r92.b(r105, r02);
        if (r102 == r13) goto L52;
        r82 = r23;
        goto L37
    L52:
        return r13;
    L38:
        j0 r93 = r23.h();
        E r106 = new E(r23, r6, null);
        r02.f1334a = r23;
        r02.f1335b = null;
        r02.f1339f = 3;
        r102 = r93.c(r106, r02);
        if (r102 == r13) goto L53;
        r82 = r23;
        goto L42
    L53:
        return r13;
    L27:
        r6 = -1;
        goto L28
    L18:
        K2.h.R(r102);
        k0 r107 = r8.f1402h.n();
        if ((r107 instanceof l0) == true) goto L48;
        j0 r24 = r8.h();
        r02.f1334a = r8;
        r02.f1335b = r107;
        r02.f1336c = r9;
        r02.f1339f = 1;
        Integer r25 = r24.a();
        if (r25 == r13) goto L51;
        r23 = r8;
        r83 = r107;
        r102 = r25;
        goto L24
    L51:
        return r13;
    L48:
        throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
    L7:
        r02 = new C(r8, r10);
        goto L8
    }

    public static final Object g(Q r9, boolean r10, AbstractC1783c r11) {
        r9.getClass();
        if ((r11 instanceof F) == false) goto L7;
        F r02 = (F) r11;
        int r12 = r02.f1356n;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1356n = r12 - Integer.MIN_VALUE;
    L8:
        Object r112 = r02.f1354l;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r32 = 0;
        switch(r02.f1356n) {
            case 0: goto L34;
            case 1: goto L31;
            case 2: goto L26;
            case 3: goto L23;
            case 4: goto L18;
            case 5: goto L17;
            case 6: goto L12;
            default: goto L11;
        };
    L12:
        kotlin.jvm.internal.v r92 = (kotlin.jvm.internal.v) r02.f1350c;
        kotlin.jvm.internal.x r102 = (kotlin.jvm.internal.x) r02.f1349b;
        C0146c r03 = (C0146c) r02.f1348a;
        K2.h.R(r112);     // Catch: Throwable -> L15
    L68:
        Object r103 = r102.f12981a;
        if (r103 == null) goto L72;
        r32 = r103.hashCode();
    L72:
        return new C0147d(r103, r32, r92.f12979a);
    L15:
        th = th;
    L76:
        D5.b.i(r03, th);
        throw r03;
    L17:
        boolean r93 = r02.f1352e;
        kotlin.jvm.internal.x r104 = r02.f1351d;
        kotlin.jvm.internal.x r22 = (kotlin.jvm.internal.x) r02.f1350c;
        C0146c r52 = (C0146c) r02.f1349b;
        Q r6 = (Q) r02.f1348a;
        K2.h.R(r112);
    L60:
        r104.f12981a = r112;
        kotlin.jvm.internal.v r105 = new kotlin.jvm.internal.v();
        H r113 = new H(r22, r6, r105, null);     // Catch: Throwable -> L74
        r02.f1348a = r52;     // Catch: Throwable -> L74
        r02.f1349b = r22;     // Catch: Throwable -> L74
        r02.f1350c = r105;     // Catch: Throwable -> L74
        r02.f1351d = null;     // Catch: Throwable -> L74
        r02.f1356n = 6;     // Catch: Throwable -> L74
        if (r93 == false) goto L64;
        r6.getClass();     // Catch: Throwable -> L74
        Object r94 = r113.invoke(r02);     // Catch: Throwable -> L74
    L65:
        if (r94 == r13) goto L91;
        r92 = r105;
        r102 = r22;
        goto L68
    L91:
        return r13;
    L64:
        r94 = r6.h().b(new C0165w(r113, null), r02);     // Catch: Throwable -> L74
    L74:
        th = th;
        r03 = r52;
        goto L76
    L18:
        boolean r106 = r02.f1352e;
        Q r95 = (Q) r02.f1348a;
        K2.h.R(r112);     // Catch: C0146c -> L21
    L88:
        return (C0147d) r112;
    L23:
        r10 = r02.f1352e;
        r9 = (Q) r02.f1348a;
        K2.h.R(r112);     // Catch: C0146c -> L21
    L51:
        int r114 = ((Number) r112).intValue();     // Catch: C0146c -> L21
        j0 r23 = r9.h();     // Catch: C0146c -> L21
        G r53 = new G(r9, r114, null);     // Catch: C0146c -> L21
        r02.f1348a = r9;     // Catch: C0146c -> L21
        r02.f1352e = r10;     // Catch: C0146c -> L21
        r02.f1356n = 4;     // Catch: C0146c -> L21
        r112 = r23.c(r53, r02);     // Catch: C0146c -> L21
        if (r112 != r13) goto L88;
        return r13;
    L26:
        int r96 = r02.f1353f;
        r10 = r02.f1352e;
        Object r24 = r02.f1349b;
        Q r54 = (Q) r02.f1348a;
        K2.h.R(r112);     // Catch: C0146c -> L29
    L46:
        return new C0147d(r24, r96, ((Number) r112).intValue());
    L29:
        e = e;
        r9 = r54;
    L56:
        r22 = new kotlin.jvm.internal.x();
        L3.c r55 = r9.f1397b;
        r02.f1348a = r9;
        r02.f1349b = e;
        r02.f1350c = r22;
        r02.f1351d = r22;
        r02.f1352e = r10;
        r02.f1356n = 5;
        Object r56 = ((C1397a) r55.f3528b).invoke(e);
        if (r56 == r13) goto L90;
        r6 = r9;
        r93 = r10;
        r104 = r22;
        r52 = e;
        r112 = r56;
        goto L60
    L90:
        return r13;
    L31:
        r10 = r02.f1352e;
        r9 = (Q) r02.f1348a;
        K2.h.R(r112);     // Catch: C0146c -> L21
    L39:
        if (r112 == null) goto L41;
        int r25 = r112.hashCode();     // Catch: C0146c -> L21
    L42:
        j0 r57 = r9.h();     // Catch: C0146c -> L21
        r02.f1348a = r9;     // Catch: C0146c -> L21
        r02.f1349b = r112;     // Catch: C0146c -> L21
        r02.f1352e = r10;     // Catch: C0146c -> L21
        r02.f1353f = r25;     // Catch: C0146c -> L21
        r02.f1356n = 2;     // Catch: C0146c -> L21
        Integer r58 = r57.a();     // Catch: C0146c -> L21
        if (r58 == r13) goto L89;
        r54 = r9;
        r96 = r25;
        r24 = r112;
        r112 = r58;
        goto L46
    L89:
        return r13;
    L41:
        r25 = 0;
        goto L42
    L34:
        K2.h.R(r112);
        if (r10 == false) goto L48;
        r02.f1348a = r9;     // Catch: C0146c -> L21
        r02.f1352e = r10;     // Catch: C0146c -> L21
        r02.f1356n = 1;     // Catch: C0146c -> L21
        r112 = r9.j(r02);     // Catch: C0146c -> L21
        if (r112 != r13) goto L39;
        return r13;
    L48:
        j0 r115 = r9.h();     // Catch: C0146c -> L21
        r02.f1348a = r9;     // Catch: C0146c -> L21
        r02.f1352e = r10;     // Catch: C0146c -> L21
        r02.f1356n = 3;     // Catch: C0146c -> L21
        r112 = r115.a();     // Catch: C0146c -> L21
        if (r112 != r13) goto L51;
        return r13;
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L21:
        e = e;
    L7:
        r02 = new F(r9, r11);
        goto L8
    }

    @Override // D1.InterfaceC0152i
    public final Object a(B5.e r42, AbstractC1789i r52) {
        o0 r02 = (o0) r52.getContext().get(n0.f1517a);
        if (r02 == null) goto L6;
        r02.a(this);
    L6:
        return L5.F.G(new o0(r02, this), new L(this, r42, null), r52);
    }

    @Override // D1.InterfaceC0152i
    public final InterfaceC0382h b() {
        return this.f1399d;
    }

    public final j0 h() {
        return (j0) this.f1404k.getValue();
    }

    public final Object i(AbstractC1783c r6) {
        if ((r6 instanceof B) == false) goto L7;
        B r02 = (B) r6;
        int r12 = r02.f1333e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1333e = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.f1331c;
        Object r13 = EnumC1740a.f15587a;
        int r22 = r02.f1333e;
        if (r22 == 0) goto L20;
        if (r22 == 1) goto L19;
        if (r22 != 2) goto L18;
        int r14 = r02.f1330b;
        Q r03 = r02.f1329a;
        K2.h.R(r62);     // Catch: Throwable -> L15
    L29:
        return C1514n.f14137a;
    L15:
        Throwable th = th;
    L33:
        r03.f1402h.w(new d0(r14, th));
        throw th;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        Q r23 = r02.f1329a;
        K2.h.R(r62);
    L24:
        int r63 = ((Number) r62).intValue();
        C0092q r42 = r23.f1403i;     // Catch: Throwable -> L31
        r02.f1329a = r23;     // Catch: Throwable -> L31
        r02.f1330b = r63;     // Catch: Throwable -> L31
        r02.f1333e = 2;     // Catch: Throwable -> L31
        if (r42.K(r02) != r13) goto L29;
        return r13;
    L31:
        th = move-exception;
        r14 = r63;
        th = th;
        r03 = r23;
        goto L33
    L20:
        K2.h.R(r62);
        j0 r64 = h();
        r02.f1329a = this;
        r02.f1333e = 1;
        r62 = r64.a();
        if (r62 != r13) goto L23;
        return r13;
    L23:
        r23 = this;
    L7:
        r02 = new B(this, r6);
        goto L8
    }

    public final Object j(AbstractC1783c r52) {
        return ((Y) this.j.getValue()).a(new r(3, null), r52);
    }

    public final Object k(Object r12, boolean r13, AbstractC1783c r14) {
        if ((r14 instanceof O) == false) goto L7;
        O r02 = (O) r14;
        int r15 = r02.f1388d;
        if ((r15 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1388d = r15 - Integer.MIN_VALUE;
    L8:
        Object r142 = r02.f1386b;
        EnumC1740a r16 = EnumC1740a.f15587a;
        int r22 = r02.f1388d;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        kotlin.jvm.internal.v r122 = r02.f1385a;
        K2.h.R(r142);
    L19:
        return new Integer(r122.f12979a);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r142);
        kotlin.jvm.internal.v r143 = new kotlin.jvm.internal.v();
        Y r23 = (Y) this.j.getValue();
        P r10 = new P(r143, this, r12, r13, null);
        r02.f1385a = r143;
        r02.f1388d = 1;
        if (r23.b(r10, r02) != r16) goto L17;
        return r16;
    L17:
        r122 = r143;
    L7:
        r02 = new O(this, r14);
        goto L8
    }
}
