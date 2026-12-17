package a2;

import A.AbstractC0005b;
import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0025t;
import A.C0027v;
import B3.RunnableC0079d;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import P.AbstractC0445z0;
import S.C0461b0;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.util.Log;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.InterfaceC0703t;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapView;
import com.mapbox.maps.ScreenCoordinate;
import d.C0966h;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0998i;
import e0.C1003n;
import e0.InterfaceC1006q;
import g1.AbstractC1126h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import l0.C1292u;
import o5.C1507g;
import org.json.JSONException;
import p5.AbstractC1545k;
import p5.AbstractC1546l;
import p5.AbstractC1547m;
import p5.AbstractC1557w;
import p5.C1553s;
import p5.C1554t;
import q5.C1582b;
import r0.C1628f;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* renamed from: a2.r1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0623r1 {
    public static final void a(String r12, C0646x0 r13, InterfaceC1006q r14, C0488p r15, int r16) {
        r15.U(-1016834439);
        if ((r16 & 6) == 0) goto L5;
        int r32 = r16;
    L11:
        if ((r16 & 48) != 0) goto L18;
        if (r15.h(r13) == false) goto L15;
        int r52 = 32;
    L16:
        r32 = r32 | r52;
        goto L18
    L15:
        r52 = 16;
    L18:
        if ((r16 & 384) != 0) goto L25;
        if (r15.f(r14) == false) goto L22;
        int r53 = 256;
    L23:
        r32 = r32 | r53;
        goto L25
    L22:
        r53 = 128;
    L25:
        if ((r32 & 147) == 146) goto L27;
    L30:
        r15.R(820297774, r12);
        r15.T(820297553);
        Object r54 = r15.I();
        S.Q r6 = C0480l.f6456a;
        if (r54 != r6) goto L33;
        r54 = new C0650y0();
        r15.c0(r54);
    L33:
        C0650y0 r55 = (C0650y0) r54;
        r15.p(false);
        r15.T(820301954);
        if ((r32 & 14) != 4) goto L36;
        boolean r42 = true;
    L37:
        boolean r43 = r42 | r15.h(r13);
        Object r7 = r15.I();
        if (r43 == true) goto L40;
        if (r7 == r6) goto L40;
    L41:
        B5.c r44 = (B5.c) r7;
        r15.p(false);
        r15.T(820334989);
        boolean r72 = r15.h(r13) | r15.h(r55);
        Object r8 = r15.I();
        if (r72 == true) goto L44;
        if (r8 == r6) goto L44;
    L45:
        r15.p(false);
        androidx.compose.ui.viewinterop.a.b(r44, r14, (B5.c) r8, r15, (r32 >> 3) & 112, 0);
        r15.p(false);
    L46:
        C0481l0 r62 = r15.s();
        if (r62 == null) goto L50;
        r62.f6460d = new C0558b(r12, r13, r14, r16, 3);
        return;
    L50:
        return;
    L44:
        r8 = new D3.m(6, r13, r55);
        r15.c0(r8);
    L40:
        r7 = new D3.m(r12, r13);
        r15.c0(r7);
        goto L41
    L36:
        r42 = false;
        goto L37
    L27:
        if (r15.z() == false) goto L30;
        r15.N();
        goto L46
    L5:
        if (r15.f(r12) == false) goto L7;
        int r33 = 4;
    L8:
        r32 = r33 | r16;
        goto L11
    L7:
        r33 = 2;
        goto L8
    }

    public static final void b(final String r25, final Map r26, final CameraOptions r27, final int r28, C0488p r29, final int r30) {
        r29.U(-116286626);
        if ((r30 & 6) == 0) goto L5;
        int r02 = r30;
    L11:
        if ((r30 & 48) != 0) goto L18;
        if (r29.h(r26) == false) goto L15;
        int r22 = 32;
    L16:
        r02 = r02 | r22;
        goto L18
    L15:
        r22 = 16;
    L18:
        if ((r30 & 384) != 0) goto L25;
        if (r29.h(r27) == false) goto L22;
        int r23 = 256;
    L23:
        r02 = r02 | r23;
        goto L25
    L22:
        r23 = 128;
    L25:
        if ((r30 & 3072) != 0) goto L32;
        if (r29.d(r28) == false) goto L29;
        int r24 = 2048;
    L30:
        r02 = r02 | r24;
        goto L32
    L29:
        r24 = 1024;
    L32:
        if ((r02 & 1171) == 1170) goto L34;
    L37:
        Y0.b r14 = (Y0.b) r29.k(E0.A0.f1706f);
        final double r32 = r14.t(54);
        List r7 = AbstractC1545k.J0(r26.keySet());
        final S.X r52 = C0464d.P(r7, r29);
        final S.X r6 = C0464d.P(r27, r29);
        r29.T(851998188);
        Object r210 = r29.I();
        Object r15 = C0480l.f6456a;
        S.Q r12 = S.Q.f6396f;
        if (r210 != r15) goto L40;
        r210 = C0464d.M(C1553s.f14914a, r12);
        r29.c0(r210);
    L40:
        S.X r211 = (S.X) r210;
        r29.p(false);
        r29.T(852001037);
        Object r10 = r29.I();
        if (r10 != r15) goto L43;
        r10 = C0464d.M(null, r12);
        r29.c0(r10);
    L43:
        final S.X r102 = (S.X) r10;
        r29.p(false);
        MapView r13 = (MapView) r102.getValue();
        r29.T(852019490);
        boolean r122 = r29.f(r52);
        Object r132 = r29.I();
        if (r122 == true) goto L46;
        if (r132 == r15) goto L46;
    L47:
        r29.p(false);
        C0464d.c(r13, (B5.c) r132, r29);
        MapView r16 = (MapView) r102.getValue();
        Integer r123 = Integer.valueOf(r28);
        Integer r133 = Integer.valueOf(r7.size());
        r29.T(852025917);
        Object r9 = r29.B();
        Y0.b r232 = r14;
        int r242 = r02;
        if ((r9 instanceof Double) == true) goto L50;
    L52:
        r29.d0(Double.valueOf(r32));
        boolean r92 = true;
    L53:
        boolean r93 = (r92 | r29.f(r52)) | r29.f(r6);
        Object r142 = r29.I();
        if (r93 == true) goto L58;
        if (r142 == r15) goto L58;
        Object r94 = r15;
    L59:
        r29.p(false);
        C0464d.h(r16, r123, r133, (B5.e) r142, r29);
        r29.T(852027678);
        boolean r17 = r29.f(r52);
        Object r124 = r29.I();
        if (r17 == true) goto L62;
        if (r124 == r94) goto L62;
    L63:
        r29.p(false);
        C0464d.f((B5.e) r124, r29, r7);
        FillElement r125 = androidx.compose.foundation.layout.c.f8992c;
        B0.F r134 = AbstractC0019m.e(C0991b.f11140a, false);
        int r18 = r29.f6496P;
        InterfaceC0473h0 r143 = r29.m();
        InterfaceC1006q r126 = AbstractC0990a.d(r29, r125);
        InterfaceC0129k.g.getClass();
        B5.a r152 = C0128j.f1283b;
        r29.W();
        if (r29.f6495O == false) goto L66;
        r29.l(r152);
    L67:
        C0464d.T(C0128j.f1287f, r29, r134);
        C0464d.T(C0128j.f1286e, r29, r143);
        C0126h r03 = C0128j.g;
        if (r29.f6495O == false) goto L70;
    L71:
        f5.f.w(r18, r29, r18, r03);
    L72:
        C0464d.T(C0128j.f1285d, r29, r126);
        androidx.compose.foundation.layout.a r04 = androidx.compose.foundation.layout.a.f8989a;
        r29.R(535807314, r25);
        InterfaceC1006q r127 = r04.b();
        r29.T(535809969);
        if ((r242 & 14) != 4) goto L75;
        boolean r05 = true;
    L76:
        Object r19 = r29.B();
        if ((r19 instanceof Double) == true) goto L79;
    L81:
        r29.d0(Double.valueOf(r32));
        boolean r110 = true;
    L82:
        boolean r06 = ((r05 | r110) | r29.f(r52)) | r29.f(r6);
        Object r111 = r29.I();
        if (r06 == true) goto L87;
        if (r111 == r94) goto L87;
        final S.X r144 = r211;
        List r103 = r7;
        boolean r135 = true;
    L88:
        r29.p(false);
        androidx.compose.ui.viewinterop.a.b((B5.c) r111, r127, null, r29, 0, 4);
        r29.p(false);
        r29.T(535843172);
        if (((List) r144.getValue()).size() != r103.size()) goto L98;
        Iterator r07 = ((List) r144.getValue()).iterator();
        int r112 = 0;
    L92:
        if (r07.hasNext() == false) goto L98;
        Object r212 = r07.next();
        int r33 = r112 + 1;
        if (r112 < 0) goto L96;
        ScreenCoordinate r213 = (ScreenCoordinate) r212;
        Y0.b r53 = r232;
        I2.b.d((N1) AbstractC1557w.V(r103.get(r112), r26), androidx.compose.foundation.layout.b.d(r53.f0((float) r213.getX()) - 50, r53.f0((float) r213.getY()) - 46), r29, 0);
        r112 = r33;
        r232 = r53;
        goto L92
    L96:
        AbstractC1546l.h0();
        throw null;
    L98:
        r29.p(false);
        r29.p(r135);
    L99:
        C0481l0 r72 = r29.s();
        if (r72 == null) goto L105;
        r72.f6460d = new Z0(r25, r26, r27, r28, r30);
        return;
    L105:
        return;
    L87:
        r135 = true;
        r144 = r211;
        r103 = r7;
        Object r95 = new Y0(r25, r102, r32, r52, r6, r144);
        r29.c0(r95);
        r111 = r95;
        goto L88
    L79:
        if (r32 != ((Number) r19).doubleValue()) goto L81;
        r110 = false;
        goto L82
    L75:
        r05 = false;
        goto L76
    L70:
        if (kotlin.jvm.internal.l.c(r29.I(), Integer.valueOf(r18)) == true) goto L72;
    L66:
        r29.f0();
    L62:
        r124 = new C0576f1(r102, r52, r211, null);
        r29.c0(r124);
    L58:
        r94 = r15;
        r142 = new C0572e1(r102, r32, r52, r6, r211, null);
        r29.c0(r142);
        goto L59
    L50:
        if (r32 != ((Number) r9).doubleValue()) goto L52;
        r92 = false;
    L46:
        r132 = new F0(r102, r52, r211, 1);
        r29.c0(r132);
        goto L47
    L34:
        if (r29.z() == false) goto L37;
        r29.N();
        goto L99
    L5:
        if (r29.f(r25) == false) goto L7;
        int r08 = 4;
    L8:
        r02 = r08 | r30;
        goto L11
    L7:
        r08 = 2;
        goto L8
    }

    public static final void c(double r12, S.X r14, S.X r15, S.X r16, MapView r17) {
        if (r17.getWidth() != 0) goto L5;
        return;
    L5:
        if (r17.getHeight() == 0) goto L14;
        double r9 = Math.min(r12, Math.min(r17.getWidth() * 0.25d, r17.getHeight() * 0.25d));
        if (((List) r14.getValue()).size() != 1) goto L10;
        CameraOptions r02 = (CameraOptions) r15.getValue();
    L11:
        r17.getMapboxMap().setCamera(r02);
        d(r14, r16, r17);
        return;
    L10:
        r02 = r17.getMapboxMap().cameraForCoordinates((List) r14.getValue(), new EdgeInsets(r9, r9, r9, r9), Double.valueOf(0.0d), Double.valueOf(0.0d));
        goto L11
    }

    public static final void d(S.X r32, S.X r42, MapView r52) {
        List r33 = (List) r32.getValue();
        ArrayList r02 = new ArrayList(AbstractC1547m.i0(r33));
        Iterator r34 = r33.iterator();
    L4:
        if (r34.hasNext() == false) goto L6;
        Point r12 = (Point) r34.next();
        r02.add(r52.getMapboxMap().pixelForCoordinate(r12));
        goto L4
    L6:
        r42.setValue(r02);
    }

    public static final void e(String r32, InterfaceC1006q r42, C0488p r52, int r6) {
        kotlin.jvm.internal.l.g(r32, "token");
        kotlin.jvm.internal.l.g(r42, "modifier");
        r52.U(-699465995);
        if ((r6 & 6) == 0) goto L5;
        int r02 = r6;
    L11:
        if ((r6 & 48) != 0) goto L18;
        if (r52.f(r42) == false) goto L15;
        int r12 = 32;
    L16:
        r02 = r02 | r12;
        goto L18
    L15:
        r12 = 16;
    L18:
        if ((r02 & 19) == 18) goto L20;
    L23:
        int r13 = (r02 & 14) | 48;
        a(r32, null, r42, r52, ((r02 << 3) & 896) | r13);
    L24:
        C0481l0 r53 = r52.s();
        if (r53 == null) goto L28;
        r53.f6460d = new M0(r32, r42, r6, 1);
        return;
    L28:
        return;
    L20:
        if (r52.z() == false) goto L23;
        r52.N();
        goto L24
    L5:
        if (r52.f(r32) == false) goto L7;
        int r03 = 4;
    L8:
        r02 = r03 | r6;
        goto L11
    L7:
        r03 = 2;
        goto L8
    }

    public static final void f(String r21, C0571e0 r22, String r23, int r24, C0488p r25, int r26) {
        kotlin.jvm.internal.l.g(r22, "report");
        r25.U(686365173);
        if (r25.f(r21) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r26 | r02;
        if (r25.h(r22) == false) goto L9;
        int r12 = 32;
    L10:
        int r04 = r03 | r12;
        if (r25.f(r23) == false) goto L13;
        int r13 = 256;
    L14:
        int r05 = r04 | r13;
        if (r25.d(r24) == false) goto L17;
        int r14 = 2048;
    L18:
        int r06 = r05 | r14;
        if ((r06 & 1171) == 1170) goto L21;
    L24:
        C1003n r122 = C1003n.f11167a;
        InterfaceC1006q r15 = androidx.compose.foundation.layout.c.d(androidx.compose.foundation.layout.c.f8990a, r24);
        int r27 = G2.f7775e;
        InterfaceC1006q r16 = r15.e(androidx.compose.foundation.a.b(AbstractC0984a.n(r122, X0.g), l0.M.d(4292799479L), l0.M.f12997a));
        C0998i r132 = C0991b.f11140a;
        B0.F r28 = AbstractC0019m.e(r132, false);
        int r32 = r25.f6496P;
        InterfaceC0473h0 r42 = r25.m();
        InterfaceC1006q r17 = AbstractC0990a.d(r25, r16);
        InterfaceC0129k.g.getClass();
        C0127i r152 = C0128j.f1283b;
        r25.W();
        if (r25.f6495O == false) goto L27;
        r25.l(r152);
    L28:
        C0126h r52 = C0128j.f1287f;
        C0464d.T(r52, r25, r28);
        C0126h r29 = C0128j.f1286e;
        C0464d.T(r29, r25, r42);
        C0126h r43 = C0128j.g;
        if (r25.f6495O == false) goto L31;
    L32:
        f5.f.w(r32, r25, r32, r43);
    L33:
        C0126h r11 = C0128j.f1285d;
        C0464d.T(r11, r25, r17);
        androidx.compose.foundation.layout.a r142 = androidx.compose.foundation.layout.a.f8989a;
        W2.h(r142.b(), r25, 0);
        r25.T(1440070598);
        Object r18 = r25.I();
        S.Q r9 = C0480l.f6456a;
        if (r18 != r9) goto L36;
        r18 = C0464d.L(0);
        r25.c0(r18);
    L36:
        C0461b0 r19 = (C0461b0) r18;
        r25.p(false);
        if (r21 == null) goto L40;
        r25.T(1440072668);
        N1 r33 = new N1(0, r23, "", null);
        Point r44 = r22.f8252c;
        Map r210 = AbstractC1557w.Y(new C1507g(r44, r33));
        CameraOptions r34 = new CameraOptions.Builder().center(r44).zoom(Double.valueOf(14.0d)).build();
        kotlin.jvm.internal.l.f(r34, "build(...)");
        C0461b0 r6 = r19;
        C0126h r7 = r29;
        int r8 = 6;
        C0126h r192 = r43;
        C0126h r20 = r52;
        b(r21, r210, r34, r19.f(), r25, r06 & 14);
        boolean r07 = false;
        r25.p(false);
    L41:
        G2.i(true, r25, r8);
        InterfaceC1006q r110 = androidx.compose.foundation.layout.b.h(r142.a(r122, C0991b.f11148n), 10);
        B0.F r211 = AbstractC0019m.e(r132, r07);
        int r08 = r25.f6496P;
        InterfaceC0473h0 r35 = r25.m();
        InterfaceC1006q r111 = AbstractC0990a.d(r25, r110);
        r25.W();
        if (r25.f6495O == false) goto L45;
        r25.l(r152);
    L46:
        C0464d.T(r20, r25, r211);
        C0464d.T(r7, r25, r35);
        if (r25.f6495O == false) goto L49;
    L50:
        f5.f.w(r08, r25, r08, r192);
    L51:
        C0464d.T(r11, r25, r111);
        C1628f r09 = D5.b.z();
        r25.T(-8050865);
        Object r112 = r25.I();
        if (r112 != r9) goto L54;
        r112 = new C0564c1(r6, 1);
        r25.c0(r112);
    L54:
        r25.p(false);
        X0.g(r09, "Center on shared location", (B5.a) r112, r25, 432);
        r25.p(true);
        r25.p(true);
    L55:
        C0481l0 r62 = r25.s();
        if (r62 == null) goto L59;
        r62.f6460d = new C0558b(r21, r22, r23, r24, r26);
        return;
    L59:
        return;
    L49:
        if (kotlin.jvm.internal.l.c(r25.I(), Integer.valueOf(r08)) == true) goto L51;
    L45:
        r25.f0();
        goto L46
    L40:
        r6 = r19;
        r7 = r29;
        r192 = r43;
        r20 = r52;
        r07 = false;
        r8 = 6;
        r25.T(1440077857);
        X0.a("Map unavailable", r142.a(r122, C0991b.f11144e), r25, 6, 0);
        r25.p(false);
        goto L41
    L31:
        if (kotlin.jvm.internal.l.c(r25.I(), Integer.valueOf(r32)) == true) goto L33;
    L27:
        r25.f0();
        goto L28
    L21:
        if (r25.z() == false) goto L24;
        r25.N();
        goto L55
    L17:
        r14 = 1024;
        goto L18
    L13:
        r13 = 128;
        goto L14
    L9:
        r12 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public static final void g(String r8, Point r9, InterfaceC1006q r10, C0488p r11, int r12) {
        kotlin.jvm.internal.l.g(r10, "modifier");
        r11.U(1548029973);
        if (r11.f(r8) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r12;
        if (r11.h(r9) == false) goto L9;
        int r13 = 32;
    L10:
        int r04 = r03 | r13;
        if ((r04 & 147) == 146) goto L13;
    L16:
        B0.F r14 = AbstractC0019m.e(C0991b.f11140a, false);
        int r32 = r11.f6496P;
        InterfaceC0473h0 r42 = r11.m();
        InterfaceC1006q r52 = AbstractC0990a.d(r11, r10);
        InterfaceC0129k.g.getClass();
        C0127i r6 = C0128j.f1283b;
        r11.W();
        if (r11.f6495O == false) goto L19;
        r11.l(r6);
    L20:
        C0464d.T(C0128j.f1287f, r11, r14);
        C0464d.T(C0128j.f1286e, r11, r42);
        C0126h r15 = C0128j.g;
        if (r11.f6495O == false) goto L23;
    L24:
        f5.f.w(r32, r11, r32, r15);
    L25:
        C0464d.T(C0128j.f1285d, r11, r52);
        androidx.compose.foundation.layout.a r16 = androidx.compose.foundation.layout.a.f8989a;
        C1003n r33 = C1003n.f11167a;
        if (r8 != null) goto L28;
        r11.T(2078917788);
        X0.a("Map unavailable.", r16.a(r33, C0991b.f11144e), r11, 6, 0);
        r11.p(false);
    L29:
        r11.p(true);
    L30:
        C0481l0 r112 = r11.s();
        if (r112 == null) goto L34;
        r112.f6460d = new B(r8, r9, r10, r12, 1);
        return;
    L34:
        return;
    L28:
        r11.T(2078920222);
        a(r8, new C0646x0(r9, EnumC0554a.f8162b, 0), r16.b(), r11, r04 & 14);
        r11.p(false);
        goto L29
    L23:
        if (kotlin.jvm.internal.l.c(r11.I(), Integer.valueOf(r32)) == true) goto L25;
    L19:
        r11.f0();
        goto L20
    L13:
        if (r11.z() == false) goto L16;
        r11.N();
        goto L30
    L9:
        r13 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v51, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r49v0, types: [S.p] */
    public static final void h(final String r43, final InterfaceC1006q r44, float r45, N1 r46, Map r47, B5.c r48, C0488p r49, final int r50, final int r51) {
        r49.U(-482571819);
        if ((r50 & 6) == 0) goto L5;
        int r02 = r50;
    L11:
        if ((r50 & 48) == 0) goto L13;
    L17:
        int r22 = r51 & 4;
        if (r22 == 0) goto L22;
        r02 = r02 | 384;
    L20:
        float r32 = r45;
    L28:
        int r42 = r51 & 8;
        if (r42 == 0) goto L33;
        r02 = r02 | 3072;
    L31:
        N1 r8 = r46;
    L39:
        int r9 = r51 & 16;
        if (r9 == 0) goto L44;
        r02 = r02 | 24576;
    L42:
        Map r10 = r47;
    L50:
        int r11 = r51 & 32;
        if (r11 == 0) goto L55;
        r02 = r02 | 196608;
    L53:
        B5.c r12 = r48;
    L62:
        if ((74899 & r02) == 74898) goto L64;
    L67:
        C1003n r13 = C1003n.f11167a;
        if (r22 == 0) goto L70;
        float r24 = 70;
    L72:
        if (r42 == 0) goto L74;
        r8 = null;
    L74:
        if (r9 == 0) goto L76;
        r10 = C1554t.f14915a;
    L76:
        if (r11 == 0) goto L78;
        r12 = null;
    L78:
        Context r23 = (Context) r49.k(AndroidCompositionLocals_androidKt.f9091b);
        C0705v r33 = ((InterfaceC0703t) r49.k(O1.f.f4471a)).h();
        r49.T(909546960);
        Object r410 = r49.I();
        Object r92 = C0480l.f6456a;
        S.Q r112 = S.Q.f6396f;
        if (r410 != r92) goto L81;
        r410 = C0464d.M(j(r23), r112);
        r49.c0(r410);
    L81:
        S.X r411 = (S.X) r410;
        r49.p(false);
        r49.T(909549193);
        Object r52 = r49.I();
        if (r52 != r92) goto L84;
        r52 = C0464d.M(null, r112);
        r49.c0(r52);
    L84:
        S.X r53 = (S.X) r52;
        r49.p(false);
        r49.T(909551387);
        Object r14 = r49.I();
        if (r14 != r92) goto L87;
        boolean r462 = false;
        r14 = C0464d.L(0);
        r49.c0(r14);
    L88:
        C0461b0 r15 = (C0461b0) r14;
        r49.p(r462);
        r49.T(909553148);
        Object r142 = r49.I();
        if (r142 != r92) goto L91;
        r142 = C0464d.M(Boolean.FALSE, r112);
        r49.c0(r142);
    L91:
        S.X r143 = (S.X) r142;
        r49.p(false);
        r49.T(909555260);
        Object r132 = r49.I();
        if (r132 != r92) goto L94;
        r132 = C0464d.M(Boolean.FALSE, r112);
        r49.c0(r132);
    L94:
        S.X r133 = (S.X) r132;
        r49.p(false);
        S.X r113 = C0464d.P(r12, r49);
        B5.c r463 = r12;
        r49.T(909559298);
        if (r8 == null) goto L101;
        S.X r122 = C0464d.w(C0642w0.f8648b, r49);
        Map r472 = r10;
        Location r102 = (Location) r122.getValue();
        r49.T(909563136);
        boolean r6 = r49.f(r122) | r49.h(r23);
        Object r7 = r49.I();
        if (r6 == true) goto L99;
        if (r7 == r92) goto L99;
    L100:
        boolean r62 = false;
        r49.p(false);
        C0464d.f((B5.e) r7, r49, r102);
    L102:
        r49.p(r62);
        C0646x0 r63 = (C0646x0) r53.getValue();
        if (r63 == null) goto L105;
        Point r64 = r63.f8661a;
    L106:
        EnumC0554a r72 = (EnumC0554a) r411.getValue();
        EnumC0554a r103 = EnumC0554a.f8161a;
        if (r72 != r103) goto L110;
        r64 = null;
    L110:
        r49.T(909577422);
        boolean r73 = r49.f(r113) | r49.h(r64);
        Object r123 = r49.I();
        if (r73 == true) goto L113;
        if (r123 == r92) goto L113;
    L114:
        r49.p(false);
        C0464d.f((B5.e) r123, r49, r64);
        M1.v r65 = new M1.v(2);
        r49.T(909582645);
        Object r74 = r49.I();
        if (r74 != r92) goto L117;
        r74 = new C0(r15, 1);
        r49.c0(r74);
    L117:
        r49.p(false);
        C0966h r66 = T3.A.G(r65, (B5.c) r74, r49, 48);
        if (r8 == null) goto L120;
        boolean r124 = true;
    L121:
        Boolean r125 = Boolean.valueOf(r124);
        r49.T(909591492);
        if ((r02 & 7168) != 2048) goto L124;
        boolean r75 = true;
    L125:
        boolean r76 = (r75 | r49.h(r23)) | r49.h(r66);
        Object r114 = r49.I();
        if (r76 == true) goto L128;
        if (r114 == r92) goto L128;
    L129:
        r49.p(false);
        C0464d.f((B5.e) r114, r49, r125);
        Integer r77 = Integer.valueOf(r15.f());
        r49.T(909606065);
        boolean r115 = r49.h(r33) | r49.h(r23);
        Object r126 = r49.I();
        if (r115 == true) goto L132;
        if (r126 == r92) goto L132;
    L133:
        r49.p(false);
        C0464d.g(r33, r77, (B5.e) r126, r49);
        C0998i r78 = C0991b.f11140a;
        B0.F r34 = AbstractC0019m.e(r78, false);
        int r25 = r49.f6496P;
        InterfaceC0473h0 r116 = r49.m();
        InterfaceC1006q r134 = AbstractC0990a.d(r49, r44);
        InterfaceC0129k.g.getClass();
        C0127i r127 = C0128j.f1283b;
        r49.W();
        if (r49.f6495O == false) goto L136;
        r49.l(r127);
    L137:
        C0126h r67 = C0128j.f1287f;
        C0464d.T(r67, r49, r34);
        C0126h r35 = C0128j.f1286e;
        C0464d.T(r35, r49, r116);
        C0126h r117 = C0128j.g;
        if (r49.f6495O == true) goto L142;
        S.X r252 = r143;
        if (kotlin.jvm.internal.l.c(r49.I(), Integer.valueOf(r25)) == false) goto L143;
    L144:
        C0126h r144 = C0128j.f1285d;
        C0464d.T(r144, r49, r134);
        androidx.compose.foundation.layout.a r135 = androidx.compose.foundation.layout.a.f8989a;
        r49.T(87028413);
        if (r8 == null) goto L147;
        boolean r36 = false;
        W2.h(r135.b(), r49, 0);
    L148:
        r49.p(r36);
        C0646x0 r54 = (C0646x0) r53.getValue();
        C0998i r37 = C0991b.f11147m;
        C0998i r26 = C0991b.f11144e;
        if (r54 != null) goto L151;
    L181:
        C0646x0 r30 = r54;
        S.X r20 = r252;
        if (r8 == null) goto L193;
        if (r43 == null) goto L193;
        if (r472.isEmpty() == true) goto L193;
        r49.T(-1596100350);
        CameraOptions r27 = new CameraOptions.Builder().center((Point) AbstractC1545k.t0(r472.keySet())).zoom(Double.valueOf(14.0d)).build();
        kotlin.jvm.internal.l.f(r27, "build(...)");
        b(r43, r472, r27, r15.f(), r49, (r02 & 14) | ((r02 >> 9) & 112));
        r49.T(87065118);
        boolean r16 = r49.h(r66);
        Object r28 = r49.I();
        if (r16 == true) goto L191;
        if (r28 == r92) goto L191;
        S.X r412 = r411;
    L192:
        r49.p(false);
        C0998i r55 = r37;
        N1 r21 = r8;
        boolean r03 = false;
        Map r222 = r472;
        B5.c r232 = r463;
        S.X r452 = r133;
        P.E0.i((B5.a) r28, androidx.compose.foundation.layout.b.k(r135.a(r13, r55), 0.0f, 0.0f, 0.0f, 24, 7), false, null, null, null, AbstractC0618q.f8509a, r49, 805306368, 508);
        r49.p(false);
        int r68 = 28;
        S.X r253 = r20;
        androidx.compose.foundation.layout.a r17 = r135;
        C0488p r38 = r49;
        C1003n r29 = r13;
    L219:
        r38.T(87103940);
        if (r30 != null) goto L222;
    L228:
        r38.p(r03);
        r38.p(true);
        final N1 r413 = r21;
        final Map r56 = r222;
        final B5.c r69 = r232;
    L229:
        C0481l0 r93 = r49.s();
        if (r93 == null) goto L233;
        final float r39 = r24;
        r93.f6460d = new C0568d1(r43, r44, r39, r413, r56, r69, r50, r51);
        return;
    L233:
        return;
    L222:
        if (((Boolean) r253.getValue()).booleanValue() == false) goto L224;
    L227:
        P.j1.a(androidx.compose.foundation.layout.b.k(r17.a(r29, r55), 0.0f, 0.0f, 0.0f, r68, 7), F.e.f2236a, C1292u.f13067c, 0, 0.0f, 0.0f, null, a0.f.b(-306151263, new C0574f(2, r253, r452), r38), r49, 12583296, 120);
        goto L228
    L224:
        if (((Boolean) r452.getValue()).booleanValue() == true) goto L227;
        if (((EnumC0554a) r412.getValue()) != EnumC0554a.f8162b) goto L228;
    L191:
        r412 = r411;
        r28 = new E0(r412, r66, r15, 2);
        r49.c0(r28);
    L193:
        r232 = r463;
        r222 = r472;
        r21 = r8;
        r452 = r133;
        r253 = r20;
        r412 = r411;
        r55 = r37;
        r49.T(-1595689073);
        InterfaceC1006q r210 = androidx.compose.foundation.layout.b.h(r135.a(r13, r26), 24);
        C0027v r310 = AbstractC0025t.a(AbstractC0014h.f133c, C0991b.f11153s, r49, 48);
        int r82 = r49.f6496P;
        InterfaceC0473h0 r94 = r49.m();
        InterfaceC1006q r211 = AbstractC0990a.d(r49, r210);
        r49.W();
        if (r49.f6495O == false) goto L196;
        r49.l(r127);
    L197:
        C0464d.T(r67, r49, r310);
        C0464d.T(r35, r49, r94);
        if (r49.f6495O == false) goto L200;
    L201:
        f5.f.w(r82, r49, r82, r117);
    L202:
        C0464d.T(r144, r49, r211);
        if (((EnumC0554a) r412.getValue()) != r103) goto L211;
        r49.T(-1373590393);
        X0.a("Allow location to show yourself on the map.", null, r49, 6, 2);
        r49.T(-1568326167);
        boolean r18 = r49.h(r66);
        Object r212 = r49.I();
        if (r18 == true) goto L207;
        if (r212 == r92) goto L207;
    L208:
        r03 = false;
        r49.p(false);
        r17 = r135;
        r29 = r13;
        r38 = r49;
        P.E0.i((B5.a) ((I5.e) r212), null, false, null, null, null, AbstractC0618q.f8510b, r49, 805306368, 510);
        r38.p(false);
    L209:
        r68 = 28;
    L218:
        r38.p(true);
        r38.p(r03);
    L207:
        r212 = new C0604m1(r66);
        r49.c0(r212);
        goto L208
    L211:
        r38 = r49;
        r29 = r13;
        r17 = r135;
        r03 = false;
        if (((Boolean) r452.getValue()).booleanValue() == false) goto L217;
        r38.T(-1373352995);
        X0.a("Couldn't find your location. Check that Location is turned on.", null, r38, 6, 2);
        r38.T(-1568317913);
        Object r610 = r49.I();
        if (r610 != r92) goto L216;
        r610 = new C0564c1(r15, 0);
        r38.c0(r610);
    L216:
        r38.p(false);
        P.E0.i((B5.a) r610, null, false, null, null, null, AbstractC0618q.f8511c, r49, 805306374, 510);
        r38.p(false);
        goto L209
    L217:
        r38.T(-1373120185);
        r68 = 28;
        AbstractC0445z0.a(2, 0, 390, 0, 0, r49, androidx.compose.foundation.layout.c.i(r29, 28));
        AbstractC0005b.b(r38, androidx.compose.foundation.layout.c.d(r29, 8));
        X0.a("Finding your location…", null, r38, 6, 2);
        r38.p(false);
        goto L218
    L200:
        if (kotlin.jvm.internal.l.c(r49.I(), Integer.valueOf(r82)) == true) goto L202;
    L196:
        r49.f0();
        goto L197
    L151:
        if (((EnumC0554a) r411.getValue()) == r103) goto L181;
        r49.T(-1596907776);
        if (r43 == null) goto L163;
        r49.T(-1596890478);
        if (r8 != null) goto L157;
        r49.T(87036087);
        a(r43, r54, r135.b(), r49, r02 & 14);
        r49.p(false);
        C0461b0 r282 = r15;
        boolean r95 = false;
        S.X r292 = r411;
        r30 = r54;
        C0126h r104 = r35;
        C0998i r352 = r37;
    L162:
        r49.p(r95);
        C1003n r57 = r13;
    L164:
        if (r8 == null) goto L166;
        InterfaceC1006q r04 = androidx.compose.foundation.layout.b.h(r135.a(r57, C0991b.f11148n), 12);
    L167:
        B0.F r19 = AbstractC0019m.e(r78, r95);
        int r213 = r49.f6496P;
        InterfaceC0473h0 r311 = r49.m();
        InterfaceC1006q r05 = AbstractC0990a.d(r49, r04);
        r49.W();
        if (r49.f6495O == false) goto L170;
        r49.l(r127);
    L171:
        C0464d.T(r67, r49, r19);
        C0464d.T(r104, r49, r311);
        if (r49.f6495O == false) goto L174;
    L175:
        f5.f.w(r213, r49, r213, r117);
    L176:
        C0464d.T(r144, r49, r05);
        C1628f r06 = D5.b.z();
        r49.T(-1568355109);
        Object r110 = r49.I();
        if (r110 != r92) goto L179;
        S.X r312 = r252;
        r110 = new C0603m0(2, r312, r282);
        r49.c0(r110);
    L180:
        r49.p(r95);
        X0.g(r06, "Refresh and center on my location", (B5.a) r110, r49, 432);
        r49.p(true);
        r49.p(r95);
        r232 = r463;
        r222 = r472;
        r253 = r312;
        r29 = r57;
        r21 = r8;
        r03 = r95;
        r17 = r135;
        r38 = r49;
        r452 = r133;
        r412 = r292;
        r55 = r352;
        r68 = 28;
        goto L219
    L179:
        r312 = r252;
        goto L180
    L174:
        if (kotlin.jvm.internal.l.c(r49.I(), Integer.valueOf(r213)) == true) goto L176;
    L170:
        r49.f0();
        goto L171
    L166:
        r04 = androidx.compose.foundation.layout.b.k(r135.a(r57, C0991b.f11142c), 0.0f, r24, 14, 0.0f, 9);
        goto L167
    L157:
        r49.T(87038814);
        Point r313 = r54.f8661a;
        C1507g r214 = new C1507g(r313, r8);
        Map r105 = r472;
        kotlin.jvm.internal.l.g(r105, "<this>");
        if (r105.isEmpty() == false) goto L160;
        LinkedHashMap r215 = AbstractC1557w.Y(r214);
    L161:
        CameraOptions r314 = r54.a();
        kotlin.jvm.internal.l.f(r314, "camera(...)");
        r472 = r105;
        r282 = r15;
        r104 = r35;
        r352 = r37;
        r30 = r54;
        r292 = r411;
        r95 = false;
        b(r43, r215, r314, r15.f(), r49, r02 & 14);
        r49.p(false);
        goto L162
    L160:
        LinkedHashMap r216 = new LinkedHashMap(r105);
        r216.put(r313, r8);
        r215 = r216;
        goto L161
    L163:
        r282 = r15;
        r292 = r411;
        r30 = r54;
        r104 = r35;
        r352 = r37;
        r95 = false;
        r49.T(-1596644276);
        r57 = r13;
        X0.a("Map unavailable.", r135.a(r57, r26), r49, 6, 0);
        r49.p(false);
        goto L164
    L147:
        r36 = false;
    L143:
        f5.f.w(r25, r49, r25, r117);
        goto L144
    L142:
        r252 = r143;
        goto L143
    L136:
        r49.f0();
    L132:
        r126 = new C0600l1(r33, r23, r411, r53, r143, r133, r15, null);
        r49.c0(r126);
    L128:
        r114 = new C0592j1(r8, r23, r66, null);
        r49.c0(r114);
        goto L129
    L124:
        r75 = false;
        goto L125
    L120:
        r124 = false;
    L113:
        r123 = new C0588i1(r64, r113, null);
        r49.c0(r123);
        goto L114
    L105:
        r64 = null;
    L99:
        r7 = new C0584h1(r23, r122, r411, r15, r53, r133, null);
        r49.c0(r7);
        goto L100
    L101:
        r472 = r10;
        r62 = false;
        goto L102
    L87:
        r462 = false;
        goto L88
    L70:
        r24 = r32;
        goto L72
    L64:
        if (r49.z() == false) goto L67;
        r49.N();
        r24 = r32;
        r413 = r8;
        r56 = r10;
        r69 = r12;
        goto L229
    L55:
        if ((196608 & r50) != 0) goto L53;
        r12 = r48;
        if (r49.h(r12) == false) goto L59;
        int r136 = 131072;
    L60:
        r02 = r02 | r136;
        goto L62
    L59:
        r136 = 65536;
        goto L60
    L44:
        if ((r50 & 24576) != 0) goto L42;
        r10 = r47;
        if (r49.h(r10) == false) goto L48;
        int r118 = 16384;
    L49:
        r02 = r02 | r118;
        goto L50
    L48:
        r118 = 8192;
        goto L49
    L33:
        if ((r50 & 3072) != 0) goto L31;
        r8 = r46;
        if (r49.f(r8) == false) goto L37;
        int r96 = 2048;
    L38:
        r02 = r02 | r96;
        goto L39
    L37:
        r96 = 1024;
        goto L38
    L22:
        if ((r50 & 384) != 0) goto L20;
        r32 = r45;
        if (r49.c(r32) == false) goto L26;
        int r414 = 256;
    L27:
        r02 = r02 | r414;
        goto L28
    L26:
        r414 = 128;
        goto L27
    L13:
        if (r49.f(r44) == false) goto L15;
        int r217 = 32;
    L16:
        r02 = r02 | r217;
        goto L17
    L15:
        r217 = 16;
        goto L16
    L5:
        if (r49.f(r43) == false) goto L7;
        int r07 = 4;
    L8:
        r02 = r07 | r50;
        goto L11
    L7:
        r07 = 2;
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a3 -> B:12:0x0031). Please report as a decompilation issue!!! */
    public static final Object i(Context r10, EnumC0554a r11, AbstractC1783c r12) {
        if ((r12 instanceof C0608n1) == false) goto L7;
        C0608n1 r02 = (C0608n1) r12;
        int r13 = r02.f8456e;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f8456e = r13 - Integer.MIN_VALUE;
    L8:
        Object r122 = r02.f8455d;
        EnumC1740a r14 = EnumC1740a.f15587a;
        int r22 = r02.f8456e;
        if (r22 == 0) goto L15;
        if (r22 != 1) goto L14;
        Iterator r102 = r02.f8454c;
        LocationManager r112 = r02.f8453b;
        Context r23 = r02.f8452a;
        K2.h.R(r122);
        C0608n1 r9 = r02;
        LocationManager r03 = r112;
        Context r113 = r23;
    L12:
        C0608n1 r24 = r9;
        Location r123 = (Location) r122;
        if (r123 == null) goto L37;
        return r123;
    L37:
        LocationManager r124 = r03;
        r02 = r24;
    L23:
        if (r102.hasNext() == false) goto L38;
        String r25 = (String) r102.next();
        if (r124.isProviderEnabled(r25) == false) goto L23;
        if (kotlin.jvm.internal.l.c(r25, "gps") == false) goto L29;
        long r6 = 25000;
    L30:
        C0612o1 r8 = new C0612o1(r113, r124, r25, null);
        r02.f8452a = r113;
        r02.f8453b = r124;
        r02.f8454c = r102;
        r02.f8456e = 1;
        Object r26 = L5.F.I(r6, r8, r02);
        if (r26 != r14) goto L33;
        return r14;
    L33:
        r9 = r02;
        r03 = r124;
        r122 = r26;
        goto L12
    L29:
        r6 = 10000;
        goto L30
    L38:
        return null;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        K2.h.R(r122);
        r124 = (LocationManager) r10.getSystemService(LocationManager.class);
        C1582b r27 = new C1582b(10);
        if (Build.VERSION.SDK_INT < 31) goto L18;
        r27.add("fused");
    L18:
        r27.add("network");
        if (r11 != EnumC0554a.f8163c) goto L21;
        r27.add("gps");
    L21:
        ListIterator r114 = v0.c.l(r27).listIterator(0);
        r113 = r10;
        r102 = r114;
    L7:
        r02 = new C0608n1(r12);
        goto L8
    }

    public static final EnumC0554a j(Context r12) {
        kotlin.jvm.internal.l.g(r12, "context");
        if (AbstractC1126h.checkSelfPermission(r12, "android.permission.ACCESS_FINE_LOCATION") != 0) goto L6;
        return EnumC0554a.f8163c;
    L6:
        if (AbstractC1126h.checkSelfPermission(r12, "android.permission.ACCESS_COARSE_LOCATION") != 0) goto L9;
        return EnumC0554a.f8162b;
    L9:
        return EnumC0554a.f8161a;
    }

    public static final String k(M3.b r11) {
        N3.l r112 = r11.f4048f;
        HashSet r12 = new HashSet();
        r12.addAll(N3.l.b(r112.f4188c));
        r12.addAll(N3.l.b(r112.f4189d));
        HashMap r22 = new HashMap();
        Iterator r13 = r12.iterator();
    L3:
        String r52 = null;
        if (r13.hasNext() == false) goto L33;
        String r32 = (String) r13.next();
        N3.g r6 = r112.f4188c.c();
        if (r6 != null) goto L51;
    L7:
        String r62 = null;
    L9:
        if (r62 == null) goto L25;
        N3.g r42 = r112.f4188c.c();
        if (r42 == null) goto L22;
        HashSet r7 = r112.f4186a;
        monitor-enter(r7);
        Iterator r53 = r112.f4186a.iterator();     // Catch: Throwable -> L19
    L16:
        if (r53.hasNext() == false) goto L21;
        r112.f4187b.execute(new RunnableC0079d((M3.g) r53.next(), r32, r42));     // Catch: Throwable -> L19
        goto L16
    L21:
        monitor-exit(r7);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    L22:
        N3.r r43 = new N3.r(r62, 2);
    L32:
        r22.put(r32, r43);
        goto L3
    L25:
        N3.g r63 = r112.f4189d.c();
        if (r63 != null) goto L49;
    L29:
        if (r52 == null) goto L31;
        r43 = new N3.r(r52, 1);
        goto L32
    L31:
        Log.w("FirebaseRemoteConfig", "No value of type 'FirebaseRemoteConfigValue' exists for parameter key '" + r32 + "'.");
        r43 = new N3.r("", 0);
        goto L32
    L49:
        r52 = r63.f4162b.getString(r32);     // Catch: JSONException -> L48
        goto L29
    L51:
        r62 = r6.f4162b.getString(r32);     // Catch: JSONException -> L47
    L33:
        N3.r r113 = (N3.r) r22.get("mapbox_token");
        if (r113 != null) goto L36;
        return null;
    L36:
        if (r113.f4221b != 0) goto L38;
        String r114 = "";
    L39:
        String r115 = K5.f.C0(r114).toString();
        if (r115 != null) goto L42;
        return null;
    L42:
        if (K5.m.i0(r115, "pk.", false) == true) goto L44;
        return null;
    L44:
        if (r115.length() > 3) goto L46;
        return null;
    L46:
        return r115;
    L38:
        r114 = r113.f4220a;
        goto L39
    }
}
