package D0;

import B0.C0062l;
import B0.InterfaceC0066p;
import C.C0110l;
import java.util.Map;
import r.AbstractC1588F;

/* loaded from: classes.dex */
public abstract class Q extends B0.O implements W, B0.H {

    /* renamed from: f, reason: collision with root package name */
    public boolean f1171f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f1172l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1173m;

    /* renamed from: n, reason: collision with root package name */
    public final B0.C f1174n;

    /* renamed from: o, reason: collision with root package name */
    public r.v f1175o;

    /* renamed from: p, reason: collision with root package name */
    public r.v f1176p;

    public Q() {
        this.f1174n = new B0.C(this, 0);
    }

    public static void p0(d0 r12) {
        d0 r02 = r12.f1243r;
        if (r02 == null) goto L5;
        F r03 = r02.f1242q;
    L6:
        F r13 = r12.f1242q;
        if (kotlin.jvm.internal.l.c(r03, r13) == true) goto L9;
        r13.f1053C.f1161r.f1141y.f();
        return;
    L9:
        InterfaceC0119a r14 = r13.f1053C.f1161r.o();
        if (r14 == null) goto L16;
        G r15 = ((L) r14).f1141y;
        if (r15 == null) goto L17;
        r15.f();
        return;
    L17:
        return;
    L16:
        return;
    L5:
        r03 = null;
        goto L6
    }

    @Override // Y0.b
    public final /* synthetic */ int G(float r12) {
        return S0.r.c(r12, this);
    }

    @Override // D0.W
    public final void J(boolean r12) {
        this.f1171f = r12;
    }

    @Override // Y0.b
    public final /* synthetic */ long O(long r12) {
        return S0.r.h(r12, this);
    }

    @Override // Y0.b
    public final /* synthetic */ float Q(long r12) {
        return S0.r.g(r12, this);
    }

    @Override // B0.O
    public final int V(C0062l r52) {
        if (k0() == true) goto L5;
        return Integer.MIN_VALUE;
    L5:
        int r53 = e0(r52);
        if (r53 != Integer.MIN_VALUE) goto L9;
        return Integer.MIN_VALUE;
    L9:
        return r53 + ((int) (this.f427e & 4294967295L));
    }

    @Override // Y0.b
    public final long W(float r32) {
        return S0.r.i(f0(r32), this);
    }

    @Override // Y0.b
    public final float c0(int r22) {
        return r22 / b();
    }

    public abstract int e0(C0062l r12);

    @Override // Y0.b
    public final float f0(float r22) {
        return r22 / b();
    }

