package C;

import D0.AbstractC0124f;
import D0.AbstractC0132n;
import D0.Y;
import D0.d0;
import D0.n0;
import D0.q0;
import D0.r0;
import E0.B0;
import E0.C0174b1;
import E0.C0180d1;
import E0.InterfaceC0183e1;
import G.W;
import G.y0;
import M0.C0327f;
import P.O0;
import P.T0;
import S.C0481l0;
import S.C0495t;
import S.X;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.view.KeyEvent;
import com.mapbox.common.location.DeviceLocationProvider;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.threading.AnimationThreadController;
import d4.AbstractC0984a;
import e0.AbstractC1005p;
import i0.C1179b;
import i0.C1181d;
import j0.C1219h;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import k0.C1243c;
import k0.C1244d;
import o.v1;
import o5.C1514n;
import p5.AbstractC1551q;
import r.C1585C;

/* renamed from: C.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0110l extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f829a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f830b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f831c;

    public /* synthetic */ C0110l(int r12, Object r22, Object r32) {
        this.f829a = r12;
        this.f830b = r22;
        this.f831c = r32;
        super(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v26, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r1v29, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v40, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [U.d] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [U.d] */
    /* JADX WARN: Type inference failed for: r6v8, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // B5.a
    public final Object invoke() {
        C0327f r6 = null;
        int r8 = 1;
        C1514n r9 = C1514n.f14137a;
        Object r10 = this.f830b;
        Object r11 = this.f831c;
        switch(this.f829a) {
            case 0: goto L229;
            case 1: goto L219;
            case 2: goto L180;
            case 3: goto L170;
            case 4: goto L166;
            case 5: goto L154;
            case 6: goto L153;
            case 7: goto L150;
            case 8: goto L115;
            case 9: goto L113;
            case 10: goto L107;
            case 11: goto L105;
            case 12: goto L97;
            case 13: goto L95;
            case 14: goto L54;
            case 15: goto L46;
            case 16: goto L44;
            case 17: goto L31;
            case 18: goto L27;
            case 19: goto L12;
            case 20: goto L10;
            case 21: goto L8;
            case 22: goto L6;
            default: goto L4;
        };
    L4:
        ((kotlin.jvm.internal.x) r10).f12981a = AbstractC0124f.i((v.N) r11, B0.M.f421a);
        return r9;
    L6:
        ((N5.g) r10).g(r11);
        return r9;
    L8:
        ((kotlin.jvm.internal.x) r10).f12981a = ((j0.r) r11).u0();
        return r9;
    L10:
        ((C1179b) r10).f12476u.invoke((C1181d) r11);
        return r9;
    L12:
        C1585C r102 = (C1585C) r10;
        Object[] r12 = r102.f14997b;
        long[] r22 = r102.f14996a;
        int r62 = r22.length - 2;
        if (r62 < 0) goto L26;
        int r52 = 0;
    L15:
        long r122 = r22[r52];
        if (((((~r122) << 7) & r122) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L24;
        int r103 = 8 - ((~(r52 - r62)) >>> 31);
        int r14 = 0;
    L18:
        if (r14 >= r103) goto L23;
        if ((255 & r122) >= 128) goto L22;
        ((C0495t) r11).y(r12[(r52 << 3) + r14]);
    L22:
        r122 = r122 >> 8;
        r14 = r14 + 1;
        goto L18
    L23:
        if (r103 != 8) goto L26;
    L24:
        if (r52 == r62) goto L26;
        r52 = r52 + 1;
    L26:
        return r9;
    L27:
        ValueAnimator r104 = (ValueAnimator) r10;
        Object r13 = r104.getAnimatedValue();
        R4.e r112 = (R4.e) r11;
        r112.d(r104.getAnimatedFraction(), r13);
        B5.c r23 = r112.f6280a;
        if (r23 == null) goto L30;
        r23.invoke(r13);
    L30:
        return r9;
    L31:
        Q4.n r15 = (Q4.n) ((v1) r10).f13957a;
        r15.getClass();
        LinkedHashSet r24 = r15.f5908c;
        if (r24.remove((Q4.k) r11) == true) goto L34;
    L43:
        return r9;
    L34:
        if (r24.isEmpty() == false) goto L43;
        Sensor r25 = r15.f5910e;
        if (r25 == null) goto L38;
        boolean r7 = true;
    L39:
        SensorManager r32 = r15.f5907b;
        if (r7 == false) goto L42;
        r32.unregisterListener(r15, r25);
        goto L43
    L42:
        r32.unregisterListener(r15, r15.f5911f);
        r32.unregisterListener(r15, r15.g);
        goto L43
    L38:
        r7 = false;
        goto L39
    L44:
        ((DeviceLocationProvider) r10).removeLocationObserver((Q4.m) r11);
        return r9;
    L46:
        P.S r113 = (P.S) r11;
        T0 r105 = (T0) r10;
        if (kotlin.jvm.internal.l.c(r105, r113.f4951a) == true) goto L53;
        AbstractC1551q.n0(r113.f4952b, new O0(r105, r8));
        C0481l0 r16 = r113.f4953c;
        if (r16 == null) goto L53;
        C0495t r26 = r16.f6458b;
        if (r26 == null) goto L53;
        r26.p(r16, null);
    L53:
        return r9;
    L54:
        long r114 = ((Y0.j) ((X) r11).getValue()).f7359a;
        K.O r106 = (K.O) r10;
        C1243c r42 = r106.g();
        long r132 = 9205357640488583168L;
        if (r42 == null) goto L94;
        W r72 = r106.f3204d;
        if (r72 == null) goto L59;
        r6 = r72.f2381a.f2459a;
    L59:
        if (r6 == null) goto L94;
        if (r6.f3739a.length() == 0) goto L94;
        G.L r63 = (G.L) r106.f3213o.getValue();
        if (r63 != null) goto L66;
        int r64 = -1;
    L67:
        if (r64 == (-1)) goto L94;
        if (r64 == 1) goto L76;
        if (r64 == 2) goto L76;
        if (r64 != 3) goto L75;
        long r82 = r106.j().f6626b;
        int r33 = M0.I.f3713c;
        long r83 = r82 & 4294967295L;
    L73:
        int r34 = (int) r83;
        W r65 = r106.f3204d;
        if (r65 == null) goto L94;
        y0 r66 = r65.d();
        if (r66 == null) goto L94;
        W r84 = r106.f3204d;
        if (r84 == null) goto L94;
        C0327f r85 = r84.f2381a.f2459a;
        if (r85 == null) goto L94;
        int r35 = AbstractC0984a.w(r106.f3202b.b(r34), 0, r85.f3739a.length());
        float r43 = C1243c.d(r66.d(r42.f12873a));
        M0.G r67 = r66.f2685a;
        int r36 = r67.e(r35);
        float r86 = r67.f(r36);
        float r92 = r67.g(r36);
        float r87 = AbstractC0984a.v(r43, Math.min(r86, r92), Math.max(r86, r92));
        if (Y0.j.a(r114, 0) == false) goto L90;
    L92:
        M0.n r17 = r67.f3703b;
        float r27 = r17.d(r36);
        r132 = I2.b.j(r87, ((r17.b(r36) - r27) / 2) + r27);
        goto L94
    L90:
        if (Math.abs(r43 - r87) <= (((int) (r114 >> 32)) / 2)) goto L92;
    L75:
        throw new I0.f();
    L76:
        long r88 = r106.j().f6626b;
        int r37 = M0.I.f3713c;
        r83 = r88 >> 32;
        goto L73
    L66:
        r64 = K.S.f3225a[r63.ordinal()];
    L94:
        return new C1243c(r132);
    L95:
        Context r107 = (Context) r10;
        kotlin.jvm.internal.l.f(r107, "applicationContext");
        String r18 = ((G1.a) r11).f2696a;
        kotlin.jvm.internal.l.g(r18, "name");
        String r19 = r18.concat(".preferences_pb");
        kotlin.jvm.internal.l.g(r19, "fileName");
        return new File(r107.getApplicationContext().getFilesDir(), "datastore/".concat(r19));
    L97:
        W r108 = (W) r10;
        if (r108.b() == true) goto L100;
        ((j0.n) r11).a(C1219h.f12639e);
    L104:
        return Boolean.TRUE;
    L100:
        InterfaceC0183e1 r110 = r108.f2383c;
        if (r110 == null) goto L104;
        ((B0) r110).b();
        goto L104
    L105:
        ((W) r10).f2399u.invoke(new S0.l(((S0.m) r11).f6696e));
        return Boolean.TRUE;
    L107:
        S0.B r109 = (S0.B) r10;
        X r115 = (X) r11;
        if (M0.I.a(r109.f6626b, ((S0.B) r115.getValue()).f6626b) == true) goto L110;
    L111:
        r115.setValue(r109);
    L112:
        return r9;
    L110:
        if (kotlin.jvm.internal.l.c(r109.f6627c, ((S0.B) r115.getValue()).f6627c) == true) goto L112;
    L113:
        SharedPreferences r111 = ((Context) r10).getSharedPreferences((String) r11, 0);
        kotlin.jvm.internal.l.f(r111, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
        return r111;
    L115:
        C0174b1 r1010 = (C0174b1) r10;
        K0.h r116 = r1010.f2018e;
        K0.h r28 = r1010.f2019f;
        Float r38 = r1010.f2016c;
        Float r44 = r1010.f2017d;
        if (r116 == null) goto L119;
        if (r38 == null) goto L119;
        float r68 = ((Number) r116.f3339a.invoke()).floatValue() - r38.floatValue();
    L120:
        if (r28 == null) goto L123;
        if (r44 == null) goto L123;
        float r39 = ((Number) r28.f3339a.invoke()).floatValue() - r44.floatValue();
    L125:
        if (r68 == 0.0f) goto L127;
    L129:
        E0.O r117 = (E0.O) r11;
        int r310 = r117.z(r1010.f2014a);
        C0180d1 r45 = (C0180d1) r117.o().f(r117.f1904n);
        if (r45 != null) goto L232;
    L134:
        r117.f1896d.invalidate();
        C0180d1 r46 = (C0180d1) r117.o().f(r310);
        if (r46 == null) goto L145;
        K0.o r47 = r46.f2032a;
        if (r47 == null) goto L145;
        D0.F r48 = r47.f3376c;
        if (r48 == null) goto L145;
        if (r116 == null) goto L142;
        r117.f1907q.i(r310, r116);
    L142:
        if (r28 == null) goto L144;
        r117.f1908r.i(r310, r28);
    L144:
        r117.v(r48);
    L145:
        if (r116 == null) goto L147;
        r1010.f2016c = (Float) r116.f3339a.invoke();
    L147:
        if (r28 == null) goto L149;
        r1010.f2017d = (Float) r28.f3339a.invoke();
    L149:
        return r9;
    L232:
        s1.i r53 = r117.f1905o;     // Catch: IllegalStateException -> L231
        if (r53 == null) goto L134;
        r53.f15443a.setBoundsInScreen(r117.f(r45));     // Catch: IllegalStateException -> L231
        goto L134
    L127:
        if (r39 != 0.0f) goto L129;
    L123:
        r39 = 0.0f;
    L119:
        r68 = 0.0f;
        goto L120
    L150:
        E0.B r1011 = (E0.B) r10;
        b1.o r118 = (b1.o) r11;
        r1011.getAndroidViewsHandler$ui_release().removeViewInLayout(r118);
        HashMap<D0.F, b1.i> r119 = r1011.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder();
        kotlin.jvm.internal.A.c(r119).remove(r1011.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(r118));
        r118.setImportantForAccessibility(0);
        return r9;
    L154:
        ValueAnimator[] r1012 = (ValueAnimator[]) r10;
        int r29 = r1012.length;
        int r311 = 0;
    L155:
        D4.m r49 = (D4.m) r11;
        if (r311 >= r29) goto L161;
        ValueAnimator r54 = r1012[r311];
        if ((r54 instanceof E4.d) == false) goto L160;
        r49.getClass();
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new D4.i((E4.d) r54, r49));
        r311 = r311 + 1;
        goto L155
    L160:
        MapboxLogger.logE("Mbgl-CameraManager", "All animators must be CameraAnimator's to be registered!");
    L165:
        return r9;
    L161:
        HashSet r210 = r49.f1626a;
        ArrayList r312 = new ArrayList(r1012.length);
        int r410 = r1012.length;
        int r73 = 0;
    L162:
        if (r73 >= r410) goto L164;
        ValueAnimator r120 = r1012[r73];
        kotlin.jvm.internal.l.e(r120, "null cannot be cast to non-null type com.mapbox.maps.plugin.animation.animator.CameraAnimator<*>");
        r312.add((E4.d) r120);
        r73 = r73 + 1;
        goto L162
    L164:
        r210.addAll(r312);
        goto L165
    L166:
        B5.c r121 = ((n0) r10).f1297a.r();
        if (r121 == null) goto L169;
        D0.Q r1110 = (D0.Q) r11;
        r1110.getClass();
        r121.invoke(new D0.P(r1110));
    L169:
        return r9;
    L170:
        D0.N r1013 = (D0.N) r10;
        d0 r123 = r1013.a().f1244s;
        if (r123 == null) goto L174;
        B0.N r124 = r123.f1174n;
        if (r124 == null) goto L174;
    L175:
        D0.L r1111 = (D0.L) r11;
        B5.c r211 = r1111.f1121F;
        if (r211 != null) goto L178;
        d0 r212 = r1013.a();
        long r313 = r1111.f1122G;
        float r55 = r1111.f1123H;
        r124.getClass();
        B0.N.a(r124, r212);
        r212.a0(Y0.h.c(r313, r212.f427e), r55, null);
    L179:
        return r9;
    L178:
        d0 r314 = r1013.a();
        long r411 = r1111.f1122G;
        float r69 = r1111.f1123H;
        r124.getClass();
        B0.N.a(r124, r314);
        r314.a0(Y0.h.c(r411, r314.f427e), r69, r211);
    L174:
        r124 = ((E0.B) D0.I.a(r1013.f1146a)).getPlacementScope();
        goto L175
    L180:
        Y r213 = ((D0.F) r10).f1052B;
        if ((((AbstractC1005p) r213.f1205f).f11171d & 8) == 0) goto L218;
        AbstractC1005p r214 = (r0) r213.f1204e;
    L183:
        if (r214 == null) goto L218;
        if ((r214.f11170c & 8) == 0) goto L217;
        AbstractC0132n r315 = r214;
        ?? r56 = 0;
    L187:
        if (r315 == 0) goto L217;
        if ((r315 instanceof q0) == true) goto L190;
        if ((r315.f11170c & 8) == 0) goto L216;
        if ((r315 instanceof AbstractC0132n) == false) goto L216;
        AbstractC1005p r74 = r315.f1296t;
        int r1014 = 0;
        r315 = r315;
        r56 = r56;
    L202:
        if (r74 == null) goto L214;
        if ((r74.f11170c & 8) == 0) goto L213;
        r1014 = r1014 + 1;
        r56 = r56;
        if (r1014 != 1) goto L208;
        r315 = r74;
        goto L213
    L208:
        if (r56 != 0) goto L210;
        r56 = new U.d(new AbstractC1005p[16]);
    L210:
        if (r315 == 0) goto L212;
        r56.b(r315);
        r315 = 0;
    L212:
        r56.b(r74);
    L213:
        r74 = r74.f11173f;
        r315 = r315;
        r56 = r56;
        goto L202
    L214:
        if (r1014 == 1) goto L187;
    L216:
        r315 = AbstractC0124f.f(r56);
        goto L187
    L190:
        q0 r316 = (q0) r315;
        kotlin.jvm.internal.x r1015 = (kotlin.jvm.internal.x) r11;
        if (r316.T() == false) goto L194;
        K0.j r75 = new K0.j();
        r1015.f12981a = r75;
        r75.f3368c = true;
    L194:
        if (r316.V() == false) goto L196;
        ((K0.j) r1015.f12981a).f3367b = true;
    L196:
        r316.X((K0.j) r1015.f12981a);
    L217:
        r214 = r214.f11172e;
    L218:
        return r9;
    L219:
        C1244d r1016 = (C1244d) r10;
        if (r1016 != null) goto L228;
        d0 r1112 = (d0) r11;
        if (r1112.D0().f11180r == true) goto L225;
        r1112 = null;
    L225:
        if (r1112 != null) goto L257;
        return null;
    L257:
        return K2.h.c(0, I2.b.V(r1112.f425c));
    L228:
        return r1016;
    L229:
        x r125 = (x) ((S.C) r10).getValue();
        C0102d r1113 = (C0102d) r11;
        return new A(r1113, r125, new B.K((H5.g) ((B.v) r1113.f754c.g).getValue(), r125));
    L153:
        return Boolean.valueOf(E0.B.g((E0.B) r10, (KeyEvent) r11));
    }
}
