package l0;

import a.AbstractC0552a;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import java.lang.reflect.Method;
import k0.AbstractC1241a;
import k0.C1244d;
import k0.C1245e;
import m0.AbstractC1335b;
import m0.AbstractC1336c;
import m0.C1337d;
import m0.C1345l;
import m0.C1346m;
import m0.C1350q;
import n0.C1392g;
import n0.InterfaceC1389d;

/* loaded from: classes.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public static final D3.f f12997a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Method f12998b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f12999c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f13000d;

    static {
        f12997a = new D3.f(13);
    }

    public static final Rect A(Y0.i r42) {
        return new Rect(r42.f7355a, r42.f7356b, r42.f7357c, r42.f7358d);
    }

    public static final Rect B(C1244d r42) {
        return new Rect((int) r42.f12875a, (int) r42.f12876b, (int) r42.f12877c, (int) r42.f12878d);
    }

    public static final RectF C(C1244d r42) {
        return new RectF(r42.f12875a, r42.f12876b, r42.f12877c, r42.f12878d);
    }

    public static final int D(long r12) {
        float[] r02 = C1337d.f13330a;
        return (int) (C1292u.a(r12, C1337d.f13332c) >>> 32);
    }

    public static final Bitmap.Config E(int r32) {
        if (E.a(r32, 0) == false) goto L6;
        return Bitmap.Config.ARGB_8888;
    L6:
        if (E.a(r32, 1) == false) goto L9;
        return Bitmap.Config.ALPHA_8;
    L9:
        if (E.a(r32, 2) == true) goto L24;
        int r02 = Build.VERSION.SDK_INT;
        if (r02 >= 26) goto L14;
    L16:
        if (r02 < 26) goto L21;
        if (E.a(r32, 4) == false) goto L21;
        return com.mapbox.common.location.e.u();
    L21:
        return Bitmap.Config.ARGB_8888;
    L14:
        if (E.a(r32, 3) == false) goto L16;
        return com.mapbox.common.location.e.b();
    L24:
        return Bitmap.Config.RGB_565;
    }

    public static final C1244d F(RectF r42) {
        return new C1244d(r42.left, r42.top, r42.right, r42.bottom);
    }

    public static final PorterDuff.Mode G(int r12) {
        if (p(r12, 0) == false) goto L6;
        return PorterDuff.Mode.CLEAR;
    L6:
        if (p(r12, 1) == false) goto L9;
        return PorterDuff.Mode.SRC;
    L9:
        if (p(r12, 2) == false) goto L12;
        return PorterDuff.Mode.DST;
    L12:
        if (p(r12, 3) == false) goto L15;
        return PorterDuff.Mode.SRC_OVER;
    L15:
        if (p(r12, 4) == false) goto L18;
        return PorterDuff.Mode.DST_OVER;
    L18:
        if (p(r12, 5) == false) goto L21;
        return PorterDuff.Mode.SRC_IN;
    L21:
        if (p(r12, 6) == false) goto L24;
        return PorterDuff.Mode.DST_IN;
    L24:
        if (p(r12, 7) == false) goto L27;
        return PorterDuff.Mode.SRC_OUT;
    L27:
        if (p(r12, 8) == false) goto L30;
        return PorterDuff.Mode.DST_OUT;
    L30:
        if (p(r12, 9) == false) goto L33;
        return PorterDuff.Mode.SRC_ATOP;
    L33:
        if (p(r12, 10) == false) goto L36;
        return PorterDuff.Mode.DST_ATOP;
    L36:
        if (p(r12, 11) == false) goto L39;
        return PorterDuff.Mode.XOR;
    L39:
        if (p(r12, 12) == false) goto L42;
        return PorterDuff.Mode.ADD;
    L42:
        if (p(r12, 14) == false) goto L45;
        return PorterDuff.Mode.SCREEN;
    L45:
        if (p(r12, 15) == false) goto L48;
        return PorterDuff.Mode.OVERLAY;
    L48:
        if (p(r12, 16) == false) goto L51;
        return PorterDuff.Mode.DARKEN;
    L51:
        if (p(r12, 17) == false) goto L54;
        return PorterDuff.Mode.LIGHTEN;
    L54:
        if (p(r12, 13) == false) goto L57;
        return PorterDuff.Mode.MULTIPLY;
    L57:
        return PorterDuff.Mode.SRC_OVER;
    }

    public static final int H(float r32, float[] r42, int r52) {
        float r02 = 0.0f;
        if (r32 < 0.0f) goto L5;
        r02 = 1.0f;
        if (r32 > 1.0f) goto L11;
    L13:
        r42[r52] = r32;
        return !Float.isNaN(r32) ? 1 : 0;
    L11:
        if (r32 <= 1.0000008f) goto L6;
    L7:
        r32 = Float.NaN;
    L6:
        r32 = r02;
        goto L13
    L5:
        if (r32 < (-8.34465E-7f)) goto L7;
        goto L6
    }

    public static final C1275c a(C1279g r22) {
        Canvas r02 = AbstractC1276d.f13043a;
        C1275c r03 = new C1275c();
        r03.f13040a = new Canvas(k(r22));
        return r03;
    }

    public static final long b(float r20, float r21, float r22, float r23, AbstractC1336c r24) {
        int r25 = 31;
        float r7 = 1.0f;
        float r8 = 0.0f;
        if (r24.c() == true) goto L5;
        int r32 = AbstractC1335b.f13326e;
        if (((int) (r24.f13328b >> 32)) != 3) goto L143;
        int r9 = r24.f13329c;
        if (r9 == (-1)) goto L141;
        float r10 = r24.b(0);
        float r11 = r24.a(0);
        if (r20 < r10) goto L44;
        r10 = r20;
    L44:
        if (r10 > r11) goto L47;
        r11 = r10;
    L47:
        int r102 = Float.floatToRawIntBits(r11);
        int r112 = r102 >>> 31;
        int r12 = (r102 >>> 23) & 255;
        int r15 = r102 & 8388607;
        if (r12 != 255) goto L53;
        if (r15 == 0) goto L51;
        int r103 = 512;
    L52:
        int r122 = 31;
    L69:
        int r104 = r103 | ((r112 << 15) | (r122 << 10));
    L67:
        short r105 = (short) r104;
        float r113 = r24.b(1);
        float r123 = r24.a(1);
        if (r21 < r113) goto L75;
        r113 = r21;
    L75:
        if (r113 > r123) goto L78;
        r123 = r113;
    L78:
        int r114 = Float.floatToRawIntBits(r123);
        int r124 = r114 >>> 31;
        int r152 = (r114 >>> 23) & 255;
        int r19 = r114 & 8388607;
        if (r152 != 255) goto L84;
        if (r19 == 0) goto L82;
        int r115 = 512;
    L83:
        int r153 = 31;
    L100:
        int r116 = r115 | ((r124 << 15) | (r153 << 10));
    L98:
        short r117 = (short) r116;
        float r154 = r24.b(2);
        float r02 = r24.a(2);
        if (r22 < r154) goto L106;
        r154 = r22;
    L106:
        if (r154 > r02) goto L109;
        r02 = r154;
    L109:
        int r03 = Float.floatToRawIntBits(r02);
        int r125 = r03 >>> 31;
        int r155 = (r03 >>> 23) & 255;
        int r14 = 8388607 & r03;
        if (r155 != 255) goto L113;
        if (r14 == 0) goto L116;
        int r33 = 512;
    L129:
        int r04 = ((r125 << 15) | (r25 << 10)) | r33;
    L127:
        short r05 = (short) r04;
        if (r23 < 0.0f) goto L135;
        r8 = r23;
    L135:
        if (r8 > 1.0f) goto L138;
        r7 = r8;
    L138:
        long r06 = (((((int) ((r7 * 1023.0f) + 0.5f)) & 1023) << 6) | ((((r105 & 65535) << 48) | ((r117 & 65535) << 32)) | ((r05 & 65535) << 16))) | (r9 & 63);
        int r26 = C1292u.f13071h;
        return r06;
    L116:
        r33 = 0;
        goto L129
    L113:
        int r156 = r155 - 112;
        if (r156 < 31) goto L117;
        r25 = 49;
        goto L116
    L117:
        if (r156 > 0) goto L124;
        if (r156 < (-10)) goto L123;
        int r07 = (r14 | 8388608) >> (1 - r156);
        if ((r07 & 4096) == 0) goto L122;
        r07 = r07 + 8192;
    L122:
        r33 = r07 >> 13;
        r25 = 0;
        goto L129
    L123:
        r25 = 0;
        goto L116
    L124:
        r33 = r14 >> 13;
        if ((r03 & 4096) == 0) goto L128;
        r04 = (((r156 << 10) | r33) + 1) | (r125 << 15);
        goto L127
    L128:
        r25 = r156;
        goto L129
    L82:
        r115 = 0;
        goto L83
    L84:
        r153 = r152 - 112;
        if (r153 < 31) goto L87;
        r153 = 49;
        r115 = 0;
        goto L100
    L87:
        if (r153 > 0) goto L95;
        if (r153 < (-10)) goto L94;
        int r118 = (r19 | 8388608) >> (1 - r153);
        if ((r118 & 4096) == 0) goto L92;
        r118 = r118 + 8192;
    L92:
        r115 = r118 >> 13;
    L93:
        r153 = 0;
        goto L100
    L94:
        r115 = 0;
        goto L93
    L95:
        int r192 = r19 >> 13;
        if ((r114 & 4096) == 0) goto L99;
        r116 = (((r153 << 10) | r192) + 1) | (r124 << 15);
        goto L98
    L99:
        r115 = r192;
        goto L100
    L51:
        r103 = 0;
        goto L52
    L53:
        r122 = r12 - 112;
        if (r122 < 31) goto L56;
        r122 = 49;
        r103 = 0;
        goto L69
    L56:
        if (r122 > 0) goto L64;
        if (r122 < (-10)) goto L63;
        int r106 = (r15 | 8388608) >> (1 - r122);
        if ((r106 & 4096) == 0) goto L61;
        r106 = r106 + 8192;
    L61:
        r103 = r106 >> 13;
    L62:
        r122 = 0;
        goto L69
    L63:
        r103 = 0;
        goto L62
    L64:
        int r157 = r15 >> 13;
        if ((r102 & 4096) == 0) goto L68;
        r104 = (((r122 << 10) | r157) + 1) | (r112 << 15);
        goto L67
    L68:
        r103 = r157;
        goto L69
    L141:
        throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
    L143:
        throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
    L5:
        if (r23 >= 0.0f) goto L7;
        float r08 = 0.0f;
    L9:
        if (r08 <= 1.0f) goto L11;
        r08 = 1.0f;
    L11:
        int r09 = ((int) ((r08 * 255.0f) + 0.5f)) << 24;
        if (r20 >= 0.0f) goto L14;
        float r27 = 0.0f;
    L16:
        if (r27 <= 1.0f) goto L18;
        r27 = 1.0f;
    L18:
        int r010 = r09 | (((int) ((r27 * 255.0f) + 0.5f)) << 16);
        if (r21 >= 0.0f) goto L21;
        float r28 = 0.0f;
    L23:
        if (r28 <= 1.0f) goto L25;
        r28 = 1.0f;
    L25:
        int r011 = r010 | (((int) ((r28 * 255.0f) + 0.5f)) << 8);
        if (r22 < 0.0f) goto L30;
        r8 = r22;
    L30:
        if (r8 > 1.0f) goto L33;
        r7 = r8;
    L33:
        long r012 = (r011 | ((int) ((r7 * 255.0f) + 0.5f))) << 32;
        int r29 = C1292u.f13071h;
        return r012;
    L21:
        r28 = r21;
        goto L23
    L14:
        r27 = r20;
        goto L16
    L7:
        r08 = r23;
        goto L9
    }

    public static final long c(int r22) {
        long r02 = r22 << 32;
        int r23 = C1292u.f13071h;
        return r02;
    }

    public static final long d(long r12) {
        long r13 = r12 << 32;
        int r02 = C1292u.f13071h;
        return r13;
    }

    public static long e(int r12, int r22, int r32) {
        return c(((((r12 & 255) << 16) | (-16777216)) | ((r22 & 255) << 8)) | (r32 & 255));
    }

    public static C1279g f(int r52, int r6, int r7) {
        C1350q r02 = C1337d.f13332c;
        Bitmap.Config r12 = E(r7);
        if (Build.VERSION.SDK_INT < 26) goto L5;
        Bitmap r53 = AbstractC1283k.b(r52, r6, r7, true, r02);
    L7:
        return new C1279g(r53);
    L5:
        r53 = Bitmap.createBitmap(null, r52, r6, r12);
        r53.setHasAlpha(true);
        goto L7
    }

    public static final O5.K g() {
        return new O5.K(new Paint(7));
    }

    public static final C1281i h() {
        return new C1281i(new Path());
    }

    public static final long i(float r18, float r19, float r20, float r21, AbstractC1336c r22) {
        int r12 = 31;
        if (r22.c() == false) goto L6;
        long r02 = ((((((int) ((r21 * 255.0f) + 0.5f)) << 24) | (((int) ((r18 * 255.0f) + 0.5f)) << 16)) | (((int) ((r19 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * r20) + 0.5f))) << 32;
        int r23 = C1292u.f13071h;
        return r02;
    L6:
        int r24 = Float.floatToRawIntBits(r18);
        int r6 = r24 >>> 31;
        int r7 = (r24 >>> 23) & 255;
        int r10 = r24 & 8388607;
        int r14 = 512;
        int r15 = 0;
        if (r7 != 255) goto L12;
        if (r10 == 0) goto L10;
        int r25 = 512;
    L11:
        int r72 = 31;
    L27:
        int r26 = r25 | ((r6 << 15) | (r72 << 10));
    L25:
        short r27 = (short) r26;
        int r62 = Float.floatToRawIntBits(r19);
        int r73 = r62 >>> 31;
        int r102 = (r62 >>> 23) & 255;
        int r16 = r62 & 8388607;
        if (r102 != 255) goto L34;
        if (r16 == 0) goto L32;
        int r63 = 512;
    L33:
        int r103 = 31;
    L49:
        int r64 = r63 | ((r73 << 15) | (r103 << 10));
    L47:
        short r65 = (short) r64;
        int r74 = Float.floatToRawIntBits(r20);
        int r104 = r74 >>> 31;
        int r13 = (r74 >>> 23) & 255;
        int r9 = 8388607 & r74;
        if (r13 != 255) goto L56;
        if (r9 != 0) goto L55;
        r14 = 0;
    L55:
        r15 = r14;
    L71:
        int r17 = ((r12 << 10) | (r104 << 15)) | r15;
    L72:
        long r03 = (((((r65 & 65535) << 32) | ((r27 & 65535) << 48)) | ((((short) r17) & 65535) << 16)) | ((((int) ((Math.max(0.0f, Math.min(r21, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6)) | (r22.f13329c & 63);
        int r28 = C1292u.f13071h;
        return r03;
    L56:
        int r132 = r13 - 112;
        if (r132 < 31) goto L59;
        r12 = 49;
        goto L71
    L59:
        if (r132 > 0) goto L66;
        if (r132 < (-10)) goto L65;
        int r110 = (r9 | 8388608) >> (1 - r132);
        if ((r110 & 4096) == 0) goto L64;
        r110 = r110 + 8192;
    L64:
        r15 = r110 >> 13;
        r12 = 0;
        goto L71
    L65:
        r12 = 0;
        goto L71
    L66:
        r15 = r9 >> 13;
        if ((r74 & 4096) == 0) goto L70;
        r17 = (((r132 << 10) | r15) + 1) | (r104 << 15);
        goto L72
    L70:
        r12 = r132;
        goto L71
    L32:
        r63 = 0;
        goto L33
    L34:
        r103 = r102 - 112;
        if (r103 < 31) goto L37;
        r63 = 0;
        r103 = 49;
        goto L49
    L37:
        if (r103 > 0) goto L44;
        if (r103 < (-10)) goto L43;
        int r66 = (r16 | 8388608) >> (1 - r103);
        if ((r66 & 4096) == 0) goto L42;
        r66 = r66 + 8192;
    L42:
        r63 = r66 >> 13;
        r103 = 0;
        goto L49
    L43:
        r63 = 0;
        r103 = 0;
        goto L49
    L44:
        int r162 = r16 >> 13;
        if ((r62 & 4096) == 0) goto L48;
        r64 = (((r103 << 10) | r162) + 1) | (r73 << 15);
        goto L47
    L48:
        r63 = r162;
        goto L49
    L10:
        r25 = 0;
        goto L11
    L12:
        r72 = r7 - 112;
        if (r72 < 31) goto L15;
        r25 = 0;
        r72 = 49;
        goto L27
    L15:
        if (r72 > 0) goto L22;
        if (r72 < (-10)) goto L21;
        int r29 = (r10 | 8388608) >> (1 - r72);
        if ((r29 & 4096) == 0) goto L20;
        r29 = r29 + 8192;
    L20:
        r25 = r29 >> 13;
        r72 = 0;
        goto L27
    L21:
        r25 = 0;
        r72 = 0;
        goto L27
    L22:
        int r105 = r10 >> 13;
        if ((r24 & 4096) == 0) goto L26;
        r26 = (((r72 << 10) | r105) + 1) | (r6 << 15);
        goto L25
    L26:
        r25 = r105;
        goto L27
    }

    public static final float j(float[] r32, int r42, float[] r52, int r6) {
        int r43 = r42 * 4;
        float r12 = r32[r43] * r52[r6];
        float r22 = (r32[r43 + 1] * r52[4 + r6]) + r12;
        float r02 = (r32[r43 + 2] * r52[8 + r6]) + r22;
        return (r32[r43 + 3] * r52[12 + r6]) + r02;
    }

    public static final Bitmap k(C1279g r12) {
        if ((r12 instanceof C1279g) == false) goto L7;
        return r12.f13048a;
    L7:
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final long l(long r9, long r11) {
        long r92 = C1292u.a(r9, C1292u.f(r11));
        float r02 = C1292u.d(r11);
        float r12 = C1292u.d(r92);
        float r22 = 1.0f - r12;
        float r32 = (r02 * r22) + r12;
        float r42 = C1292u.h(r92);
        float r52 = C1292u.h(r11);
        float r6 = 0.0f;
        if (r32 != 0.0f) goto L5;
        float r53 = 0.0f;
    L6:
        float r43 = C1292u.g(r92);
        float r8 = C1292u.g(r11);
        if (r32 != 0.0f) goto L9;
        float r82 = 0.0f;
    L10:
        float r93 = C1292u.e(r92);
        float r10 = C1292u.e(r11);
        if (r32 == 0.0f) goto L15;
        r6 = (((r10 * r02) * r22) + (r93 * r12)) / r32;
    L15:
        return i(r53, r82, r6, r32, C1292u.f(r11));
    L9:
        r82 = (((r8 * r02) * r22) + (r43 * r12)) / r32;
        goto L10
    L5:
        r53 = (((r52 * r02) * r22) + (r42 * r12)) / r32;
        goto L6
    }

    public static void m(InterfaceC1389d r12, K r13, long r14) {
        C1392g r02 = C1392g.f13602a;
        if ((r13 instanceof I) == false) goto L6;
        C1244d r132 = ((I) r13).f12994a;
        float r03 = r132.f12876b;
        r12.B(r14, I2.b.j(r132.f12875a, r03), AbstractC0552a.r(r132.c(), r132.b()), 3);
        return;
    L6:
        if ((r13 instanceof J) == false) goto L12;
        J r133 = (J) r13;
        C1281i r15 = r133.f12996b;
        if (r15 == null) goto L10;
        r12.h0(r15, r14, r02);
        return;
    L10:
        C1245e r134 = r133.f12995a;
        float r04 = AbstractC1241a.b(r134.f12885h);
        float r16 = r134.f12880b;
        r12.r(r14, I2.b.j(r134.f12879a, r16), AbstractC0552a.r(r134.b(), r134.a()), v0.c.a(r04, r04));
        return;
    L12:
        if ((r13 instanceof H) == false) goto L16;
        r12.h0(((H) r13).f12993a, r14, r02);
        return;
    L16:
        throw new I0.f();
    }

    public static void n(Canvas r11, boolean r12) {
        int r32 = Build.VERSION.SDK_INT;
        if (r32 < 29) goto L6;
        C1291t.f13065a.a(r11, r12);
        return;
    L6:
        if (f13000d == false) goto L31;
    L20:
        if (r12 == true) goto L33;
    L24:
        if (r12 == true) goto L36;
        Method r122 = f12999c;     // Catch: Throwable -> L29
        if (r122 == null) goto L37;
        r122.invoke(r11, new Object[0]);     // Catch: Throwable -> L29
        return;
    L38:
        return;
    L37:
        return;
    L36:
        return;
    L33:
        Method r02 = f12998b;     // Catch: Throwable -> L29
        if (r02 == null) goto L24;
        r02.invoke(r11, new Object[0]);     // Catch: Throwable -> L29
        goto L24
    L31:
        if (r32 != 28) goto L10;
        Method r33 = Class.class.getDeclaredMethod("getDeclaredMethod", new Class[]{String.class, new Class[0].getClass()});     // Catch: Throwable -> L30
        f12998b = (Method) r33.invoke(Canvas.class, new Object[]{"insertReorderBarrier", new Class[0]});     // Catch: Throwable -> L30
        f12999c = (Method) r33.invoke(Canvas.class, new Object[]{"insertInorderBarrier", new Class[0]});     // Catch: Throwable -> L30
    L11:
        Method r03 = f12998b;     // Catch: Throwable -> L30
        if (r03 == null) goto L15;
        r03.setAccessible(true);     // Catch: Throwable -> L30
    L15:
        Method r04 = f12999c;     // Catch: Throwable -> L30
        if (r04 == null) goto L19;
        r04.setAccessible(true);     // Catch: Throwable -> L30
        goto L19
    L10:
        f12998b = Canvas.class.getDeclaredMethod("insertReorderBarrier", new Class[0]);     // Catch: Throwable -> L30
        f12999c = Canvas.class.getDeclaredMethod("insertInorderBarrier", new Class[0]);     // Catch: Throwable -> L30
    L19:
        f13000d = true;
        goto L20
    }

    public static final boolean o(int r02) {
        if (r02 != 0) goto L4;
        return true;
    L4:
        return false;
    }

    public static final boolean p(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static final boolean q(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static final boolean r(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static final boolean s(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static final boolean t(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static long u() {
        return C1292u.f13066b;
    }

    public static final long v(long r9, long r11, float r13) {
        C1345l r02 = C1337d.f13347t;
        long r92 = C1292u.a(r9, r02);
        long r12 = C1292u.a(r11, r02);
        float r32 = C1292u.d(r92);
        float r42 = C1292u.h(r92);
        float r52 = C1292u.g(r92);
        float r93 = C1292u.e(r92);
        float r10 = C1292u.d(r12);
        float r6 = C1292u.h(r12);
        float r7 = C1292u.g(r12);
        float r14 = C1292u.e(r12);
        if (r13 >= 0.0f) goto L6;
        r13 = 0.0f;
    L6:
        if (r13 <= 1.0f) goto L9;
        r13 = 1.0f;
    L9:
        return C1292u.a(i(D5.b.G(r42, r6, r13), D5.b.G(r52, r7, r13), D5.b.G(r93, r14, r13), D5.b.G(r32, r10, r13), r02), C1292u.f(r11));
    }

    public static final float w(long r7) {
        AbstractC1336c r02 = C1292u.f(r7);
        if (AbstractC1335b.a(r02.f13328b, AbstractC1335b.f13322a) == false) goto L12;
        double r12 = C1292u.h(r7);
        C1346m r03 = ((C1350q) r02).f13384p;
        double r13 = r03.c(r12);
        double r32 = r03.c(C1292u.g(r7)) * 0.7152d;
        float r72 = (float) ((r03.c(C1292u.e(r7)) * 0.0722d) + (r32 + (r13 * 0.2126d)));
        if (r72 >= 0.0f) goto L8;
        r72 = 0.0f;
    L8:
        if (r72 > 1.0f) goto L10;
        return r72;
    L10:
        return 1.0f;
    L12:
        throw new IllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + AbstractC1335b.b(r02.f13328b));
    }

    public static final void x(Matrix r21, float[] r22) {
        float r12 = r22[0];
        float r32 = r22[1];
        float r52 = r22[2];
        float r7 = r22[3];
        float r9 = r22[4];
        float r11 = r22[5];
        float r13 = r22[6];
        float r15 = r22[7];
        float r17 = r22[8];
        float r18 = r22[12];
        float r19 = r22[13];
        float r20 = r22[15];
        r22[0] = r12;
        r22[1] = r9;
        r22[2] = r18;
        r22[3] = r32;
        r22[4] = r11;
        r22[5] = r19;
        r22[6] = r7;
        r22[7] = r15;
        r22[8] = r20;
        r21.setValues(r22);
        r22[0] = r12;
        r22[1] = r32;
        r22[2] = r52;
        r22[3] = r7;
        r22[4] = r9;
        r22[5] = r11;
        r22[6] = r13;
        r22[7] = r15;
        r22[8] = r17;
    }

    public static final void y(Matrix r18, float[] r19) {
        r18.getValues(r19);
        float r12 = r19[0];
        float r32 = r19[1];
        float r52 = r19[2];
        float r7 = r19[3];
        float r9 = r19[4];
        float r11 = r19[5];
        float r13 = r19[6];
        float r15 = r19[7];
        float r17 = r19[8];
        r19[0] = r12;
        r19[1] = r7;
        r19[2] = 0.0f;
        r19[3] = r13;
        r19[4] = r32;
        r19[5] = r9;
        r19[6] = 0.0f;
        r19[7] = r15;
        r19[8] = 0.0f;
        r19[9] = 0.0f;
        r19[10] = 1.0f;
        r19[11] = 0.0f;
        r19[12] = r52;
        r19[13] = r11;
        r19[14] = 0.0f;
        r19[15] = r17;
    }

    public static final BlendMode z(int r12) {
        if (p(r12, 0) == false) goto L6;
        return X5.a.c();
    L6:
        if (p(r12, 1) == false) goto L9;
        return X5.a.v();
    L9:
        if (p(r12, 2) == false) goto L12;
        return X5.a.q();
    L12:
        if (p(r12, 3) == false) goto L15;
        return X5.a.p();
    L15:
        if (p(r12, 4) == false) goto L18;
        return X5.a.r();
    L18:
        if (p(r12, 5) == false) goto L21;
        return X5.a.s();
    L21:
        if (p(r12, 6) == false) goto L24;
        return X5.a.t();
    L24:
        if (p(r12, 7) == false) goto L27;
        return AbstractC1273a.d();
    L27:
        if (p(r12, 8) == false) goto L30;
        return AbstractC1273a.q();
    L30:
        if (p(r12, 9) == false) goto L33;
        return AbstractC1273a.v();
    L33:
        if (p(r12, 10) == false) goto L36;
        return X5.a.n();
    L36:
        if (p(r12, 11) == false) goto L39;
        return AbstractC1273a.x();
    L39:
        if (p(r12, 12) == false) goto L42;
        return AbstractC1273a.y();
    L42:
        if (p(r12, 13) == false) goto L45;
        return AbstractC1273a.z();
    L45:
        if (p(r12, 14) == false) goto L48;
        return AbstractC1273a.A();
    L48:
        if (p(r12, 15) == false) goto L51;
        return AbstractC1273a.B();
    L51:
        if (p(r12, 16) == false) goto L54;
        return AbstractC1273a.C();
    L54:
        if (p(r12, 17) == false) goto L57;
        return AbstractC1273a.D();
    L57:
        if (p(r12, 18) == false) goto L60;
        return AbstractC1273a.u();
    L60:
        if (p(r12, 19) == false) goto L63;
        return X5.a.l();
    L63:
        if (p(r12, 20) == false) goto L66;
        return X5.a.x();
    L66:
        if (p(r12, 21) == false) goto L69;
        return X5.a.y();
    L69:
        if (p(r12, 22) == false) goto L72;
        return X5.a.z();
    L72:
        if (p(r12, 23) == false) goto L75;
        return X5.a.A();
    L75:
        if (p(r12, 24) == false) goto L78;
        return X5.a.B();
    L78:
        if (p(r12, 25) == false) goto L81;
        return X5.a.C();
    L81:
        if (p(r12, 26) == false) goto L84;
        return X5.a.D();
    L84:
        if (p(r12, 27) == false) goto L87;
        return X5.a.m();
    L87:
        if (p(r12, 28) == false) goto L90;
        return X5.a.o();
    L90:
        return X5.a.p();
    }
}