    public final void g0(n0 r55) {
        if (this.f1173m == false) goto L6;
        return;
    L6:
        if (r55.f1297a.r() == null) goto L172;
        r.v r22 = this.f1176p;
        if (r22 != null) goto L11;
        r22 = new r.v();
        this.f1176p = r22;
    L11:
        r.v r32 = this.f1175o;
        if (r32 != null) goto L14;
        r32 = new r.v();
        this.f1175o = r32;
    L14:
        Object[] r42 = r32.f15072b;
        float[] r52 = r32.f15073c;
        long[] r6 = r32.f15071a;
        int r7 = r6.length - 2;
        char r9 = 7;
        long r15 = -9187201950435737472L;
        int r8 = 8;
        if (r7 < 0) goto L101;
        int r10 = 0;
    L17:
        long r11 = r6[r10];
        if (((((~r11) << r9) & r11) & r15) == r15) goto L98;
        int r13 = 8 - ((~(r10 - r7)) >>> 31);
        int r14 = 0;
    L20:
        if (r14 >= r13) goto L95;
        if ((r11 & 255) >= 128) goto L93;
        int r222 = (r10 << 3) + r14;
        Object r92 = r42[r222];
        float r223 = r52[r222];
        if (r92 == null) goto L26;
        int r24 = r92.hashCode();
    L27:
        int r242 = r24 * (-862048943);
        int r243 = r242 ^ (r242 << 16);
        int r82 = r243 >>> 7;
        int r152 = r243 & 127;
        Object[] r16 = r42;
        int r43 = r22.f15074d;
        int r244 = r82 & r43;
        float[] r30 = r52;
        int r29 = 0;
    L28:
        long[] r53 = r22.f15071a;
        int r31 = r244 >> 3;
        long[] r33 = r6;
        int r62 = (r244 & 7) << 3;
        int r322 = 1;
        long r54 = (r53[r31] >>> r62) | ((r53[r31 + 1] << (64 - r62)) & ((-r62) >> 63));
        long r02 = r152;
        int r312 = r13;
        int r38 = r14;
        long r132 = r54 ^ (r02 * 72340172838076673L);
        long r133 = ((r132 - 72340172838076673L) & (~r132)) & (-9187201950435737472L);
    L30:
        if (r133 == 0) goto L35;
        int r34 = (r244 + (Long.numberOfTrailingZeros(r133) >> 3)) & r43;
        int r36 = r152;
        if (kotlin.jvm.internal.l.c(r22.f15072b[r34], r92) == true) goto L33;
        r133 = r133 & (r133 - 1);
        r152 = r36;
        goto L30
    L33:
        r.v r12 = r22;
        r.v r39 = r32;
        int r44 = r7;
        int r142 = r10;
        long r47 = r11;
        int r03 = r34;
    L89:
        if (r03 >= 0) goto L91;
        r03 = ~r03;
    L91:
        r12.f15072b[r03] = r92;
        r12.f15073c[r03] = r223;
        int r23 = 8;
    L94:
        r11 = r47 >> r23;
        r8 = r23;
        r10 = r142;
        r42 = r16;
        r52 = r30;
        r13 = r312;
        r6 = r33;
        r32 = r39;
        r7 = r44;
        r14 = r38 + 1;
        r22 = r12;
        goto L20
    L35:
        int r362 = r152;
        if (((r54 & ((~r54) << 6)) & (-9187201950435737472L)) != 0) goto L37;
        r29 = r29 + 8;
        r244 = (r244 + r29) & r43;
        r22 = r22;
        r13 = r312;
        r6 = r33;
        r152 = r362;
        r14 = r38;
        goto L28
    L37:
        int r45 = r22.b(r82);
        if (r22.f15076f == 0) goto L40;
    L41:
        long r49 = r02;
        r12 = r22;
        r39 = r32;
        r44 = r7;
        r142 = r10;
        r47 = r11;
    L84:
        r12.f15075e++;
        int r04 = r12.f15076f;
        long[] r25 = r12.f15071a;
        int r35 = r45 >> 3;
        long r56 = r25[r35];
        int r72 = (r45 & 7) << 3;
        if (((r56 >> r72) & 255) == 128) goto L88;
        r322 = 0;
    L88:
        r12.f15076f = r04 - r322;
        int r05 = r12.f15074d;
        long r57 = (r56 & (~(255 << r72))) | (r49 << r72);
        r25[r35] = r57;
        r25[(((r45 - 7) & r05) + (r05 & 7)) >> 3] = r57;
        r03 = ~r45;
        goto L89
    L40:
        if (((r22.f15071a[r45 >> 3] >> ((r45 & 7) << 3)) & 255) == 254) goto L41;
        int r46 = r22.f15074d;
        if (r46 > 8) goto L45;
    L72:
        r49 = r02;
        r12 = r22;
        r39 = r32;
        r44 = r7;
        int r40 = r82;
        r142 = r10;
        r47 = r11;
        int r73 = 0;
        int r06 = AbstractC1588F.d(r12.f15074d);
        long[] r26 = r12.f15071a;
        Object[] r37 = r12.f15072b;
        float[] r48 = r12.f15073c;
        int r58 = r12.f15074d;
        r12.d(r06);
        long[] r07 = r12.f15071a;
        Object[] r63 = r12.f15072b;
        float[] r83 = r12.f15073c;
        int r102 = r12.f15074d;
        int r112 = 0;
    L73:
        if (r112 >= r58) goto L83;
        if (((r26[r112 >> 3] >> ((r112 & 7) << 3)) & 255) >= 128) goto L81;
        Object r122 = r37[r112];
        if (r122 == null) goto L79;
        int r134 = r122.hashCode();
    L80:
        int r135 = r134 * (-862048943);
        int r136 = r135 ^ (r135 << 16);
        int r153 = r12.b(r136 >>> 7);
        float[] r245 = r83;
        long r74 = r136 & 127;
        int r137 = r153 >> 3;
        int r292 = (r153 & 7) << 3;
        long[] r363 = r26;
        Object[] r372 = r37;
        long r27 = (r07[r137] & (~(255 << r292))) | (r74 << r292);
        r07[r137] = r27;
        r07[(((r153 - 7) & r102) + (r102 & 7)) >> 3] = r27;
        r63[r153] = r122;
        r245[r153] = r48[r112];
    L82:
        r112 = r112 + 1;
        r83 = r245;
        r26 = r363;
        r37 = r372;
        r73 = 0;
        goto L73
    L79:
        r134 = r73;
        goto L80
    L81:
        r363 = r26;
        r372 = r37;
        r245 = r83;
    L83:
        r45 = r12.b(r40);
        goto L84
    L45:
        if (Long.compare((r22.f15075e * 32) ^ Long.MIN_VALUE, (r46 * 25) ^ Long.MIN_VALUE) > 0) goto L72;
        long[] r410 = r22.f15071a;
        int r59 = r22.f15074d;
        Object[] r64 = r22.f15072b;
        float[] r138 = r22.f15073c;
        AbstractC1588F.a(r410, r59);
        r39 = r32;
        int r310 = -1;
        int r154 = 0;
    L47:
        if (r154 == r59) goto L70;
        int r246 = r154 >> 3;
        int r293 = (r154 & 7) << 3;
        long r402 = (r410[r246] >> r293) & 255;
        if (r402 == 128) goto L50;
        if (r402 != 254) goto L53;
        Object r403 = r64[r154];
        if (r403 == null) goto L57;
        int r404 = r403.hashCode();
    L58:
        int r405 = r404 * (-862048943);
        int r406 = r405 ^ (r405 << 16);
        int r143 = r406 >>> 7;
        int r422 = r22.b(r143);
        int r144 = r143 & r59;
        int r442 = r7;
        if ((((r422 - r144) & r59) / 8) != (((r154 - r144) & r59) / 8)) goto L62;
        long r472 = r11;
        long r492 = r02;
        r410[r246] = (r410[r246] & (~(255 << r293))) | ((r406 & 127) << r293);
        r410[r410.length - 1] = (r410[0] & 72057594037927935L) | Long.MIN_VALUE;
        r154 = r154 + 1;
        r10 = r10;
    L61:
        r7 = r442;
        r11 = r472;
        r02 = r492;
        goto L47
    L62:
        r492 = r02;
        int r145 = r10;
        r472 = r11;
        int r08 = r422 >> 3;
        long r103 = r410[r08];
        int r17 = (r422 & 7) << 3;
        if (((r103 >> r17) & 255) != 128) goto L65;
        r.v r432 = r22;
        r410[r08] = ((~(255 << r17)) & r103) | ((r406 & 127) << r17);
        r410[r246] = (r410[r246] & (~(255 << r293))) | (128 << r293);
        r64[r422] = r64[r154];
        r64[r154] = null;
        r138[r422] = r138[r154];
        r138[r154] = 0.0f;
        int r407 = r82;
        float[] r28 = r138;
        r310 = r154;
    L69:
        r410[r410.length - 1] = (r410[0] & 72057594037927935L) | Long.MIN_VALUE;
        r154 = r154 + 1;
        r138 = r28;
        r10 = r145;
        r82 = r407;
        r22 = r432;
        goto L61
    L65:
        r432 = r22;
        long r75 = r406 & 127;
        r407 = r82;
        r28 = r138;
        r410[r08] = (r75 << r17) | (r103 & (~(255 << r17)));
        if (r310 != (-1)) goto L68;
        r310 = AbstractC1588F.b(r410, r154 + 1, r59);
    L68:
        r64[r310] = r64[r422];
        r64[r422] = r64[r154];
        r64[r154] = r64[r310];
        r28[r310] = r28[r422];
        r28[r422] = r28[r154];
        r28[r154] = r28[r310];
        r154 = r154 - 1;
        goto L69
    L57:
        r404 = 0;
        goto L58
    L53:
        r154 = r154 + 1;
        goto L47
    L50:
        int r532 = r154;
        r154 = r154 + 1;
        r310 = r532;
        goto L47
    L70:
        r49 = r02;
        r12 = r22;
        r44 = r7;
        r40 = r82;
        r142 = r10;
        r47 = r11;
        r12.f15076f = AbstractC1588F.c(r12.f15074d) - r12.f15075e;
        goto L83
    L26:
        r24 = 0;
        goto L27
    L93:
        r12 = r22;
        r39 = r32;
        r16 = r42;
        r30 = r52;
        r33 = r6;
        r44 = r7;
        r23 = r8;
        r47 = r11;
        r312 = r13;
        r38 = r14;
        r142 = r10;
        goto L94
    L95:
        r.v r18 = r22;
        r.v r392 = r32;
        Object[] r162 = r42;
        float[] r302 = r52;
        long[] r332 = r6;
        int r443 = r7;
        int r146 = r10;
        if (r13 != r8) goto L102;
        r10 = r146;
        r7 = r443;
    L99:
        if (r10 == r7) goto L102;
        r10 = r10 + 1;
        r22 = r18;
        r42 = r162;
        r52 = r302;
        r6 = r332;
        r32 = r392;
        r8 = 8;
        r9 = 7;
        r15 = -9187201950435737472L;
    L102:
        r392.a();
        E0.B r09 = l0().f1070n;
        if (r09 == null) goto L107;
        l0 r010 = r09.getSnapshotObserver();
        if (r010 == null) goto L107;
        r010.a(r55, C0123e.f1253c, new C0110l(4, r55, this));
    L107:
        r.v r311 = r392;
        Object[] r011 = r311.f15072b;
        long[] r210 = r311.f15071a;
        int r313 = r210.length - 2;
        if (r313 < 0) goto L143;
        int r411 = 0;
    L112:
        long r65 = r210[r411];
        if (((((~r65) << 7) & r65) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L141;
        int r84 = 8 - ((~(r411 - r313)) >>> 31);
        long r139 = r65;
        int r66 = 0;
    L115:
        if (r66 >= r84) goto L138;
        if ((r139 & 255) >= 128) goto L136;
        if (r011[(r411 << 3) + r66] != null) goto L134;
        if (r18.c(null) >= 0) goto L136;
        Q r93 = n0();
        if (r93 == null) goto L136;
    L125:
        r.v r104 = r93.f1175o;
        if (r104 != null) goto L128;
    L130:
        r93 = r93.n0();
        if (r93 != null) goto L125;
    L128:
        if (r104.c(null) < 0) goto L130;
    L134:
        throw new ClassCastException();
    L136:
        r139 = r139 >> 8;
        r66 = r66 + 1;
        goto L115
    L138:
        if (r84 != 8) goto L143;
    L141:
        if (r411 == r313) goto L143;
        r411 = r411 + 1;
    L143:
        r18.a();
        return;
    L98:
        r18 = r22;
        r392 = r32;
        r162 = r42;
        r302 = r52;
        r332 = r6;
        goto L99
    L101:
        r18 = r22;
        r392 = r32;
        goto L102
    }

    @Override // B0.H
    public final B0.G i(int r8, int r9, Map r10, B5.c r11) {
        if ((r8 & (-16777216)) == 0) goto L5;
    L8:
        D5.b.P("Size(" + r8 + " x " + r9 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    L5:
        if (((-16777216) & r9) != 0) goto L8;
        return new O(r8, r9, r10, r11, this);
    }

    public abstract Q i0();

    public abstract InterfaceC0066p j0();

    public abstract boolean k0();

    public abstract F l0();

    public abstract B0.G m0();

    public abstract Q n0();

    public abstract long o0();

    @Override // B0.InterfaceC0063m
    public boolean q() {
        return false;
    }

    public abstract void q0();

    @Override // Y0.b
    public final /* synthetic */ long s(long r12) {
        return S0.r.f(r12, this);
    }

    @Override // Y0.b
    public final float t(float r22) {
        return b() * r22;
    }

    @Override // Y0.b
    public final /* synthetic */ float z(long r12) {
        return S0.r.e(r12, this);
    }
}
