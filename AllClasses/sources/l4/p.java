package l4;

import D0.Y;
import D4.u;
import I.v;
import S0.r;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.util.CoreGesturesHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class p extends h {

    /* renamed from: H, reason: collision with root package name */
    public static final HashSet f13171H = null;

    /* renamed from: A, reason: collision with root package name */
    public float f13172A;

    /* renamed from: B, reason: collision with root package name */
    public float f13173B;

    /* renamed from: C, reason: collision with root package name */
    public float f13174C;

    /* renamed from: D, reason: collision with root package name */
    public float f13175D;

    /* renamed from: E, reason: collision with root package name */
    public float f13176E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f13177F;

    /* renamed from: G, reason: collision with root package name */
    public float f13178G;

    /* renamed from: v, reason: collision with root package name */
    public final GestureDetector f13179v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f13180w;

    /* renamed from: x, reason: collision with root package name */
    public PointF f13181x;

    /* renamed from: y, reason: collision with root package name */
    public float f13182y;

    /* renamed from: z, reason: collision with root package name */
    public float f13183z;

    static {
        HashSet r02 = new HashSet();
        f13171H = r02;
        r02.add(1);
        r02.add(15);
    }

    public p(Context r22, Y r32) {
        super(r22, r32);
        this.f13179v = new GestureDetector(r22, new o(this));
    }

    @Override // l4.h, l4.AbstractC1306e, l4.AbstractC1302a
    public final boolean a(MotionEvent r52) {
        int r02 = r52.getActionMasked();
        if (this.f13180w == true) goto L5;
    L18:
        boolean r03 = super.a(r52);
        return this.f13179v.onTouchEvent(r52) | r03;
    L5:
        if (r02 != 5) goto L7;
    L13:
        boolean r04 = this.f13151q;
        if (r04 == false) goto L17;
        if (r04 == false) goto L18;
        this.f13152r = true;
        goto L18
    L17:
        this.f13180w = false;
        goto L18
    L7:
        if (r02 == 3) goto L13;
        if (this.f13151q == true) goto L18;
        if (r02 != 1) goto L18;
        this.f13180w = false;
        goto L18
    }

    @Override // l4.AbstractC1306e
    public final boolean c() {
        boolean r02 = false;
        boolean r22 = this.f13151q;
        ArrayList r32 = this.f13141l;
        if (r22 == false) goto L11;
        if (this.f13180w == false) goto L11;
        if (r32.size() <= 1) goto L11;
        i();
        return false;
    L11:
        if (this.f13180w == false) goto L13;
        PointF r23 = this.f13181x;
    L14:
        this.f13172A = 0.0f;
        this.f13173B = 0.0f;
        int r52 = 0;
    L16:
        if (r52 >= r32.size()) goto L18;
        this.f13172A = Math.abs(this.f13121d.getX(r52) - r23.x) + this.f13172A;
        this.f13173B = Math.abs(this.f13121d.getY(r52) - r23.y) + this.f13173B;
        r52 = r52 + 1;
        goto L16
    L18:
        float r24 = this.f13172A * 2.0f;
        this.f13172A = r24;
        float r6 = this.f13173B * 2.0f;
        this.f13173B = r6;
        if (this.f13180w == false) goto L21;
        this.f13183z = r6;
    L23:
        if (this.f13182y != 0.0f) goto L25;
        this.f13182y = this.f13183z;
    L25:
        this.f13175D = Math.abs(this.f13182y - this.f13183z);
        if (this.f13180w == true) goto L28;
        float r25 = this.f13174C;
        if (r25 > 0.0f) goto L45;
    L39:
        float r62 = 1.0f;
    L46:
        this.f13178G = r62;
        if (r62 >= 1.0f) goto L49;
        boolean r26 = true;
    L50:
        this.f13177F = r26;
        if (this.f13151q == false) goto L125;
        if (this.f13183z <= 0.0f) goto L125;
        N4.g r27 = (N4.g) this.f13124h;
        r27.getClass();
        N4.o r28 = r27.f4232a;
        r28.getClass();
        ScreenCoordinate r33 = r28.f4272Z.f4619o;
        if (r33 == null) goto L58;
    L61:
        D4.a r42 = r28.f4283p;
        if (r42 == null) goto L122;
        r28.L = ((D4.m) r42).h();
        CoreGesturesHandler r43 = r28.f4269W;
        if (r43 == null) goto L120;
        r43.notifyCoreGestureStarted();
        boolean r44 = r28.f4257H;
        u r8 = N4.o.f4249a0;
        if (r44 == false) goto L79;
        double r9 = Math.abs(this.f13121d.getY() - r28.f4292y.getY());
        if (this.f13121d.getY() >= r28.f4292y.getY()) goto L70;
        r02 = true;
    L70:
        double r92 = (((r9 - 0.0d) / (r28.f4259J - 0.0d)) * 4.0d) + 0.0d;
        double r11 = r28.f4260K;
        if (r02 == false) goto L73;
        double r112 = r11 - r92;
    L74:
        double r113 = r112 * r28.f4272Z.f4625u;
        D4.a r03 = r28.f4283p;
        if (r03 == null) goto L77;
        CameraOptions r34 = new CameraOptions.Builder().zoom(Double.valueOf(r113)).anchor(r33).build();
        kotlin.jvm.internal.l.f(r34, "Builder()\n          .zoo…Point)\n          .build()");
        ((D4.m) r03).d(r34, r8, null);
    L107:
        D4.a r04 = r28.f4283p;
        if (r04 == null) goto L114;
        ((D4.m) r04).j(r28.L);
        Iterator r05 = r28.f4290w.iterator();
        if (r05.hasNext() == true) goto L113;
        r28.f4258I = Math.abs(this.f13183z - this.f13174C);
        r02 = true;
    L186:
        this.f13174C = this.f13183z;
        return r02;
    L113:
        throw r.o(r05);
    L114:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L77:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L73:
        r112 = r11 + r92;
        goto L74
    L79:
        double r93 = (Math.log(this.f13178G) / Math.log(1.5707963267948966d)) * 0.6499999761581421d;
        double r94 = r93 * r4.f4625u;
        if (r28.f4272Z.f4613d == true) goto L82;
        D4.a r06 = r28.f4283p;
        if (r06 == null) goto L118;
        CameraOptions.Builder r45 = new CameraOptions.Builder();
        MapboxMap r114 = r28.f4281n;
        if (r114 == null) goto L116;
        CameraOptions r35 = r45.zoom(Double.valueOf(r114.getCameraState().getZoom() + r94)).anchor(r33).build();
        kotlin.jvm.internal.l.f(r35, "Builder()\n            .z…int)\n            .build()");
        ((D4.m) r06).d(r35, r8, null);
        goto L107
    L116:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L118:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L82:
        if (r28.f4283p == null) goto L100;
        MapboxMap r46 = r28.f4281n;
        if (r46 == null) goto L98;
        Object[] r47 = Arrays.copyOf(new Double[]{Double.valueOf(r46.getCameraState().getZoom() + r94)}, 1);
        kotlin.jvm.internal.l.g(r47, "targets");
        MapboxMap r95 = r28.f4281n;
        if (r95 == null) goto L96;
        E4.j r63 = new E4.j(new D4.n(Arrays.copyOf(r47, r47.length), Double.valueOf(r95.getCameraState().getZoom()), "Maps-Gestures"), N4.m.f4245e);
        if (r28.f4283p == null) goto L94;
        Object[] r36 = Arrays.copyOf(new ScreenCoordinate[]{r33}, 1);
        kotlin.jvm.internal.l.g(r36, "targets");
        E4.a r82 = new E4.a(new D4.n(Arrays.copyOf(r36, r36.length), null, "Maps-Gestures"), N4.m.f4244d);
        D4.a r37 = r28.f4283p;
        if (r37 == null) goto L92;
        ((D4.m) r37).i(new ValueAnimator[]{r82, r63});
        goto L107
    L92:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L94:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L96:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L98:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L100:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L120:
        kotlin.jvm.internal.l.l("coreGesturesHandler");
        throw null;
    L122:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L58:
        if (r28.f4257H == false) goto L60;
        r33 = r28.f4292y;
        goto L61
    L60:
        PointF r38 = this.f13143n;
        r33 = new ScreenCoordinate(r38.x, r38.y);
    L125:
        if (this.f13180w == false) goto L127;
        int r29 = 15;
    L129:
        if (b(r29) == false) goto L186;
        if (this.f13175D < this.f13176E) goto L186;
        N4.g r210 = (N4.g) this.f13124h;
        r210.getClass();
        N4.o r211 = r210.f4232a;
        r211.getClass();
        if (r32.size() != 1) goto L135;
        boolean r39 = true;
    L136:
        r211.f4257H = r39;
        if (r39 == false) goto L147;
        if (r211.f4272Z.f4618n == false) goto L184;
        v r07 = r211.f4277e;
        if (r07 == null) goto L144;
        r07.V(N4.a.f4224c);
    L173:
        r211.f4259J = r211.f4273a.getResources().getDisplayMetrics().heightPixels;
        MapboxMap r08 = r211.f4281n;
        if (r08 == null) goto L180;
        r211.f4260K = r08.getCameraState().getZoom();
        r211.h();
        Iterator r09 = r211.f4290w.iterator();
        if (r09.hasNext() == true) goto L179;
        r211.f4258I = Math.abs(this.f13183z - this.f13174C);
        r02 = true;
        goto L184
    L179:
        throw r.o(r09);
    L180:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L144:
        kotlin.jvm.internal.l.l("gestureState");
        throw null;
    L184:
        if (r02 == false) goto L186;
        h();
        goto L186
    L147:
        if (r211.f4272Z.f4611b == false) goto L184;
        if (this.f13174C <= 0.0f) goto L184;
        float r48 = this.f13183z;
        double r83 = this.f13121d.getEventTime();
        double r10 = this.f13122e.getEventTime();
        if (r83 == r10) goto L184;
        double r310 = Math.abs(r48 - r3) / (r83 - r10);
        if (r310 < r211.f4253D) goto L184;
        Y r84 = r211.f4275c;
        if (r84 != null) goto L160;
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L160:
        if (((i) r84.f1205f).f13151q == true) goto L173;
        if (Math.abs(r8.f13159x) <= 0.4d) goto L167;
        if (r310 < r211.f4254E) goto L184;
    L167:
        if (r211.f4272Z.f4613d == true) goto L173;
        v r010 = r211.f4277e;
        if (r010 == null) goto L171;
        r010.V(N4.a.f4223b);
        goto L173
    L171:
        kotlin.jvm.internal.l.l("gestureState");
        throw null;
    L135:
        r39 = false;
        goto L136
    L127:
        r29 = 1;
        goto L129
    L49:
        r26 = false;
        goto L50
    L45:
        r62 = this.f13183z / r25;
        goto L46
    L28:
        if (this.f13121d.getY() >= this.f13181x.y) goto L32;
        if (this.f13183z >= this.f13174C) goto L32;
    L35:
        boolean r212 = true;
    L37:
        float r64 = Math.abs(1.0f - (this.f13183z / this.f13174C)) * 0.5f;
        if (this.f13174C <= 0.0f) goto L39;
        if (r212 == false) goto L42;
        r62 = r64 + 1.0f;
        goto L46
    L42:
        r62 = 1.0f - r64;
    L32:
        if (this.f13121d.getY() > this.f13181x.y) goto L34;
    L36:
        r212 = false;
        goto L37
    L34:
        if (this.f13183z <= this.f13174C) goto L36;
    L21:
        this.f13183z = (float) Math.hypot(r24, r6);
        goto L23
    L13:
        r23 = this.f13143n;
        goto L14
    }

    @Override // l4.AbstractC1306e
    public final int d() {
        if (this.f13151q == true) goto L5;
        return 1;
    L5:
        if (this.f13180w == true) goto L10;
        return 2;
    L10:
        return 1;
    }

    @Override // l4.AbstractC1306e
    public final boolean e() {
        if (super.e() == false) goto L5;
    L10:
        return true;
    L5:
        if (this.f13180w == false) goto L7;
    L9:
        return false;
    L7:
        if (this.f13141l.size() >= 2) goto L9;
        goto L9
    }

    @Override // l4.AbstractC1306e
    public final void g() {
        this.f13182y = 0.0f;
        this.f13175D = 0.0f;
        this.f13183z = 0.0f;
        this.f13174C = 0.0f;
        this.f13178G = 1.0f;
    }

    @Override // l4.h
    public final void i() {
        super.i();
        N4.g r02 = (N4.g) this.f13124h;
        float r12 = this.f13154t;
        float r22 = this.f13155u;
        r02.getClass();
        N4.o r03 = r02.f4232a;
        r03.getClass();
        v r32 = r03.f4277e;
        if (r32 != null) goto L5;
        kotlin.jvm.internal.l.l("gestureState");
        throw null;
    L5:
        if (r03.f4257H == false) goto L7;
        N4.a r52 = N4.a.f4224c;
    L8:
        r32.U(r52);
        Iterator r33 = r03.f4290w.iterator();
        if (r33.hasNext() == true) goto L42;
        float r23 = Math.abs(r22) + Math.abs(r12);
        if (r03.f4272Z.f4620p == true) goto L13;
    L39:
        this.f13180w = false;
        return;
    L13:
        if (r23 < r03.f4255F) goto L39;
        if ((r03.f4258I / r23) < r03.f4256G) goto L39;
        boolean r34 = this.f13177F;
        double r53 = 2.5d;
        double r13 = (r23 * 2.5d) * 1.0E-4d;
        if (2.5d <= r13) goto L21;
        r53 = r13;
    L21:
        if (0.0d < r53) goto L24;
        r53 = 0.0d;
    L24:
        if (r34 == false) goto L26;
        double r6 = -r53;
    L27:
        MapboxMap r14 = r03.f4281n;
        if (r14 == null) goto L37;
        double r42 = r14.getCameraState().getZoom();
        ScreenCoordinate r15 = r03.f4272Z.f4619o;
        if (r15 == null) goto L33;
    L31:
        ScreenCoordinate r8 = r15;
        ValueAnimator[] r16 = r03.i(r42, r6, r8, (long) ((Math.log((1 / Math.pow(2.718281828459045d, 2.0d)) + Math.abs(r6)) + 2) * 150.0d));
        r03.f4265S = r16;
        r03.n(r16);
        goto L39
    L33:
        if (r03.f4257H == false) goto L35;
        r15 = r03.f4292y;
        goto L31
    L35:
        PointF r17 = this.f13143n;
        r15 = new ScreenCoordinate(r17.x, r17.y);
        goto L31
    L37:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L26:
        r6 = r53;
        goto L27
    L42:
        throw r.o(r33);
    L7:
        r52 = N4.a.f4223b;
        goto L8
    }

    @Override // l4.h
    public final HashSet j() {
        return f13171H;
    }
}
