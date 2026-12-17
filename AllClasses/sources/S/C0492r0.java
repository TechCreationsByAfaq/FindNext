package S;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import o5.C1514n;
import r.AbstractC1589G;
import r.C1585C;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: S.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0492r0 extends AbstractC1789i implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public List f6536a;

    /* renamed from: b, reason: collision with root package name */
    public List f6537b;

    /* renamed from: c, reason: collision with root package name */
    public List f6538c;

    /* renamed from: d, reason: collision with root package name */
    public C1585C f6539d;

    /* renamed from: e, reason: collision with root package name */
    public C1585C f6540e;

    /* renamed from: f, reason: collision with root package name */
    public C1585C f6541f;

    /* renamed from: l, reason: collision with root package name */
    public Set f6542l;

    /* renamed from: m, reason: collision with root package name */
    public C1585C f6543m;

    /* renamed from: n, reason: collision with root package name */
    public int f6544n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ S f6545o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0494s0 f6546p;

    public C0492r0(C0494s0 r12, InterfaceC1690d r22) {
        this.f6546p = r12;
        super(3, r22);
    }

    public static final void c(C0494s0 r23, List r24, List r25, List r26, C1585C r27, C1585C r28, C1585C r29, C1585C r30) {
        Object r42 = r23.f6551b;
        monitor-enter(r42);
        r24.clear();     // Catch: Throwable -> L7
        r25.clear();     // Catch: Throwable -> L7
        int r52 = r26.size();     // Catch: Throwable -> L7
        int r7 = 0;
    L5:
        if (r7 >= r52) goto L9;
        C0495t r9 = (C0495t) r26.get(r7);     // Catch: Throwable -> L7
        r9.a();     // Catch: Throwable -> L7
        r23.G(r9);     // Catch: Throwable -> L7
        r7 = r7 + 1;     // Catch: Throwable -> L7
        goto L5
    L9:
        r26.clear();     // Catch: Throwable -> L7
        Object[] r53 = r27.f14997b;     // Catch: Throwable -> L7
        long[] r72 = r27.f14996a;     // Catch: Throwable -> L7
        int r8 = r72.length - 2;
        long r14 = -9187201950435737472L;
        if (r8 < 0) goto L24;
        int r92 = 0;
    L12:
        long r11 = r72[r92];     // Catch: Throwable -> L7
        long[] r10 = r72;
        if (((((~r11) << 7) & r11) & r14) == r14) goto L22;
        int r6 = 8 - ((~(r92 - r8)) >>> 31);     // Catch: Throwable -> L7
        int r73 = 0;
    L15:
        if (r73 >= r6) goto L21;
        if ((r11 & 255) >= 128) goto L19;
        C0495t r142 = (C0495t) r53[(r92 << 3) + r73];     // Catch: Throwable -> L7
        r142.a();     // Catch: Throwable -> L7
        r23.G(r142);     // Catch: Throwable -> L7
    L19:
        r11 = r11 >> 8;     // Catch: Throwable -> L7
        r73 = r73 + 1;     // Catch: Throwable -> L7
        goto L15
    L21:
        if (r6 != 8) goto L24;
    L22:
        if (r92 == r8) goto L24;
        r92 = r92 + 1;     // Catch: Throwable -> L7
        r72 = r10;
        r14 = -9187201950435737472L;
    L24:
        r27.b();     // Catch: Throwable -> L7
        Object[] r12 = r28.f14997b;     // Catch: Throwable -> L7
        long[] r54 = r28.f14996a;     // Catch: Throwable -> L7
        int r62 = r54.length - 2;
        if (r62 < 0) goto L39;
        int r74 = 0;
    L27:
        long r82 = r54[r74];     // Catch: Throwable -> L7
        if (((((~r82) << 7) & r82) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L37;
        int r102 = 8 - ((~(r74 - r62)) >>> 31);     // Catch: Throwable -> L7
        int r112 = 0;
    L30:
        if (r112 >= r102) goto L36;
        if ((r82 & 255) >= 128) goto L34;
        ((C0495t) r12[(r74 << 3) + r112]).g();     // Catch: Throwable -> L7
    L34:
        r82 = r82 >> 8;     // Catch: Throwable -> L7
        r112 = r112 + 1;     // Catch: Throwable -> L7
        goto L30
    L36:
        if (r102 != 8) goto L39;
    L37:
        if (r74 == r62) goto L39;
        r74 = r74 + 1;     // Catch: Throwable -> L7
    L39:
        r28.b();     // Catch: Throwable -> L7
        r29.b();     // Catch: Throwable -> L7
        Object[] r13 = r30.f14997b;     // Catch: Throwable -> L7
        long[] r22 = r30.f14996a;     // Catch: Throwable -> L7
        int r55 = r22.length - 2;
        if (r55 < 0) goto L56;
        int r63 = 0;
    L42:
        long r75 = r22[r63];     // Catch: Throwable -> L7
        if (((((~r75) << 7) & r75) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L54;
        int r93 = 8 - ((~(r63 - r55)) >>> 31);     // Catch: Throwable -> L7
        int r103 = 0;
    L45:
        if (r103 >= r93) goto L51;
        if ((r75 & 255) >= 128) goto L49;
        C0495t r113 = (C0495t) r13[(r63 << 3) + r103];     // Catch: Throwable -> L7
        r113.a();     // Catch: Throwable -> L7
        r23.G(r113);     // Catch: Throwable -> L7
    L49:
        r75 = r75 >> 8;     // Catch: Throwable -> L7
        r103 = r103 + 1;     // Catch: Throwable -> L7
        goto L45
    L51:
        if (r93 != 8) goto L56;
    L54:
        if (r63 == r55) goto L56;
        r63 = r63 + 1;     // Catch: Throwable -> L7
    L56:
        r30.b();     // Catch: Throwable -> L7
        monitor-exit(r42);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static final void d(List r52, C0494s0 r6) {
        r52.clear();
        Object r02 = r6.f6551b;
        monitor-enter(r02);
        ArrayList r12 = r6.j;     // Catch: Throwable -> L7
        int r22 = r12.size();     // Catch: Throwable -> L7
        int r32 = 0;
    L5:
        if (r32 >= r22) goto L9;
        r52.add((V) r12.get(r32));     // Catch: Throwable -> L7
        r32 = r32 + 1;     // Catch: Throwable -> L7
        goto L5
    L9:
        r6.j.clear();     // Catch: Throwable -> L7
        monitor-exit(r02);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // B5.f
    public final Object invoke(Object r22, Object r32, Object r42) {
        L5.D r23 = (L5.D) r22;
        C0494s0 r02 = this.f6546p;
        C0492r0 r24 = new C0492r0(r02, (InterfaceC1690d) r42);
        r24.f6545o = (S) r32;
        r24.invokeSuspend(C1514n.f14137a);
        return EnumC1740a.f15587a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0115 -> B:25:0x011c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x012b -> B:12:0x0093). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r25) {
        EnumC1740a r12 = EnumC1740a.f15587a;
        int r22 = this.f6544n;
        char r32 = 2;
        int r42 = 1;
        if (r22 == 0) goto L11;
        if (r22 == 1) goto L9;
        if (r22 != 2) goto L8;
        C1585C r23 = this.f6543m;
        Set r52 = this.f6542l;
        C1585C r6 = this.f6541f;
        C1585C r7 = this.f6540e;
        C1585C r8 = this.f6539d;
        ?? r9 = this.f6538c;
        ?? r10 = this.f6537b;
        ?? r11 = this.f6536a;
        S r122 = this.f6545o;
        K2.h.R(r25);
        ArrayList r15 = r11;
        U.f r112 = r52;
        char r53 = 2;
        EnumC1740a r92 = r12;
        C1585C r13 = r7;
        ArrayList r72 = r9;
        C1585C r123 = r23;
        S r24 = r122;
        C1585C r102 = r6;
        ArrayList r62 = r10;
    L25:
        C0494s0.q(this.f6546p);
        r32 = r53;
        ArrayList r54 = r15;
        r42 = 1;
        EnumC1740a r21 = r92;
        C1585C r93 = r13;
        r12 = r21;
    L12:
        Object r132 = this.f6546p.f6551b;
        monitor-enter(r132);
        monitor-exit(r132);
        C0494s0 r133 = this.f6546p;
        this.f6545o = r24;
        this.f6536a = r54;
        this.f6537b = r62;
        this.f6538c = r72;
        this.f6539d = r8;
        this.f6540e = r93;
        this.f6541f = r102;
        this.f6542l = r112;
        this.f6543m = r123;
        this.f6544n = r42;
        if (C0494s0.p(r133, this) != r12) goto L18;
        return r12;
    L18:
        r15 = r54;
        ArrayList r14 = r62;
        ArrayList r134 = r72;
        U.f r16 = r112;
        C1585C r113 = r93;
        C1585C r94 = r123;
    L10:
        C1585C r124 = r8;
        if (C0494s0.t(this.f6546p) == false) goto L26;
        EnumC1740a r17 = r12;
        C1585C r18 = r102;
        C1585C r252 = r113;
        ArrayList r33 = r134;
        ArrayList r19 = r14;
        C0491q0 r82 = new C0491q0(this.f6546p, r102, r94, r15, r14, r124, r134, r252, r16);
        this.f6545o = r24;
        this.f6536a = r15;
        this.f6537b = r19;
        this.f6538c = r33;
        this.f6539d = r124;
        this.f6540e = r252;
        this.f6541f = r18;
        this.f6542l = r16;
        r123 = r94;
        this.f6543m = r123;
        r53 = 2;
        this.f6544n = 2;
        r92 = r17;
        if (r24.b(r82, this) != r92) goto L24;
        return r92;
    L24:
        r8 = r124;
        r102 = r18;
        r112 = r16;
        r62 = r19;
        r13 = r252;
        r72 = r33;
        goto L25
    L26:
        C1585C r73 = r113;
        r123 = r94;
        r8 = r124;
        r112 = r16;
        r42 = 1;
        r62 = r14;
        r12 = r12;
        r93 = r73;
        r72 = r134;
        r32 = r32;
        r54 = r15;
        goto L12
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        C1585C r26 = this.f6543m;
        Set r55 = this.f6542l;
        C1585C r63 = this.f6541f;
        C1585C r74 = this.f6540e;
        r8 = this.f6539d;
        ?? r95 = this.f6538c;
        ?? r103 = this.f6537b;
        ?? r114 = this.f6536a;
        S r125 = this.f6545o;
        K2.h.R(r25);
        r16 = r55;
        r134 = r95;
        r14 = r103;
        r15 = r114;
        r94 = r26;
        r102 = r63;
        r113 = r74;
        r24 = r125;
        goto L10
    L11:
        K2.h.R(r25);
        r24 = this.f6545o;
        r54 = new ArrayList();
        r62 = new ArrayList();
        r72 = new ArrayList();
        int r83 = AbstractC1589G.f15004a;
        r8 = new C1585C();
        r93 = new C1585C();
        r102 = new C1585C();
        r112 = new U.f(r102);
        r123 = new C1585C();
        goto L12
    }
}
