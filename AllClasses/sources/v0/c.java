package v0;

import A.AbstractC0028w;
import A.r;
import B.C0050t;
import B0.V;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import E0.A0;
import E4.g;
import E4.j;
import G.C;
import M0.C0327f;
import M0.F;
import M0.G;
import M0.I;
import M0.p;
import N0.x;
import N0.z;
import P.C0415k;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0484n;
import S.C0488p;
import S.InterfaceC0473h0;
import S.P0;
import S0.B;
import T3.A;
import X0.h;
import Y0.k;
import android.app.AppOpsManager;
import android.content.Context;
import android.graphics.Paint;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.text.Layout;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c1.C0783a;
import c1.C0785c;
import c1.o;
import c1.q;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ScreenCoordinate;
import e0.AbstractC0990a;
import e0.InterfaceC1006q;
import j1.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import k0.AbstractC1241a;
import k0.C1244d;
import kotlin.jvm.internal.l;
import l0.C1292u;
import l0.U;
import p5.AbstractC1544j;
import p5.AbstractC1545k;
import p5.AbstractC1546l;
import q5.C1582b;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;
import r1.X;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static C1628f f16123a;

    /* renamed from: b, reason: collision with root package name */
    public static C1628f f16124b;

    /* renamed from: c, reason: collision with root package name */
    public static C1628f f16125c;

    /* renamed from: d, reason: collision with root package name */
    public static C1628f f16126d;

    public static final boolean B(C1244d r22, float r32, float r42) {
        float r02 = r22.f12875a;
        if (r32 <= r22.f12877c) goto L5;
    L11:
        return false;
    L5:
        if (r02 > r32) goto L11;
        if (r42 > r22.f12878d) goto L11;
        if (r22.f12876b > r42) goto L11;
        return true;
    }

    public static float[] C(float[] r22, int r32) {
        if (r32 < 0) goto L10;
        int r02 = r22.length;
        if (r02 < 0) goto L8;
        int r03 = Math.min(r32, r02);
        float[] r33 = new float[r32];
        System.arraycopy(r22, 0, r33, 0, r03);
        return r33;
    L8:
        throw new ArrayIndexOutOfBoundsException();
    L10:
        throw new IllegalArgumentException();
    }

    public static f[] D(String r17) {
        ArrayList r12 = new ArrayList();
        int r22 = 0;
        int r52 = 0;
        int r42 = 1;
    L4:
        if (r42 >= r17.length()) goto L61;
    L6:
        if (r42 >= r17.length()) goto L15;
        char r6 = r17.charAt(r42);
        if (((r6 - 'Z') * (r6 - 'A')) > 0) goto L10;
    L11:
        if (r6 == 'e') goto L14;
        if (r6 != 'E') goto L15;
    L14:
        r42 = r42 + 1;
        goto L6
    L10:
        if (((r6 - 'z') * (r6 - 'a')) > 0) goto L14;
    L15:
        String r53 = r17.substring(r52, r42).trim();
        if (r53.isEmpty() == true) goto L59;
        if (r53.charAt(r22) != 'z') goto L20;
    L57:
        float[] r32 = new float[r22];
    L58:
        r12.add(new f(r53.charAt(r22), r32));
        goto L59
    L20:
        if (r53.charAt(r22) == 'Z') goto L57;
        float[] r62 = new float[r53.length()];     // Catch: NumberFormatException -> L47
        int r9 = r53.length();     // Catch: NumberFormatException -> L47
        int r11 = r22;
        int r10 = 1;
    L23:
        if (r10 >= r9) goto L54;
        int r13 = r22;
        int r14 = r13;
        int r15 = r14;
        int r16 = r15;
        int r122 = r10;
    L26:
        if (r122 >= r53.length()) goto L45;
        char r33 = r53.charAt(r122);     // Catch: NumberFormatException -> L47
        if (r33 == ' ') goto L41;
        if (r33 == 'E') goto L40;
        if (r33 == 'e') goto L40;
        switch(r33) {
            case 44: goto L41;
            case 45: goto L36;
            case 46: goto L33;
            default: goto L39;
        };     // Catch: NumberFormatException -> L47
    L33:
        if (r14 != 0) goto L35;
        r13 = 0;
        r14 = 1;
    L42:
        if (r15 != 0) goto L45;
        r122 = r122 + 1;     // Catch: NumberFormatException -> L47
    L35:
        r13 = 0;
        r15 = 1;
        r16 = 1;
        goto L42
    L36:
        if (r122 == r10) goto L39;
        if (r13 == 0) goto L35;
    L39:
        r13 = 0;
    L40:
        r13 = 1;
    L41:
        r13 = 0;
        r15 = 1;
    L45:
        if (r10 >= r122) goto L49;
        r62[r11] = Float.parseFloat(r53.substring(r10, r122));     // Catch: NumberFormatException -> L47
        r11 = r11 + 1;     // Catch: NumberFormatException -> L47
    L49:
        if (r16 == 0) goto L52;
        r10 = r122;
    L51:
        r22 = 0;
        goto L23
    L52:
        r10 = r122 + 1;     // Catch: NumberFormatException -> L47
        goto L51
    L54:
        r32 = C(r62, r11);     // Catch: NumberFormatException -> L47
        r22 = 0;
    L47:
        e = move-exception;
        throw new RuntimeException(f5.f.s("error in parsing \"", r53, "\""), e);
    L59:
        r52 = r42;
        r42 = r42 + 1;
        r22 = 0;
        goto L4
    L61:
        if ((r42 - r52) == 1) goto L63;
    L65:
        int r23 = 0;
    L67:
        return (f[]) r12.toArray(new f[r23]);
    L63:
        if (r52 >= r17.length()) goto L65;
        r23 = 0;
        r12.add(new f(r17.charAt(r52), new float[0]));
        goto L67
    }

    public static f[] E(f[] r42) {
        f[] r02 = new f[r42.length];
        int r12 = 0;
    L4:
        if (r12 >= r42.length) goto L6;
        r02[r12] = new f(r42[r12]);
        r12 = r12 + 1;
        goto L4
    L6:
        return r02;
    }

    public static final boolean F(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static String G(String r7, List r8) {
        StringBuilder r02 = new StringBuilder();
        r02.append("");
        int r22 = r8.size();
        int r32 = 0;
        int r42 = 0;
    L3:
        if (r32 >= r22) goto L17;
        Object r52 = r8.get(r32);
        boolean r6 = true;
        r42 = r42 + 1;
        if (r42 <= 1) goto L7;
        r02.append(r7);
    L7:
        if (r52 == null) goto L10;
        r6 = r52 instanceof CharSequence;
    L10:
        if (r6 == false) goto L13;
        r02.append((CharSequence) r52);
    L16:
        r32 = r32 + 1;
        goto L3
    L13:
        if ((r52 instanceof Character) == false) goto L15;
        r02.append(((Character) r52).charValue());
        goto L16
    L15:
        r02.append(String.valueOf(r52));
        goto L16
    L17:
        r02.append("");
        return r02.toString();
    }

    public static final int H(int r7, List r8) {
        int r02 = ((p) AbstractC1545k.A0(r8)).f3772c;
        if (r7 > ((p) AbstractC1545k.A0(r8)).f3772c) goto L20;
        int r03 = r8.size() - 1;
        int r32 = 0;
    L5:
        if (r32 > r03) goto L18;
        int r42 = (r32 + r03) >>> 1;
        p r52 = (p) r8.get(r42);
        if (r52.f3771b <= r7) goto L10;
        char r53 = 1;
    L13:
        if (r53 < 0) goto L14;
        if (r53 <= 0) goto L28;
        r03 = r42 - 1;
        goto L5
    L28:
        return r42;
    L14:
        r32 = r42 + 1;
        goto L5
    L10:
        if (r52.f3772c > r7) goto L12;
        r53 = 65535;
        goto L13
    L12:
        r53 = 0;
        goto L13
    L18:
        return -(r32 + 1);
    L20:
        throw new IllegalArgumentException(AbstractC0028w.n("Index ", r7, r02, " should be less or equal than last line's end ").toString());
    }

    public static final int I(int r7, ArrayList r8) {
        int r02 = r8.size() - 1;
        int r32 = 0;
    L3:
        if (r32 > r02) goto L16;
        int r42 = (r32 + r02) >>> 1;
        p r52 = (p) r8.get(r42);
        if (r52.f3773d <= r7) goto L8;
        char r53 = 1;
    L11:
        if (r53 < 0) goto L12;
        if (r53 <= 0) goto L24;
        r02 = r42 - 1;
        goto L3
    L24:
        return r42;
    L12:
        r32 = r42 + 1;
        goto L3
    L8:
        if (r52.f3774e > r7) goto L10;
        r53 = 65535;
        goto L11
    L10:
        r53 = 0;
        goto L11
    L16:
        return -(r32 + 1);
    }

    public static final int J(ArrayList r7, float r8) {
        if (r8 > 0.0f) goto L6;
        return 0;
    L6:
        if (r8 >= ((p) AbstractC1545k.A0(r7)).g) goto L8;
        int r02 = r7.size() - 1;
        int r32 = 0;
    L10:
        if (r32 > r02) goto L23;
        int r42 = (r32 + r02) >>> 1;
        p r52 = (p) r7.get(r42);
        if (r52.f3775f <= r8) goto L15;
        char r53 = 1;
    L18:
        if (r53 < 0) goto L19;
        if (r53 <= 0) goto L31;
        r02 = r42 - 1;
        goto L10
    L31:
        return r42;
    L19:
        r32 = r42 + 1;
        goto L10
    L15:
        if (r52.g > r8) goto L17;
        r53 = 65535;
        goto L18
    L17:
        r53 = 0;
        goto L18
    L23:
        return -(r32 + 1);
    L8:
        return AbstractC1546l.d0(r7);
    }

    public static final void K(ArrayList r52, long r6, B5.c r8) {
        int r02 = H(I.e(r6), r52);
        int r12 = r52.size();
    L3:
        if (r02 >= r12) goto L10;
        p r22 = (p) r52.get(r02);
        if (r22.f3771b >= I.d(r6)) goto L15;
        if (r22.f3771b == r22.f3772c) goto L9;
        r8.invoke(r22);
    L9:
        r02 = r02 + 1;
        goto L3
    L15:
        return;
    }

    public static final float M(Layout r42, int r52, Paint r6) {
        float r02 = r42.getLineLeft(r52);
        x r12 = z.f4121a;
        if (r42.getEllipsisCount(r52) > 0) goto L5;
    L17:
        return 0.0f;
    L5:
        if (r42.getParagraphDirection(r52) != 1) goto L17;
        if (r02 >= 0.0f) goto L17;
        float r62 = r6.measureText("…") + (r42.getPrimaryHorizontal(r42.getEllipsisStart(r52) + r42.getLineStart(r52)) - r02);
        Layout.Alignment r53 = r42.getParagraphAlignment(r52);
        if (r53 != null) goto L11;
        int r54 = -1;
    L12:
        if (r54 != 1) goto L15;
        float r55 = Math.abs(r02);
        float r43 = (r42.getWidth() - r62) / 2.0f;
    L16:
        return r43 + r55;
    L15:
        r55 = Math.abs(r02);
        r43 = r42.getWidth() - r62;
        goto L16
    L11:
        r54 = P0.d.f5543a[r53.ordinal()];
        goto L12
    }

    public static final float N(Layout r32, int r42, Paint r52) {
        x r02 = z.f4121a;
        if (r32.getEllipsisCount(r42) <= 0) goto L18;
        int r12 = -1;
        if (r32.getParagraphDirection(r42) == (-1)) goto L7;
        return 0.0f;
    L7:
        if (r32.getWidth() >= r32.getLineRight(r42)) goto L21;
        float r53 = r52.measureText("…") + (r32.getLineRight(r42) - r32.getPrimaryHorizontal(r32.getEllipsisStart(r42) + r32.getLineStart(r42)));
        Layout.Alignment r03 = r32.getParagraphAlignment(r42);
        if (r03 == null) goto L13;
        r12 = P0.d.f5543a[r03.ordinal()];
    L13:
        if (r12 != 1) goto L16;
        float r04 = r32.getWidth() - r32.getLineRight(r42);
        float r33 = (r32.getWidth() - r53) / 2.0f;
    L17:
        return r04 - r33;
    L16:
        r04 = r32.getWidth() - r32.getLineRight(r42);
        r33 = r32.getWidth() - r53;
        goto L17
    L21:
        return 0.0f;
    L18:
        return 0.0f;
    }

    public static final long O(KeyEvent r22) {
        return AbstractC1812s.a(r22.getKeyCode());
    }

    public static final C1628f P() {
        C1628f r9 = f16124b;
        if (r9 == null) goto L5;
        return r9;
    L5:
        C1627e r92 = new C1627e("Outlined.People", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r10 = AbstractC1619G.f15121a;
        U r102 = new U(C1292u.f13066b);
        P0 r11 = new P0(4);
        r11.j(9.0f, 13.75f);
        r11.e(-2.34f, 0.0f, -7.0f, 1.17f, -7.0f, 3.5f);
        r11.h(2.0f, 19.0f);
        r11.g(14.0f);
        r11.n(-1.75f);
        r11.e(0.0f, -2.33f, -4.66f, -3.5f, -7.0f, -3.5f);
        r11.c();
        r11.j(4.34f, 17.0f);
        r11.e(0.84f, -0.58f, 2.87f, -1.25f, 4.66f, -1.25f);
        r11.l(3.82f, 0.67f, 4.66f, 1.25f);
        r11.h(4.34f, 17.0f);
        r11.c();
        r11.j(9.0f, 12.0f);
        r11.e(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        r11.k(10.93f, 5.0f, 9.0f, 5.0f);
        r11.k(5.5f, 6.57f, 5.5f, 8.5f);
        r11.k(7.07f, 12.0f, 9.0f, 12.0f);
        r11.c();
        r11.j(9.0f, 7.0f);
        r11.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        r11.k(9.83f, 10.0f, 9.0f, 10.0f);
        r11.l(-1.5f, -0.67f, -1.5f, -1.5f);
        r11.k(8.17f, 7.0f, 9.0f, 7.0f);
        r11.c();
        r11.j(16.04f, 13.81f);
        r11.e(1.16f, 0.84f, 1.96f, 1.96f, 1.96f, 3.44f);
        r11.h(18.0f, 19.0f);
        r11.g(4.0f);
        r11.n(-1.75f);
        r11.e(0.0f, -2.02f, -3.5f, -3.17f, -5.96f, -3.44f);
        r11.c();
        r11.j(15.0f, 12.0f);
        r11.e(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        r11.k(16.93f, 5.0f, 15.0f, 5.0f);
        r11.e(-0.54f, 0.0f, -1.04f, 0.13f, -1.5f, 0.35f);
        r11.e(0.63f, 0.89f, 1.0f, 1.98f, 1.0f, 3.15f);
        r11.l(-0.37f, 2.26f, -1.0f, 3.15f);
        r11.e(0.46f, 0.22f, 0.96f, 0.35f, 1.5f, 0.35f);
        r11.c();
        C1627e.a(r92, r11.f6391b, r102);
        C1628f r02 = r92.b();
        f16124b = r02;
        return r02;
    }

    public static final C0327f Q(B r32) {
        C0327f r02 = r32.f6625a;
        r02.getClass();
        long r12 = r32.f6626b;
        return r02.b(I.e(r12), I.d(r12));
    }

    public static final C0327f R(B r42, int r52) {
        C0327f r02 = r42.f6625a;
        long r12 = r42.f6626b;
        return r02.b(I.d(r12), Math.min(I.d(r12) + r52, r42.f6625a.f3739a.length()));
    }

    public static final C0327f S(B r32, int r42) {
        C0327f r02 = r32.f6625a;
        long r12 = r32.f6626b;
        return r02.b(Math.max(0, I.e(r12) - r42), I.e(r12));
    }

    public static final h T(G r32, int r42) {
        F r02 = r32.f3702a;
        if (r02.f3694a.f3739a.length() == 0) goto L16;
        int r12 = r32.e(r42);
        if (r42 == 0) goto L10;
        if (r12 != r32.e(r42 - 1)) goto L10;
    L17:
        return r32.a(r42);
    L10:
        if (r42 == r02.f3694a.f3739a.length()) goto L16;
        if (r12 == r32.e(r42 + 1)) goto L17;
    L16:
        return r32.i(r42);
    }

    public static final int U(KeyEvent r12) {
        int r13 = r12.getAction();
        if (r13 != 0) goto L5;
        return 2;
    L5:
        if (r13 == 1) goto L9;
        return 0;
    L9:
        return 1;
    }

    public static final int V(int r02, int r12) {
        return (r02 >> r12) & 31;
    }

    public static List W(Object r12) {
        List r13 = Collections.singletonList(r12);
        l.f(r13, "singletonList(...)");
        return r13;
    }

    public static void X(Window r22, boolean r32) {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        X.a(r22, r32);
        return;
    L5:
        View r23 = r22.getDecorView();
        int r02 = r23.getSystemUiVisibility();
        if (r32 == false) goto L8;
        int r33 = r02 & (-1793);
    L9:
        r23.setSystemUiVisibility(r33);
        return;
    L8:
        r33 = r02 | 1792;
        goto L9
    }

    public static final void Y(String r12) {
        throw new IllegalArgumentException(r12);
    }

    public static final void Z(E4.d r22, Object r32, CameraOptions.Builder r42) {
        l.g(r22, "cameraAnimator");
        l.g(r42, "cameraOptionsBuilder");
        Double r12 = null;
        Point r13 = null;
        Double r14 = null;
        ScreenCoordinate r15 = null;
        EdgeInsets r16 = null;
        Double r17 = null;
        if ((r22 instanceof E4.f) == false) goto L9;
        if ((r32 instanceof Point) == false) goto L7;
        r13 = (Point) r32;
    L7:
        r42.center(r13);
        return;
    L9:
        if ((r22 instanceof j) == false) goto L15;
        if ((r32 instanceof Double) == false) goto L13;
        r14 = (Double) r32;
    L13:
        r42.zoom(r14);
        return;
    L15:
        if ((r22 instanceof E4.a) == false) goto L21;
        if ((r32 instanceof ScreenCoordinate) == false) goto L19;
        r15 = (ScreenCoordinate) r32;
    L19:
        r42.anchor(r15);
        return;
    L21:
        if ((r22 instanceof g) == false) goto L27;
        if ((r32 instanceof EdgeInsets) == false) goto L25;
        r16 = (EdgeInsets) r32;
    L25:
        r42.padding(r16);
        return;
    L27:
        if ((r22 instanceof E4.e) == false) goto L33;
        if ((r32 instanceof Double) == false) goto L31;
        r17 = (Double) r32;
    L31:
        r42.bearing(r17);
        return;
    L33:
        if ((r22 instanceof E4.h) == true) goto L35;
        return;
    L35:
        if ((r32 instanceof Double) == false) goto L37;
        r12 = (Double) r32;
    L37:
        r42.pitch(r12);
    }

    public static final long a(float r42, float r52) {
        long r02 = Float.floatToRawIntBits(r42);
        long r43 = (Float.floatToRawIntBits(r52) & 4294967295L) | (r02 << 32);
        int r03 = AbstractC1241a.f12868b;
        return r43;
    }

    public static final void b(B5.a r20, c1.p r21, a0.a r22, C0488p r23, int r24, int r25) {
        r23.U(-2032877254);
        if ((r24 & 6) == 0) goto L5;
        int r02 = r24;
    L10:
        int r12 = r25 & 2;
        if (r12 == 0) goto L15;
        r02 = r02 | 48;
    L13:
        c1.p r26 = r21;
    L22:
        if ((r24 & 384) == 0) goto L24;
    L28:
        int r122 = r02;
        if ((r122 & 147) == 146) goto L31;
    L34:
        if (r12 == 0) goto L36;
        c1.p r16 = new c1.p();
    L37:
        View r11 = (View) r23.k(AndroidCompositionLocals_androidKt.f9095f);
        Y0.b r10 = (Y0.b) r23.k(A0.f1706f);
        k r9 = (k) r23.k(A0.f1710l);
        C0484n r52 = C0464d.O(r23);
        S.X r42 = C0464d.P(r22, r23);
        boolean r19 = false;
        UUID r03 = (UUID) A.H(new Object[0], null, C0785c.f9748b, r23, 3072, 6);
        boolean r13 = r23.f(r11) | r23.f(r10);
        Object r27 = r23.I();
        Object r32 = C0480l.f6456a;
        if (r13 == true) goto L42;
        if (r27 == r32) goto L42;
        k r14 = r9;
        int r18 = r122;
        Object r28 = r27;
    L50:
        q r102 = (q) r28;
        boolean r04 = r23.h(r102);
        Object r29 = r23.I();
        if (r04 == true) goto L53;
        if (r29 == r32) goto L53;
    L54:
        C0464d.c(r102, (B5.c) r29, r23);
        boolean r05 = r23.h(r102);
        if ((r18 & 14) != 4) goto L57;
        boolean r210 = true;
    L58:
        boolean r06 = r05 | r210;
        if ((r18 & 112) != 32) goto L61;
        r19 = true;
    L61:
        boolean r07 = (r06 | r19) | r23.f(r14);
        Object r211 = r23.I();
        if (r07 == true) goto L64;
        if (r211 == r32) goto L64;
    L65:
        C0464d.i((B5.a) r211, r23);
        r26 = r16;
    L66:
        C0481l0 r7 = r23.s();
        if (r7 == null) goto L70;
        r7.f6460d = new r(r20, r26, r22, r24, r25, 4);
        return;
    L70:
        return;
    L64:
        r211 = new C(r102, r20, r16, r14, 1);
        r23.c0(r211);
        goto L65
    L57:
        r210 = false;
    L53:
        r29 = new C0783a(r102, 0);
        r23.c0(r29);
    L42:
        r14 = r9;
        r18 = r122;
        q r212 = new q(r20, r16, r11, r14, r10, r03);
        a0.a r53 = new a0.a(488261145, new C0415k(r42, 2), true);
        o r08 = r212.f9784l;
        r08.setParentCompositionContext(r52);
        r08.f9778o.setValue(r53);
        r08.f9780q = true;
        if (r08.f2000d == null) goto L45;
    L49:
        r08.c();
        r23.c0(r212);
        r28 = r212;
        goto L50
    L45:
        if (r08.isAttachedToWindow() == true) goto L49;
        throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
    L36:
        r16 = r26;
        goto L37
    L31:
        if (r23.z() == false) goto L34;
        r23.N();
        goto L66
    L24:
        if (r23.h(r22) == false) goto L26;
        int r33 = 256;
    L27:
        r02 = r02 | r33;
        goto L28
    L26:
        r33 = 128;
        goto L27
    L15:
        if ((r24 & 48) != 0) goto L13;
        r26 = r21;
        if (r23.f(r26) == false) goto L19;
        int r34 = 32;
    L20:
        r02 = r02 | r34;
        goto L22
    L19:
        r34 = 16;
        goto L20
    L5:
        if (r23.h(r20) == false) goto L7;
        int r09 = 4;
    L8:
        r02 = r09 | r24;
        goto L10
    L7:
        r09 = 2;
        goto L8
    }

    public static final void c(I5.g r7, InterfaceC1006q r8, B.z r9, B5.e r10, C0488p r11, int r12) {
        r11.U(2002163445);
        if (r11.h(r7) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r12;
        if (r11.f(r8) == false) goto L9;
        int r13 = 32;
    L10:
        int r04 = r03 | r13;
        if (r11.f(r9) == false) goto L13;
        int r14 = 256;
    L14:
        int r05 = r04 | r14;
        if (r11.h(r10) == false) goto L17;
        int r15 = 2048;
    L19:
        if (((r05 | r15) & 1171) == 1170) goto L21;
    L24:
        I2.b.h(a0.f.b(-1488997347, new androidx.compose.foundation.lazy.layout.a(r9, r8, r10, C0464d.P(r7, r11)), r11), r11, 6);
    L25:
        C0481l0 r112 = r11.s();
        if (r112 == null) goto L29;
        r112.f6460d = new C0050t(r7, r8, r9, r10, r12);
        return;
    L29:
        return;
    L21:
        if (r11.z() == false) goto L24;
        r11.N();
        goto L25
    L17:
        r15 = 1024;
        goto L19
    L13:
        r14 = 128;
        goto L14
    L9:
        r13 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public static final void d(InterfaceC1006q r7, a0.a r8, C0488p r9, int r10) {
        r9.U(-1177876616);
        if ((r10 & 6) == 0) goto L5;
        int r02 = r10;
    L11:
        if ((r10 & 48) != 0) goto L18;
        if (r9.h(r8) == false) goto L15;
        int r12 = 32;
    L16:
        r02 = r02 | r12;
        goto L18
    L15:
        r12 = 16;
    L18:
        if ((r02 & 19) == 18) goto L20;
    L23:
        c1.d r13 = c1.d.f9752b;
        int r22 = ((r02 >> 3) & 14) | 384;
        int r03 = ((r02 << 3) & 112) | r22;
        int r23 = r9.f6496P;
        InterfaceC0473h0 r32 = r9.m();
        InterfaceC1006q r42 = AbstractC0990a.d(r9, r7);
        InterfaceC0129k.g.getClass();
        C0127i r52 = C0128j.f1283b;
        int r04 = ((r03 << 6) & 896) | 6;
        r9.W();
        if (r9.f6495O == false) goto L26;
        r9.l(r52);
    L27:
        C0464d.T(C0128j.f1287f, r9, r13);
        C0464d.T(C0128j.f1286e, r9, r32);
        C0126h r14 = C0128j.g;
        if (r9.f6495O == false) goto L30;
    L31:
        f5.f.w(r23, r9, r23, r14);
    L32:
        C0464d.T(C0128j.f1285d, r9, r42);
        r8.invoke(r9, Integer.valueOf((r04 >> 6) & 14));
        r9.p(true);
    L33:
        C0481l0 r92 = r9.s();
        if (r92 == null) goto L37;
        r92.f6460d = new V(r7, r10, 7, r8);
        return;
    L37:
        return;
    L30:
        if (l.c(r9.I(), Integer.valueOf(r23)) == true) goto L32;
    L26:
        r9.f0();
        goto L27
    L20:
        if (r9.z() == false) goto L23;
        r9.N();
        goto L33
    L5:
        if (r9.f(r7) == false) goto L7;
        int r05 = 4;
    L8:
        r02 = r05 | r10;
        goto L11
    L7:
        r05 = 2;
        goto L8
    }

    public static final void e(int r32, List r42) {
        int r43 = r42.size();
        if (r32 < 0) goto L7;
        if (r32 >= r43) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException("Index " + r32 + " is out of bounds. The list has " + r43 + " elements.");
    }

    public static final void f(List r22, int r32, int r42) {
        int r23 = r22.size();
        if (r32 > r42) goto L12;
        if (r32 < 0) goto L10;
        if (r42 > r23) goto L8;
        return;
    L8:
        throw new IndexOutOfBoundsException("toIndex (" + r42 + ") is more than than the list size (" + r23 + ')');
    L10:
        throw new IndexOutOfBoundsException(AbstractC0028w.o("fromIndex (", r32, ") is less than 0."));
    L12:
        throw new IllegalArgumentException("Indices are out of order. fromIndex (" + r32 + ") is greater than toIndex (" + r42 + ").");
    }

    public static final Object[] g(Object[] r32, int r42, Object r52, Object r6) {
        Object[] r02 = new Object[r32.length + 2];
        AbstractC1544j.a0(r32, 0, r02, r42, 6);
        AbstractC1544j.Y(r32, r42 + 2, r02, r42, r32.length);
        r02[r42] = r52;
        r02[r42 + 1] = r6;
        return r02;
    }

    public static final Object[] h(int r32, Object[] r42) {
        Object[] r02 = new Object[r42.length - 2];
        AbstractC1544j.a0(r42, 0, r02, r32, 6);
        AbstractC1544j.Y(r42, r32, r02, r32 + 2, r42.length);
        return r02;
    }

    public static final Object[] i(int r32, Object[] r42) {
        Object[] r02 = new Object[r42.length - 1];
        AbstractC1544j.a0(r42, 0, r02, r32, 6);
        AbstractC1544j.Y(r42, r32, r02, r32 + 1, r42.length);
        return r02;
    }

    public static void j(StringBuilder r02, Object r12, B5.c r22) {
        if (r22 == null) goto L4;
        r02.append((CharSequence) r22.invoke(r12));
        return;
    L4:
        if (r12 != null) goto L6;
        boolean r23 = true;
    L7:
        if (r23 == false) goto L10;
        r02.append((CharSequence) r12);
        return;
    L10:
        if ((r12 instanceof Character) == false) goto L12;
        r02.append(((Character) r12).charValue());
        return;
    L12:
        r02.append(r12.toString());
        return;
    L6:
        r23 = r12 instanceof CharSequence;
        goto L7
    }

    public static String k(int r42, int r52, String r6) {
        if (r42 < 0) goto L5;
        if (r52 < 0) goto L10;
        return D5.b.F("%s (%s) must not be greater than size (%s)", new Object[]{r6, Integer.valueOf(r42), Integer.valueOf(r52)});
    L10:
        throw new IllegalArgumentException(f5.f.q(r52, "negative size: "));
    L5:
        return D5.b.F("%s (%s) must not be negative", new Object[]{r6, Integer.valueOf(r42)});
    }

    public static C1582b l(C1582b r12) {
        r12.n();
        r12.f14981c = true;
        if (r12.f14980b <= 0) goto L6;
        return r12;
    L6:
        return C1582b.f14978d;
    }

    public static boolean m(f[] r6, f[] r7) {
        if (r6 == null) goto L21;
        if (r7 == null) goto L21;
        if (r6.length == r7.length) goto L9;
        return false;
    L9:
        int r12 = 0;
    L11:
        if (r12 >= r6.length) goto L19;
        f r22 = r6[r12];
        char r32 = r22.f12673a;
        f r42 = r7[r12];
        if (r32 != r42.f12673a) goto L18;
        if (r22.f12674b.length != r42.f12674b.length) goto L18;
        r12 = r12 + 1;
    L18:
        return false;
    L19:
        return true;
    L21:
        return false;
    }

    public static void n(Object r22, String r32, boolean r42) {
        if (r42 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(D5.b.F(r32, new Object[]{r22}));
    }

    public static void o(String r22, int r32, boolean r42) {
        if (r42 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(D5.b.F(r22, new Object[]{Integer.valueOf(r32)}));
    }

    public static void p(String r02, boolean r12) {
        if (r12 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r02);
    }

    public static void q(boolean r02) {
        if (r02 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void r(boolean r12, String r22, long r32) {
        if (r12 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(D5.b.F(r22, new Object[]{Long.valueOf(r32)}));
    }

    public static void s(int r6, int r7) {
        if (r6 < 0) goto L8;
        if (r6 >= r7) goto L8;
        return;
    L8:
        if (r6 < 0) goto L13;
        if (r7 < 0) goto L12;
        String r62 = D5.b.F("%s (%s) must be less than size (%s)", new Object[]{"index", Integer.valueOf(r6), Integer.valueOf(r7)});
    L15:
        throw new IndexOutOfBoundsException(r62);
    L12:
        throw new IllegalArgumentException(f5.f.q(r7, "negative size: "));
    L13:
        r62 = D5.b.F("%s (%s) must not be negative", new Object[]{"index", Integer.valueOf(r6)});
        goto L15
    }

    public static void t(Object r02, String r12) {
        if (r02 == null) goto L5;
        return;
    L5:
        throw new NullPointerException(String.valueOf(r12));
    }

    public static void u(Object r02, String r12) {
        if (r02 == null) goto L5;
        return;
    L5:
        throw new NullPointerException(r12);
    }

    public static void v(int r22, int r32) {
        if (r22 < 0) goto L6;
        if (r22 > r32) goto L6;
        return;
    L6:
        throw new IndexOutOfBoundsException(k(r22, r32, "index"));
    }

    public static void w(int r22, int r32, int r42) {
        if (r22 < 0) goto L8;
        if (r32 < r22) goto L8;
        if (r32 > r42) goto L8;
        return;
    L8:
        if (r22 < 0) goto L15;
        if (r22 > r42) goto L15;
        if (r32 < 0) goto L14;
        if (r32 > r42) goto L14;
        String r23 = D5.b.F("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(r32), Integer.valueOf(r22)});
    L17:
        throw new IndexOutOfBoundsException(r23);
    L14:
        r23 = k(r32, r42, "end index");
    L15:
        r23 = k(r22, r42, "start index");
        goto L17
    }

    public static int x(Context r6, String r7) {
        int r02 = Process.myPid();
        int r12 = Process.myUid();
        String r22 = r6.getPackageName();
        if (r6.checkPermission(r7, r02, r12) == (-1)) goto L33;
        String r72 = f1.f.d(r7);
        if (r72 == null) goto L31;
        if (r22 != null) goto L15;
        String[] r23 = r6.getPackageManager().getPackagesForUid(r12);
        if (r23 != null) goto L12;
        return -1;
    L12:
        if (r23.length <= 0) goto L34;
        r22 = r23[0];
        goto L15
    L34:
        return -1;
    L15:
        int r32 = Process.myUid();
        String r42 = r6.getPackageName();
        if (r32 == r12) goto L18;
    L26:
        int r24 = f1.f.c((AppOpsManager) f1.f.a(r6, AppOpsManager.class), r72, r22);
    L27:
        if (r24 == 0) goto L31;
        return -2;
    L18:
        if (Objects.equals(r42, r22) == false) goto L26;
        if (Build.VERSION.SDK_INT < 29) goto L25;
        AppOpsManager r33 = f1.g.c(r6);
        r24 = f1.g.a(r33, r72, Binder.getCallingUid(), r22);
        if (r24 != 0) goto L27;
        r24 = f1.g.a(r33, r72, r12, f1.g.b(r6));
        goto L27
    L25:
        r24 = f1.f.c((AppOpsManager) f1.f.a(r6, AppOpsManager.class), r72, r22);
    L31:
        return 0;
    L33:
        return -1;
    }

    public static void y(Object r22, String r32, boolean r42) {
        if (r42 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(D5.b.F(r32, new Object[]{r22}));
    }

    public static void z(String r02, boolean r12) {
        if (r12 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r02));
    }

    public abstract boolean A(C0.g r12);

    public abstract Object L(C0.g r12);

    public abstract void a0(byte[] r12, int r22, int r32);
}
