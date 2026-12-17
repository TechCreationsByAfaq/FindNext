package v;

import S.C0464d;
import S.C0467e0;
import a.AbstractC0552a;
import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import e0.InterfaceC1006q;
import i0.C1180c;
import k0.C1243c;
import k0.C1246f;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1783c;
import x.C1900q0;
import x.C1903s0;
import x0.C1926o;

/* renamed from: v.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1807m implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public C1243c f16039a;

    /* renamed from: b, reason: collision with root package name */
    public final H f16040b;

    /* renamed from: c, reason: collision with root package name */
    public final C0467e0 f16041c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f16042d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16043e;

    /* renamed from: f, reason: collision with root package name */
    public long f16044f;

    /* renamed from: l, reason: collision with root package name */
    public C1926o f16045l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1006q f16046m;

    public C1807m(Context r6, k0 r7) {
        H r02 = new H(r6, l0.M.D(r7.f16033a));
        this.f16040b = r02;
        C1514n r62 = C1514n.f14137a;
        this.f16041c = C0464d.M(r62, S.Q.f6393c);
        this.f16042d = true;
        this.f16044f = 0;
        SuspendPointerInputElement r32 = new SuspendPointerInputElement(r62, null, new C1806l(this, null), 6);
        if (Build.VERSION.SDK_INT < 31) goto L5;
        G r63 = new G(this, r02);
    L6:
        this.f16046m = S0.r.d(r32, r63);
        return;
    L5:
        r63 = new G(this, r02, r7);
        goto L6
    }

    @Override // v.m0
    public final long a(long r18, int r20, C1180c r21) {
        if (C1246f.e(this.f16044f) == false) goto L6;
        r21.getClass();
        C1903s0 r32 = (C1903s0) r21.f12478b;
        return new C1243c(C1903s0.a(r32, r32.f16648h, r18, r32.g)).f12873a;
    L6:
        boolean r42 = this.f16043e;
        boolean r52 = true;
        H r8 = this.f16040b;
        if (r42 == true) goto L22;
        if (H.g(r8.f15921f) == false) goto L12;
        i(0);
    L12:
        if (H.g(r8.g) == false) goto L15;
        j(0);
    L15:
        if (H.g(r8.f15919d) == false) goto L18;
        k(0);
    L18:
        if (H.g(r8.f15920e) == false) goto L20;
        h(0);
    L20:
        this.f16043e = true;
    L22:
        if (C1243c.e(r18) != 0.0f) goto L25;
    L23:
        float r43 = 0.0f;
    L35:
        if (C1243c.d(r18) != 0.0f) goto L38;
    L36:
        float r10 = 0.0f;
    L47:
        long r102 = I2.b.j(r10, r43);
        if (C1243c.b(r102, 0) == true) goto L50;
        g();
    L50:
        long r6 = C1243c.h(r18, r102);
        r21.getClass();
        C1903s0 r33 = (C1903s0) r21.f12478b;
        long r34 = new C1243c(C1903s0.a(r33, r33.f16648h, r6, r33.g)).f12873a;
        long r62 = C1243c.h(r6, r34);
        if (r20 != 1) goto L53;
        boolean r13 = true;
    L54:
        if (r13 == true) goto L56;
    L74:
        boolean r63 = false;
    L76:
        if (H.f(r8.f15921f) == true) goto L78;
    L86:
        boolean r7 = false;
    L88:
        if (H.f(r8.g) == false) goto L104;
        if (C1243c.d(r18) <= 0.0f) goto L104;
        EdgeEffect r132 = r8.d();
        float r14 = C1243c.d(r18);
        if ((r132 instanceof Q) == false) goto L96;
        Q r133 = (Q) r132;
        float r15 = r133.f15945b + r14;
        r133.f15945b = r15;
        if (Math.abs(r15) <= r133.f15944a) goto L97;
        r133.onRelease();
    L97:
        if (r7 == false) goto L99;
    L102:
        r7 = true;
        goto L104
    L99:
        if (H.f(r8.g) == false) goto L102;
        r7 = false;
        goto L104
    L96:
        r132.onRelease();
    L104:
        if (H.f(r8.f15919d) == false) goto L120;
        if (C1243c.e(r18) >= 0.0f) goto L120;
        EdgeEffect r134 = r8.e();
        float r142 = C1243c.e(r18);
        if ((r134 instanceof Q) == false) goto L112;
        Q r135 = (Q) r134;
        float r152 = r135.f15945b + r142;
        r135.f15945b = r152;
        if (Math.abs(r152) <= r135.f15944a) goto L113;
        r135.onRelease();
    L113:
        if (r7 == false) goto L115;
    L118:
        r7 = true;
        goto L120
    L115:
        if (H.f(r8.f15919d) == false) goto L118;
        r7 = false;
        goto L120
    L112:
        r134.onRelease();
    L120:
        if (H.f(r8.f15920e) == true) goto L122;
    L135:
        if (r7 == true) goto L139;
        if (r63 == true) goto L139;
        r52 = false;
    L139:
        if (r52 == false) goto L142;
        g();
    L142:
        return C1243c.i(r102, r34);
    L122:
        if (C1243c.e(r18) <= 0.0f) goto L135;
        EdgeEffect r9 = r8.b();
        float r12 = C1243c.e(r18);
        if ((r9 instanceof Q) == false) goto L128;
        Q r92 = (Q) r9;
        float r22 = r92.f15945b + r12;
        r92.f15945b = r22;
        if (Math.abs(r22) <= r92.f15944a) goto L129;
        r92.onRelease();
    L129:
        if (r7 == false) goto L131;
    L134:
        r7 = true;
        goto L135
    L131:
        if (H.f(r8.f15920e) == false) goto L134;
        r7 = false;
        goto L135
    L128:
        r9.onRelease();
        goto L129
    L78:
        if (C1243c.d(r18) >= 0.0f) goto L86;
        EdgeEffect r72 = r8.c();
        float r136 = C1243c.d(r18);
        if ((r72 instanceof Q) == false) goto L84;
        Q r73 = (Q) r72;
        float r143 = r73.f15945b + r136;
        r73.f15945b = r143;
        if (Math.abs(r143) <= r73.f15944a) goto L85;
        r73.onRelease();
    L85:
        r7 = !H.f(r8.f15921f);
        goto L88
    L84:
        r72.onRelease();
        goto L85
    L56:
        if (C1243c.d(r62) <= 0.5f) goto L60;
        i(r62);
    L58:
        boolean r137 = true;
    L64:
        if (C1243c.e(r62) <= 0.5f) goto L68;
        k(r62);
    L66:
        boolean r64 = true;
    L71:
        if (r137 == true) goto L73;
        if (r64 == false) goto L74;
    L73:
        r63 = true;
        goto L76
    L68:
        if (C1243c.e(r62) >= (-0.5f)) goto L70;
        h(r62);
        goto L66
    L70:
        r64 = false;
        goto L71
    L60:
        if (C1243c.d(r62) >= (-0.5f)) goto L62;
        j(r62);
        goto L58
    L62:
        r137 = false;
        goto L64
    L53:
        r13 = false;
        goto L54
    L38:
        if (H.g(r8.f15921f) == false) goto L43;
        r10 = i(r18);
        if (H.g(r8.f15921f) == true) goto L47;
        r8.c().onRelease();
        goto L47
    L43:
        if (H.g(r8.g) == false) goto L36;
        r10 = j(r18);
        if (H.g(r8.g) == true) goto L47;
        r8.d().onRelease();
        goto L47
    L25:
        if (H.g(r8.f15919d) == false) goto L30;
        r43 = k(r18);
        if (H.g(r8.f15919d) == true) goto L35;
        r8.e().onRelease();
        goto L35
    L30:
        if (H.g(r8.f15920e) == false) goto L23;
        r43 = h(r18);
        if (H.g(r8.f15920e) == true) goto L35;
        r8.b().onRelease();
        goto L35
    }

    @Override // v.m0
    public final boolean b() {
        H r02 = this.f16040b;
        EdgeEffect r12 = r02.f15919d;
        C1808n r32 = C1808n.f16047a;
        if (r12 != null) goto L5;
    L12:
        EdgeEffect r13 = r02.f15920e;
        if (r13 != null) goto L15;
    L22:
        EdgeEffect r14 = r02.f15921f;
        if (r14 != null) goto L25;
    L32:
        EdgeEffect r03 = r02.g;
        if (r03 != null) goto L35;
        return false;
    L35:
        if (Build.VERSION.SDK_INT < 31) goto L37;
        float r04 = r32.b(r03);
    L39:
        if (r04 == 0.0f) goto L44;
        return true;
    L44:
        return false;
    L37:
        r04 = 0.0f;
        goto L39
    L25:
        if (Build.VERSION.SDK_INT < 31) goto L27;
        float r15 = r32.b(r14);
    L29:
        if (r15 == 0.0f) goto L32;
        return true;
    L27:
        r15 = 0.0f;
        goto L29
    L15:
        if (Build.VERSION.SDK_INT < 31) goto L17;
        float r16 = r32.b(r13);
    L19:
        if (r16 == 0.0f) goto L22;
        return true;
    L17:
        r16 = 0.0f;
        goto L19
    L5:
        if (Build.VERSION.SDK_INT < 31) goto L7;
        float r17 = r32.b(r12);
    L9:
        if (r17 == 0.0f) goto L12;
        return true;
    L7:
        r17 = 0.0f;
        goto L9
    }

    @Override // v.m0
    public final Object c(long r18, C1900q0 r20, InterfaceC1690d r21) {
        if ((r21 instanceof C1804j) == false) goto L7;
        C1804j r52 = (C1804j) r21;
        int r6 = r52.f16026e;
        if ((r6 & Integer.MIN_VALUE) == 0) goto L7;
        r52.f16026e = r6 - Integer.MIN_VALUE;
    L8:
        Object r42 = r52.f16024c;
        EnumC1740a r62 = EnumC1740a.f15587a;
        int r7 = r52.f16026e;
        C1514n r8 = C1514n.f14137a;
        if (r7 == 0) goto L16;
        if (r7 == 1) goto L15;
        if (r7 != 2) goto L14;
        long r12 = r52.f16023b;
        C1807m r32 = r52.f16022a;
        K2.h.R(r42);
    L76:
        long r13 = Y0.o.d(r12, ((Y0.o) r42).f7368a);
        r32.f16043e = false;
        float r43 = Y0.o.b(r13);
        H r53 = r32.f16040b;
        if (r43 <= 0.0f) goto L85;
        EdgeEffect r44 = r53.c();
        int r63 = D5.b.M(Y0.o.b(r13));
        if (Build.VERSION.SDK_INT < 31) goto L82;
        r44.onAbsorb(r63);
    L93:
        if (Y0.o.c(r13) <= 0.0f) goto L102;
        EdgeEffect r45 = r53.e();
        int r54 = D5.b.M(Y0.o.c(r13));
        if (Build.VERSION.SDK_INT < 31) goto L98;
        r45.onAbsorb(r54);
    L110:
        if (r13 == 0) goto L113;
        r32.g();
    L113:
        r32.d();
        return r8;
    L98:
        if (r45.isFinished() == false) goto L110;
        r45.onAbsorb(r54);
        goto L110
    L102:
        if (Y0.o.c(r13) >= 0.0f) goto L110;
        EdgeEffect r46 = r53.b();
        int r55 = -D5.b.M(Y0.o.c(r13));
        if (Build.VERSION.SDK_INT < 31) goto L107;
        r46.onAbsorb(r55);
        goto L110
    L107:
        if (r46.isFinished() == false) goto L110;
        r46.onAbsorb(r55);
        goto L110
    L82:
        if (r44.isFinished() == false) goto L93;
        r44.onAbsorb(r63);
        goto L93
    L85:
        if (Y0.o.b(r13) >= 0.0f) goto L93;
        EdgeEffect r47 = r53.d();
        int r64 = -D5.b.M(Y0.o.b(r13));
        if (Build.VERSION.SDK_INT < 31) goto L90;
        r47.onAbsorb(r64);
        goto L93
    L90:
        if (r47.isFinished() == false) goto L93;
        r47.onAbsorb(r64);
        goto L93
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        K2.h.R(r42);
    L21:
        return r8;
    L16:
        K2.h.R(r42);
        if (C1246f.e(this.f16044f) == false) goto L22;
        r52.f16026e = 1;
        r20.getClass();
        C1900q0 r48 = new C1900q0(r20.f16635d, r52);
        r48.f16634c = r18;
        if (r48.invokeSuspend(r8) != r62) goto L21;
        return r62;
    L22:
        float r49 = Y0.o.b(r18);
        H r72 = this.f16040b;
        if (r49 <= 0.0f) goto L34;
        if (H.g(r72.f15921f) == false) goto L34;
        EdgeEffect r410 = r72.c();
        int r9 = D5.b.M(Y0.o.b(r18));
        if (Build.VERSION.SDK_INT < 31) goto L30;
        r410.onAbsorb(r9);
    L32:
        float r411 = Y0.o.b(r18);
    L46:
        if (Y0.o.c(r18) <= 0.0f) goto L57;
        if (H.g(r72.f15919d) == false) goto L57;
        EdgeEffect r73 = r72.e();
        int r92 = D5.b.M(Y0.o.c(r18));
        if (Build.VERSION.SDK_INT < 31) goto L53;
        r73.onAbsorb(r92);
    L55:
        float r74 = Y0.o.c(r18);
    L68:
        long r93 = T3.A.k(r411, r74);
        if (r93 == 0) goto L72;
        g();
    L72:
        r12 = Y0.o.d(r18, r93);
        r52.f16022a = this;
        r52.f16023b = r12;
        r52.f16026e = 2;
        r20.getClass();
        C1900q0 r412 = new C1900q0(r20.f16635d, r52);
        r412.f16634c = r12;
        r42 = r412.invokeSuspend(r8);
        if (r42 != r62) goto L75;
        return r62;
    L75:
        r32 = this;
        goto L76
    L53:
        if (r73.isFinished() == false) goto L55;
        r73.onAbsorb(r92);
    L57:
        if (Y0.o.c(r18) < 0.0f) goto L59;
    L67:
        r74 = 0.0f;
        goto L68
    L59:
        if (H.g(r72.f15920e) == false) goto L67;
        EdgeEffect r75 = r72.b();
        int r94 = -D5.b.M(Y0.o.c(r18));
        if (Build.VERSION.SDK_INT < 31) goto L64;
        r75.onAbsorb(r94);
    L66:
        r74 = Y0.o.c(r18);
        goto L68
    L64:
        if (r75.isFinished() == false) goto L66;
        r75.onAbsorb(r94);
        goto L66
    L30:
        if (r410.isFinished() == false) goto L32;
        r410.onAbsorb(r9);
    L34:
        if (Y0.o.b(r18) < 0.0f) goto L36;
    L44:
        r411 = 0.0f;
        goto L46
    L36:
        if (H.g(r72.g) == false) goto L44;
        EdgeEffect r413 = r72.d();
        int r95 = -D5.b.M(Y0.o.b(r18));
        if (Build.VERSION.SDK_INT < 31) goto L41;
        r413.onAbsorb(r95);
    L43:
        r411 = Y0.o.b(r18);
        goto L46
    L41:
        if (r413.isFinished() == false) goto L43;
        r413.onAbsorb(r95);
    L7:
        r52 = new C1804j(this, (AbstractC1783c) r21);
        goto L8
    }

    public final void d() {
        H r02 = this.f16040b;
        EdgeEffect r12 = r02.f15919d;
        boolean r22 = false;
        if (r12 == null) goto L5;
        r12.onRelease();
        boolean r13 = r12.isFinished();
    L6:
        EdgeEffect r32 = r02.f15920e;
        if (r32 == null) goto L14;
        r32.onRelease();
        if (r32.isFinished() == true) goto L13;
        if (r13 == true) goto L13;
        r13 = false;
    L13:
        r13 = true;
    L14:
        EdgeEffect r33 = r02.f15921f;
        if (r33 == null) goto L22;
        r33.onRelease();
        if (r33.isFinished() == true) goto L21;
        if (r13 == true) goto L21;
        r13 = false;
    L21:
        r13 = true;
    L22:
        EdgeEffect r03 = r02.g;
        if (r03 == null) goto L29;
        r03.onRelease();
        if (r03.isFinished() == true) goto L27;
        if (r13 == true) goto L27;
    L28:
        r13 = r22;
    L27:
        r22 = true;
    L29:
        if (r13 == false) goto L32;
        g();
        return;
    L32:
        return;
    L5:
        r13 = false;
        goto L6
    }

    public final long e() {
        C1243c r02 = this.f16039a;
        if (r02 == null) goto L5;
        long r03 = r02.f12873a;
    L7:
        return I2.b.j(C1243c.d(r03) / C1246f.d(this.f16044f), C1243c.e(r03) / C1246f.b(this.f16044f));
    L5:
        r03 = AbstractC0552a.H(this.f16044f);
        goto L7
    }

    @Override // v.m0
    public final InterfaceC1006q f() {
        return this.f16046m;
    }

    public final void g() {
        if (this.f16042d == false) goto L6;
        C1514n r02 = C1514n.f14137a;
        this.f16041c.setValue(r02);
        return;
    }

    public final float h(long r9) {
        float r02 = C1243c.d(e());
        float r12 = C1243c.e(r9) / C1246f.b(this.f16044f);
        EdgeEffect r22 = this.f16040b.b();
        float r13 = -r12;
        float r32 = 1 - r02;
        int r03 = Build.VERSION.SDK_INT;
        C1808n r42 = C1808n.f16047a;
        if (r03 < 31) goto L5;
        r13 = r42.c(r22, r13, r32);
    L6:
        float r33 = C1246f.b(this.f16044f) * (-r13);
        if (r03 < 31) goto L9;
        float r04 = r42.b(r22);
    L11:
        if (r04 != 0.0f) goto L14;
        return r33;
    L14:
        return C1243c.e(r9);
    L9:
        r04 = 0.0f;
        goto L11
    L5:
        r22.onPull(r13, r32);
        goto L6
    }

    public final float i(long r9) {
        float r02 = C1243c.e(e());
        float r12 = C1243c.d(r9) / C1246f.d(this.f16044f);
        EdgeEffect r22 = this.f16040b.c();
        float r32 = 1 - r02;
        int r03 = Build.VERSION.SDK_INT;
        C1808n r42 = C1808n.f16047a;
        if (r03 < 31) goto L5;
        r12 = r42.c(r22, r12, r32);
    L6:
        float r33 = C1246f.d(this.f16044f) * r12;
        if (r03 < 31) goto L9;
        float r04 = r42.b(r22);
    L11:
        if (r04 != 0.0f) goto L14;
        return r33;
    L14:
        return C1243c.d(r9);
    L9:
        r04 = 0.0f;
        goto L11
    L5:
        r22.onPull(r12, r32);
        goto L6
    }

    public final float j(long r9) {
        float r02 = C1243c.e(e());
        float r12 = C1243c.d(r9) / C1246f.d(this.f16044f);
        EdgeEffect r22 = this.f16040b.d();
        float r13 = -r12;
        int r32 = Build.VERSION.SDK_INT;
        C1808n r42 = C1808n.f16047a;
        if (r32 < 31) goto L5;
        r13 = r42.c(r22, r13, r02);
    L6:
        float r14 = C1246f.d(this.f16044f) * (-r13);
        if (r32 < 31) goto L9;
        float r23 = r42.b(r22);
    L11:
        if (r23 != 0.0f) goto L14;
        return r14;
    L14:
        return C1243c.d(r9);
    L9:
        r23 = 0.0f;
        goto L11
    L5:
        r22.onPull(r13, r02);
        goto L6
    }

    public final float k(long r9) {
        float r02 = C1243c.d(e());
        float r12 = C1243c.e(r9) / C1246f.b(this.f16044f);
        EdgeEffect r22 = this.f16040b.e();
        int r32 = Build.VERSION.SDK_INT;
        C1808n r42 = C1808n.f16047a;
        if (r32 < 31) goto L5;
        r12 = r42.c(r22, r12, r02);
    L6:
        float r03 = C1246f.b(this.f16044f) * r12;
        if (r32 < 31) goto L9;
        float r23 = r42.b(r22);
    L11:
        if (r23 != 0.0f) goto L14;
        return r03;
    L14:
        return C1243c.e(r9);
    L9:
        r23 = 0.0f;
        goto L11
    L5:
        r22.onPull(r12, r02);
        goto L6
    }

    public final void l(long r11) {
        boolean r02 = C1246f.a(this.f16044f, 0);
        boolean r12 = C1246f.a(r11, this.f16044f);
        this.f16044f = r11;
        if (r12 == true) goto L28;
        long r112 = I2.b.g(D5.b.M(C1246f.d(r11)), D5.b.M(C1246f.b(r11)));
        H r22 = this.f16040b;
        r22.f15918c = r112;
        EdgeEffect r32 = r22.f15919d;
        if (r32 == null) goto L7;
        r32.setSize((int) (r112 >> 32), (int) (r112 & 4294967295L));
    L7:
        EdgeEffect r33 = r22.f15920e;
        if (r33 == null) goto L10;
        r33.setSize((int) (r112 >> 32), (int) (r112 & 4294967295L));
    L10:
        EdgeEffect r34 = r22.f15921f;
        if (r34 == null) goto L13;
        r34.setSize((int) (r112 & 4294967295L), (int) (r112 >> 32));
    L13:
        EdgeEffect r35 = r22.g;
        if (r35 == null) goto L16;
        r35.setSize((int) (r112 & 4294967295L), (int) (r112 >> 32));
    L16:
        EdgeEffect r36 = r22.f15922h;
        if (r36 == null) goto L19;
        r36.setSize((int) (r112 >> 32), (int) (r112 & 4294967295L));
    L19:
        EdgeEffect r37 = r22.f15923i;
        if (r37 == null) goto L22;
        r37.setSize((int) (r112 >> 32), (int) (r112 & 4294967295L));
    L22:
        EdgeEffect r38 = r22.j;
        if (r38 == null) goto L25;
        r38.setSize((int) (r112 & 4294967295L), (int) (r112 >> 32));
    L25:
        EdgeEffect r23 = r22.f15924k;
        if (r23 == null) goto L28;
        r23.setSize((int) (r112 & 4294967295L), (int) (r112 >> 32));
    L28:
        if (r02 == true) goto L32;
        if (r12 == true) goto L33;
        g();
        d();
        return;
    L33:
        return;
    }
}
