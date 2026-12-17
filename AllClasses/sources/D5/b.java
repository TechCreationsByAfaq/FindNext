package D5;

import B.C0045n;
import B.w;
import B.x;
import B0.InterfaceC0066p;
import B0.M;
import B0.W;
import B5.c;
import C4.g;
import C4.s;
import D0.AbstractC0124f;
import D0.C0138u;
import M0.C0322a;
import M0.I;
import M0.J;
import S.AbstractC0477j0;
import S.C0461b0;
import S.C0464d;
import S.C0467e0;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.P0;
import S0.B;
import S0.r;
import X2.d;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.location.Location;
import android.view.MotionEvent;
import android.view.inputmethod.ExtractedText;
import androidx.datastore.preferences.protobuf.C0666g;
import c0.AbstractC0782g;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MercatorCoordinate;
import com.mapbox.maps.ScreenCoordinate;
import f5.f;
import h0.C1138e;
import i1.C1189f;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import k0.C1243c;
import k0.C1244d;
import kotlin.jvm.internal.l;
import l0.C1292u;
import l0.U;
import o1.C1494f;
import p5.AbstractC1546l;
import p5.C1553s;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;
import w5.AbstractC1849a;
import x5.AbstractC1950a;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static C1628f f1689a;

    /* renamed from: b, reason: collision with root package name */
    public static C1628f f1690b;

    /* renamed from: c, reason: collision with root package name */
    public static C1628f f1691c;

    /* renamed from: d, reason: collision with root package name */
    public static C1628f f1692d;

    /* renamed from: e, reason: collision with root package name */
    public static Field f1693e;

    /* renamed from: f, reason: collision with root package name */
    public static Integer f1694f;
    public static Integer g;

    /* renamed from: h, reason: collision with root package name */
    public static Integer f1695h;

    public b() {
        new ConcurrentHashMap();
    }

    public static final C1628f A() {
        C1628f r02 = f1691c;
        if (r02 == null) goto L5;
        return r02;
    L5:
        C1627e r03 = new C1627e("Outlined.PersonAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r12 = AbstractC1619G.f15121a;
        U r13 = new U(C1292u.f13066b);
        P0 r22 = new P0(4);
        r22.j(15.0f, 12.0f);
        r22.e(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        r22.l(-1.79f, -4.0f, -4.0f, -4.0f);
        r22.l(-4.0f, 1.79f, -4.0f, 4.0f);
        r22.l(1.79f, 4.0f, 4.0f, 4.0f);
        r22.c();
        r22.j(15.0f, 6.0f);
        r22.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r22.l(-0.9f, 2.0f, -2.0f, 2.0f);
        r22.l(-2.0f, -0.9f, -2.0f, -2.0f);
        r22.l(0.9f, -2.0f, 2.0f, -2.0f);
        r22.c();
        r22.j(15.0f, 14.0f);
        r22.e(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        r22.n(2.0f);
        r22.g(16.0f);
        r22.n(-2.0f);
        r22.e(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        r22.c();
        r22.j(9.0f, 18.0f);
        r22.e(0.22f, -0.72f, 3.31f, -2.0f, 6.0f, -2.0f);
        r22.e(2.7f, 0.0f, 5.8f, 1.29f, 6.0f, 2.0f);
        r22.h(9.0f, 18.0f);
        r22.c();
        r22.j(6.0f, 15.0f);
        r22.n(-3.0f);
        r22.g(3.0f);
        r22.n(-2.0f);
        r22.h(6.0f, 10.0f);
        r22.h(6.0f, 7.0f);
        r22.h(4.0f, 7.0f);
        r22.n(3.0f);
        r22.h(1.0f, 10.0f);
        r22.n(2.0f);
        r22.g(3.0f);
        r22.n(3.0f);
        r22.c();
        C1627e.a(r03, r22.f6391b, r13);
        C1628f r04 = r03.b();
        f1691c = r04;
        return r04;
    }

    public static void B(boolean r02, String r12, Object... r22) {
        if (r02 == false) goto L4;
        return;
    L4:
        r(r12, r22);
        throw null;
    }

    public static void C(Object r02, String r12, Object... r22) {
        if (r02 == null) goto L4;
        return;
    L4:
        r(r12, r22);
        throw null;
    }

    public static int D(int r32) {
        if (r32 != 1) goto L5;
        return 0;
    L5:
        if (r32 != 2) goto L7;
        return 1;
    L7:
        if (r32 != 4) goto L9;
        return 2;
    L9:
        if (r32 != 8) goto L11;
        return 3;
    L11:
        if (r32 != 16) goto L13;
        return 4;
    L13:
        if (r32 != 32) goto L15;
        return 5;
    L15:
        if (r32 != 64) goto L17;
        return 6;
    L17:
        if (r32 != 128) goto L19;
        return 7;
    L19:
        if (r32 != 256) goto L22;
        return 8;
    L22:
        throw new IllegalArgumentException(f.q(r32, "type needs to be >= FIRST and <= LAST, type="));
    }

    public static boolean E(String r12) {
        int r02 = d.f7294a;
        if (r12 != null) goto L5;
    L8:
        return true;
    L5:
        if (r12.isEmpty() == true) goto L8;
        return false;
    }

    public static String F(String r9, Object... r10) {
        String r92 = String.valueOf(r9);
        int r02 = 0;
        int r12 = 0;
    L4:
        if (r12 >= r10.length) goto L13;
        Object r22 = r10[r12];
        if (r22 != null) goto L29;
        String r23 = "null";
    L12:
        r10[r12] = r23;
        r12 = r12 + 1;
        goto L4
    L29:
        r23 = r22.toString();     // Catch: Exception -> L10
    L10:
        e = move-exception;
        String r24 = r22.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(r22));
        Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + r24, e);
        StringBuilder r25 = r.v("<", r24, " threw ");
        r25.append(e.getClass().getName());
        r25.append(">");
        r23 = r25.toString();
        goto L12
    L13:
        StringBuilder r13 = new StringBuilder((r10.length * 16) + r92.length());
        int r26 = 0;
    L15:
        if (r02 >= r10.length) goto L20;
        int r32 = r92.indexOf("%s", r26);
        if (r32 == (-1)) goto L20;
        r13.append(r92, r26, r32);
        r13.append(r10[r02]);
        r26 = r32 + 2;
        r02 = r02 + 1;
    L20:
        r13.append(r92, r26, r92.length());
        if (r02 >= r10.length) goto L28;
        r13.append(" [");
        int r93 = r02 + 1;
        r13.append(r10[r02]);
    L24:
        if (r93 >= r10.length) goto L26;
        r13.append(", ");
        r13.append(r10[r93]);
        r93 = r93 + 1;
        goto L24
    L26:
        r13.append(']');
    L28:
        return r13.toString();
    }

    public static final float G(float r12, float r22, float r32) {
        return (r32 * r22) + ((1 - r32) * r12);
    }

    public static final int H(float r42, int r52, int r6) {
        return r52 + ((int) Math.round((r6 - r52) * r42));
    }

    public static String I(String r32, String r42) {
        int r02 = r32.length() - r42.length();
        if (r02 < 0) goto L16;
        if (r02 > 1) goto L16;
        int r12 = r32.length();
        StringBuilder r03 = new StringBuilder(r42.length() + r12);
        int r13 = 0;
    L8:
        if (r13 >= r32.length()) goto L14;
        r03.append(r32.charAt(r13));
        if (r42.length() <= r13) goto L12;
        r03.append(r42.charAt(r13));
    L12:
        r13 = r13 + 1;
        goto L8
    L14:
        return r03.toString();
    L16:
        throw new IllegalArgumentException("Invalid input received");
    }

    public static ScreenCoordinate J(MercatorCoordinate r52, MercatorCoordinate r6) {
        l.g(r52, "<this>");
        l.g(r6, "arg");
        return new ScreenCoordinate(r52.getX() - r6.getX(), r52.getY() - r6.getY());
    }

    public static final long K(long r42) {
        int r02 = Math.round(C1243c.d(r42));
        return (Math.round(C1243c.e(r42)) & 4294967295L) | (r02 << 32);
    }

    public static int L(double r22) {
        if (Double.isNaN(r22) == true) goto L13;
        if (r22 <= 2.147483647E9d) goto L8;
        return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L8:
        if (r22 >= (-2.147483648E9d)) goto L11;
        return Integer.MIN_VALUE;
    L11:
        return (int) Math.round(r22);
    L13:
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    public static int M(float r12) {
        if (Float.isNaN(r12) == true) goto L7;
        return Math.round(r12);
    L7:
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    public static long N(double r12) {
        if (Double.isNaN(r12) == true) goto L7;
        return Math.round(r12);
    L7:
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    public static final void O(String r12) {
        throw new IllegalArgumentException(r12);
    }

    public static final void P(String r12) {
        throw new IllegalStateException(r12);
    }

    public static final void Q(String r12) {
        throw new IllegalStateException(r12);
    }

    public static final String R(float r52) {
        if (Float.isNaN(r52) == false) goto L7;
        return "NaN";
    L7:
        if (Float.isInfinite(r52) == true) goto L9;
        int r02 = Math.max(1, 0);
        float r12 = (float) Math.pow(10.0f, r02);
        float r53 = r52 * r12;
        int r22 = (int) r53;
        if ((r53 - r22) < 0.5f) goto L16;
        r22 = r22 + 1;
    L16:
        float r54 = r22 / r12;
        if (r02 <= 0) goto L20;
        return String.valueOf(r54);
    L20:
        return String.valueOf((int) r54);
    L9:
        if (r52 >= 0.0f) goto L11;
        return "-Infinity";
    L11:
        return "Infinity";
    }

    public static Point S(Point r8, Point r9) {
        l.g(r8, "start");
        l.g(r9, "end");
        double r02 = Math.abs(r9.longitude() - r8.longitude());
        if (r02 > 180.0d) goto L5;
        return r8;
    L5:
        if (r02 >= 360.0d) goto L20;
        double r03 = r8.longitude();
        if (r8.longitude() <= 0.0d) goto L13;
        if (r9.longitude() >= 0.0d) goto L13;
        r03 = r03 - 360;
    L17:
        Point r82 = Point.fromLngLat(r03, r8.latitude());
        l.f(r82, "fromLngLat(lon, start.latitude())");
        return r82;
    L13:
        if (r8.longitude() >= 0.0d) goto L17;
        if (r9.longitude() <= 0.0d) goto L17;
        r03 = r03 + 360;
        goto L17
    L20:
        return r8;
    }

    public static final C1244d T(InterfaceC0066p r52) {
        C1244d r02 = W.e(r52);
        long r12 = r52.f(I2.b.j(r02.f12875a, r02.f12876b));
        long r32 = r52.f(I2.b.j(r02.f12877c, r02.f12878d));
        return new C1244d(C1243c.d(r12), C1243c.e(r12), C1243c.d(r32), C1243c.e(r32));
    }

    public static Point U(Point r12) {
        l.g(r12, "<this>");
        double r02 = r12.longitude();
        double r22 = r02 - 180.0d;
        if (Math.abs(r22) >= 1.0E-6d) goto L5;
        boolean r42 = true;
    L7:
        if (r42 == false) goto L9;
        r02 = -180.0d;
    L21:
        if (Double.isNaN(r02) == false) goto L23;
        Point r122 = Point.fromLngLat(r12.longitude(), r12.latitude());
        l.f(r122, "fromLngLat(this.longitude(), this.latitude())");
        return r122;
    L23:
        Point r123 = Point.fromLngLat(r02, r12.latitude());
        l.f(r123, "fromLngLat(lng, this.latitude())");
        return r123;
    L9:
        double r43 = r02 - (-180.0d);
        if (r43 > 1.0E-6d) goto L14;
        if (Math.abs(r43) < 1.0E-6d) goto L14;
    L16:
        double r44 = (r43 % 360.0d) - 180.0d;
        if (r02 >= (-180.0d)) goto L19;
        r44 = r44 + 360.0d;
    L19:
        r02 = r44;
    L14:
        if (r22 >= (-1.0E-6d)) goto L16;
    L5:
        r42 = false;
        goto L7
    }

    public static final long a(int r42, int r52) {
        return (r52 & 4294967295L) | (r42 << 32);
    }

    public static final void b(Object r17, int r18, x r19, a0.a r20, C0488p r21, int r22) {
        r21.U(-2079116560);
        if ((r22 & 6) == 0) goto L5;
        int r23 = r22;
    L11:
        if ((r22 & 48) != 0) goto L18;
        if (r21.d(r18) == false) goto L15;
        int r7 = 32;
    L16:
        r23 = r23 | r7;
        goto L18
    L15:
        r7 = 16;
    L18:
        if ((r22 & 384) != 0) goto L25;
        if (r21.h(r19) == false) goto L22;
        int r72 = 256;
    L23:
        r23 = r23 | r72;
        goto L25
    L22:
        r72 = 128;
    L25:
        if ((r22 & 3072) != 0) goto L32;
        if (r21.h(r20) == false) goto L29;
        int r73 = 2048;
    L30:
        r23 = r23 | r73;
        goto L32
    L29:
        r73 = 1024;
    L32:
        if ((r23 & 1171) == 1170) goto L34;
    L37:
        boolean r74 = r21.f(r17) | r21.f(r19);
        Object r8 = r21.I();
        Object r9 = C0480l.f6456a;
        if (r74 == true) goto L40;
        if (r8 == r9) goto L40;
    L41:
        w r82 = (w) r8;
        C0461b0 r75 = r82.f387c;
        C0467e0 r10 = r82.f389e;
        C0467e0 r11 = r82.f390f;
        r75.g(r18);
        AbstractC0477j0 r76 = M.f421a;
        w r12 = (w) r21.k(r76);
        AbstractC0782g r13 = c0.r.c();
        if (r13 == null) goto L44;
        c r15 = r13.f();
    L45:
        AbstractC0782g r14 = c0.r.d(r13);
    L53:
        th = move-exception;
        c0.r.g(r13, r14, r15);
        throw th;
    L47:
        if (r12 == ((w) r11.getValue())) goto L59;
        r11.setValue(r12);     // Catch: Throwable -> L53
        if (r82.f388d.f() <= 0) goto L59;
        w r02 = (w) r10.getValue();     // Catch: Throwable -> L53
        if (r02 == null) goto L55;
        r02.b();     // Catch: Throwable -> L53
    L55:
        if (r12 == null) goto L57;
        r12.a();     // Catch: Throwable -> L53
    L58:
        r10.setValue(r12);     // Catch: Throwable -> L53
        goto L59
    L57:
        r12 = null;
    L59:
        c0.r.g(r13, r14, r15);
        boolean r03 = r21.f(r82);
        Object r102 = r21.I();
        if (r03 == true) goto L62;
        if (r102 == r9) goto L62;
    L63:
        C0464d.c(r82, (c) r102, r21);
        C0464d.a(r76.a(r82), r20, r21, ((r23 >> 6) & 112) | 8);
    L64:
        C0481l0 r04 = r21.s();
        if (r04 == null) goto L72;
        r04.f6460d = new A.r(r17, r18, r19, r20, r22);
        return;
    L72:
        return;
    L62:
        r102 = new C0045n(r82, 1);
        r21.c0(r102);
        goto L63
    L44:
        r15 = null;
    L40:
        r8 = new w(r17, r19);
        r21.c0(r8);
        goto L41
    L34:
        if (r21.z() == false) goto L37;
        r21.N();
        goto L64
    L5:
        if (r21.h(r17) == false) goto L7;
        int r24 = 4;
    L8:
        r23 = r24 | r22;
        goto L11
    L7:
        r24 = 2;
        goto L8
    }

    public static final S4.d c(g r16, S4.a r17) {
        S4.b r02 = new S4.b();
        r02.f6744c = Color.parseColor("#4A90E2");
        r02.f6745d = 10.0f;
        r02.f6747f = Color.parseColor("#4d89cff0");
        r02.g = Color.parseColor("#4d89cff0");
        r02.f6750k = s.f1012a;
        r17.invoke(r02);
        return new S4.d(r02.f6742a, r02.f6743b, r02.f6744c, r02.f6745d, r02.f6746e, r02.f6747f, r02.g, r02.f6748h, r02.f6749i, r02.j, r02.f6750k, r02.f6751l, r16);
    }

    public static final U4.b d(c r9) {
        U4.a r02 = new U4.a();
        r02.f7046a = true;
        r02.f7047b = 8388691;
        r02.f7048c = 4.0f;
        r02.f7049d = 4.0f;
        r02.f7050e = 4.0f;
        r02.f7051f = 4.0f;
        r9.invoke(r02);
        return new U4.b(r02.f7046a, r02.f7047b, r02.f7048c, r02.f7049d, r02.f7050e, r02.f7051f);
    }

    public static C0322a e(String r12, J r13, long r14, Y0.b r16, R0.d r17, int r18, int r19) {
        C1553s r42 = C1553s.f14914a;
        return new C0322a(new U0.d(r12, r13, r42, r42, r17, r16), r18, false, r14);
    }

    public static final boolean f(C1138e r6, long r7) {
        if (r6.f11168a.f11180r == false) goto L22;
        C0138u r62 = (C0138u) AbstractC0124f.v(r6).f1052B.f1202c;
        if (r62.f1318O.f11180r == false) goto L23;
        int r02 = (int) (r62.f425c >> 32);
        long r32 = r62.P(0);
        float r63 = C1243c.d(r32);
        float r33 = C1243c.e(r32);
        float r03 = r02 + r63;
        float r22 = ((int) (r2 & 4294967295L)) + r33;
        float r42 = C1243c.d(r7);
        if (r63 <= r42) goto L11;
        return false;
    L11:
        if (r42 > r03) goto L19;
        float r64 = C1243c.e(r7);
        if (r33 <= r64) goto L15;
        return false;
    L15:
        if (r64 > r22) goto L21;
        return true;
    L21:
        return false;
    L19:
        return false;
    L23:
        return false;
    L22:
        return false;
    }

    public static final ExtractedText g(B r42) {
        ExtractedText r02 = new ExtractedText();
        String r12 = r42.f6625a.f3739a;
        r02.text = r12;
        r02.startOffset = 0;
        r02.partialEndOffset = r12.length();
        r02.partialStartOffset = -1;
        long r13 = r42.f6626b;
        r02.selectionStart = I.e(r13);
        r02.selectionEnd = I.d(r13);
        r02.flags = !K5.f.m0(r42.f6625a.f3739a, '\n') ? 1 : 0;
        return r02;
    }

    public static final ScreenCoordinate h(MotionEvent r52) {
        return new ScreenCoordinate(r52.getX(), r52.getY());
    }

    public static void i(Throwable r32, Throwable r42) {
        l.g(r32, "<this>");
        l.g(r42, "exception");
        if (r32 == r42) goto L14;
        Integer r02 = AbstractC1950a.f16990a;
        if (r02 != null) goto L7;
    L12:
        r32.addSuppressed(r42);
        return;
    L7:
        if (r02.intValue() >= 19) goto L12;
        Method r03 = AbstractC1849a.f16370a;
        if (r03 == null) goto L15;
        r03.invoke(r32, new Object[]{r42});
        return;
    L15:
        return;
    }

    public static ArrayList j(float[] r11) {
        return AbstractC1546l.b0(new Value[]{new Value("rgba"), new Value(r11[0]), new Value(r11[1]), new Value(r11[2]), new Value(r11[3])});
    }

    public static float[] k(int r52) {
        return new float[]{(r52 >> 16) & 255, (r52 >> 8) & 255, r52 & 255, ((r52 >> 24) & 255) / 255.0f};
    }

    public static final boolean p(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static String q(C0666g r52) {
        StringBuilder r02 = new StringBuilder(r52.size());
        int r12 = 0;
    L4:
        if (r12 >= r52.size()) goto L30;
        byte r22 = r52.a(r12);
        if (r22 != 34) goto L8;
        r02.append("\\\"");
    L28:
        r12 = r12 + 1;
        goto L4
    L8:
        if (r22 != 39) goto L10;
        r02.append("\\'");
        goto L28
    L10:
        if (r22 == 92) goto L25;
        switch(r22) {
            case 7: goto L24;
            case 8: goto L23;
            case 9: goto L22;
            case 10: goto L21;
            case 11: goto L20;
            case 12: goto L19;
            case 13: goto L18;
            default: goto L13;
        };
    L18:
        r02.append("\\r");
        goto L28
    L19:
        r02.append("\\f");
        goto L28
    L20:
        r02.append("\\v");
        goto L28
    L21:
        r02.append("\\n");
        goto L28
    L22:
        r02.append("\\t");
        goto L28
    L23:
        r02.append("\\b");
        goto L28
    L24:
        r02.append("\\a");
        goto L28
    L13:
        if (r22 >= 32) goto L15;
    L17:
        r02.append('\\');
        r02.append((char) (((r22 >>> 6) & 3) + 48));
        r02.append((char) (((r22 >>> 3) & 7) + 48));
        r02.append((char) ((r22 & 7) + 48));
        goto L28
    L15:
        if (r22 > 126) goto L17;
        r02.append((char) r22);
        goto L28
    L25:
        r02.append("\\\\");
        goto L28
    L30:
        return r02.toString();
    }

    public static void r(String r12, Object... r22) {
        throw new AssertionError("INTERNAL ASSERTION FAILED: ".concat(String.format(r12, r22)));
    }

    public static final float s(float r42) {
        float r02 = Float.intBitsToFloat(((int) ((Float.floatToRawIntBits(r42) & 8589934591L) / 3)) + 709952852);
        float r03 = r02 - ((r02 - (r42 / (r02 * r02))) * 0.33333334f);
        return r03 - ((r03 - (r42 / (r03 * r03))) * 0.33333334f);
    }

    public static final C1628f u() {
        C1628f r02 = f1689a;
        if (r02 == null) goto L5;
        return r02;
    L5:
        C1627e r03 = new C1627e("AutoMirrored.Rounded.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, true, 96);
        int r12 = AbstractC1619G.f15121a;
        U r13 = new U(C1292u.f13066b);
        P0 r22 = new P0(4);
        r22.j(19.0f, 11.0f);
        r22.f(7.83f);
        r22.i(4.88f, -4.88f);
        r22.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        r22.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r22.i(-6.59f, 6.59f);
        r22.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r22.i(6.59f, 6.59f);
        r22.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r22.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r22.h(7.83f, 13.0f);
        r22.f(19.0f);
        r22.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r22.l(-0.45f, -1.0f, -1.0f, -1.0f);
        r22.c();
        C1627e.a(r03, r22.f6391b, r13);
        C1628f r04 = r03.b();
        f1689a = r04;
        return r04;
    }

    public static Field v() {
        if (f1693e != null) goto L6;
        Field r02 = Location.class.getDeclaredField("mFieldsMask");
        f1693e = r02;
        r02.setAccessible(true);
    L6:
        return f1693e;
    }

    public static int w() {
        if (g != null) goto L6;
        Field r02 = Location.class.getDeclaredField("HAS_BEARING_ACCURACY_MASK");
        r02.setAccessible(true);
        g = Integer.valueOf(r02.getInt(null));
    L6:
        return g.intValue();
    }

    public static int x() {
        if (f1694f != null) goto L6;
        Field r02 = Location.class.getDeclaredField("HAS_SPEED_ACCURACY_MASK");
        r02.setAccessible(true);
        f1694f = Integer.valueOf(r02.getInt(null));
    L6:
        return f1694f.intValue();
    }

    public static int y() {
        if (f1695h != null) goto L6;
        Field r02 = Location.class.getDeclaredField("HAS_VERTICAL_ACCURACY_MASK");
        r02.setAccessible(true);
        f1695h = Integer.valueOf(r02.getInt(null));
    L6:
        return f1695h.intValue();
    }

    public static final C1628f z() {
        C1628f r16 = f1692d;
        if (r16 == null) goto L5;
        return r16;
    L5:
        C1627e r12 = new C1627e("Rounded.MyLocation", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r17 = AbstractC1619G.f15121a;
        U r13 = new U(C1292u.f13066b);
        P0 r22 = new P0(4);
        r22.j(12.0f, 8.0f);
        r22.e(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        r22.l(1.79f, 4.0f, 4.0f, 4.0f);
        r22.l(4.0f, -1.79f, 4.0f, -4.0f);
        r22.l(-1.79f, -4.0f, -4.0f, -4.0f);
        r22.c();
        r22.j(20.94f, 11.0f);
        r22.e(-0.46f, -4.17f, -3.77f, -7.48f, -7.94f, -7.94f);
        r22.h(13.0f, 2.0f);
        r22.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r22.l(-1.0f, 0.45f, -1.0f, 1.0f);
        r22.n(1.06f);
        r22.d(6.83f, 3.52f, 3.52f, 6.83f, 3.06f, 11.0f);
        r22.h(2.0f, 11.0f);
        r22.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r22.l(0.45f, 1.0f, 1.0f, 1.0f);
        r22.g(1.06f);
        r22.e(0.46f, 4.17f, 3.77f, 7.48f, 7.94f, 7.94f);
        r22.h(11.0f, 22.0f);
        r22.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r22.l(1.0f, -0.45f, 1.0f, -1.0f);
        r22.n(-1.06f);
        r22.e(4.17f, -0.46f, 7.48f, -3.77f, 7.94f, -7.94f);
        r22.h(22.0f, 13.0f);
        r22.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r22.l(-0.45f, -1.0f, -1.0f, -1.0f);
        r22.g(-1.06f);
        r22.c();
        r22.j(12.0f, 19.0f);
        r22.e(-3.87f, 0.0f, -7.0f, -3.13f, -7.0f, -7.0f);
        r22.l(3.13f, -7.0f, 7.0f, -7.0f);
        r22.l(7.0f, 3.13f, 7.0f, 7.0f);
        r22.l(-3.13f, 7.0f, -7.0f, 7.0f);
        r22.c();
        C1627e.a(r12, r22.f6391b, r13);
        C1628f r02 = r12.b();
        f1692d = r02;
        return r02;
    }

    public abstract Typeface l(Context r12, C1189f r22, Resources r32, int r42);

    public abstract Typeface m(Context r12, C1494f[] r22, int r32);

    public Typeface n(Context r22, InputStream r32) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:361)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:323)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:286)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            java.io.File r2 = I2.b.F(r2)
            r0 = 0
            if (r2 != 0) goto L8
            return r0
        L8:
            boolean r3 = I2.b.u(r2, r3)     // Catch: java.lang.Throwable -> L1e java.lang.RuntimeException -> L23
            if (r3 != 0) goto L12
            r2.delete()
            return r0
        L12:
            java.lang.String r3 = r2.getPath()     // Catch: java.lang.Throwable -> L1e java.lang.RuntimeException -> L23
            android.graphics.Typeface r3 = android.graphics.Typeface.createFromFile(r3)     // Catch: java.lang.Throwable -> L1e java.lang.RuntimeException -> L23
            r2.delete()
            return r3
        L1e:
            r3 = move-exception
            r2.delete()
            throw r3
        L23:
            r2.delete()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: D5.b.n(android.content.Context, java.io.InputStream):android.graphics.Typeface");
    }

    public Typeface o(Context r12, Resources r22, int r32, String r42, int r52) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:361)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:323)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:286)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            java.io.File r1 = I2.b.F(r1)
            r4 = 0
            if (r1 != 0) goto L8
            return r4
        L8:
            boolean r2 = I2.b.t(r1, r2, r3)     // Catch: java.lang.Throwable -> L1e java.lang.RuntimeException -> L23
            if (r2 != 0) goto L12
            r1.delete()
            return r4
        L12:
            java.lang.String r2 = r1.getPath()     // Catch: java.lang.Throwable -> L1e java.lang.RuntimeException -> L23
            android.graphics.Typeface r2 = android.graphics.Typeface.createFromFile(r2)     // Catch: java.lang.Throwable -> L1e java.lang.RuntimeException -> L23
            r1.delete()
            return r2
        L1e:
            r2 = move-exception
            r1.delete()
            throw r2
        L23:
            r1.delete()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: D5.b.o(android.content.Context, android.content.res.Resources, int, java.lang.String, int):android.graphics.Typeface");
    }

    public C1494f t(C1494f[] r11, int r12) {
        new Z3.a(12);
        if ((r12 & 1) != 0) goto L5;
        int r02 = 400;
    L7:
        if ((r12 & 2) == 0) goto L9;
        boolean r122 = true;
    L10:
        int r32 = r11.length;
        C1494f r42 = null;
        int r52 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        int r6 = 0;
    L11:
        if (r6 >= r32) goto L21;
        C1494f r7 = r11[r6];
        int r8 = Math.abs(r7.f14099c - r02) * 2;
        if (r7.f14100d != r122) goto L15;
        int r9 = 0;
    L16:
        int r82 = r8 + r9;
        if (r42 == null) goto L19;
        if (r52 > r82) goto L19;
    L20:
        r6 = r6 + 1;
    L19:
        r42 = r7;
        r52 = r82;
        goto L20
    L15:
        r9 = 1;
        goto L16
    L21:
        return r42;
    L9:
        r122 = false;
        goto L10
    L5:
        r02 = 700;
        goto L7
    }
}
