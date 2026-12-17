package N4;

import B.C0045n;
import B3.RunnableC0079d;
import D0.Y;
import D4.u;
import I.v;
import S0.r;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Point;
import com.mapbox.maps.ClickInteraction;
import com.mapbox.maps.DragInteraction;
import com.mapbox.maps.LongClickInteraction;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.Style;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.StylePropertyValueKind;
import com.mapbox.maps.threading.AnimationThreadController;
import com.mapbox.maps.util.CoreGesturesHandler;
import com.neartrack.familygps.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import l4.C1304c;
import l4.C1307f;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class o implements c, C4.o {

    /* renamed from: a0, reason: collision with root package name */
    public static final u f4249a0 = null;

    /* renamed from: A, reason: collision with root package name */
    public ScreenCoordinate f4250A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f4251B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f4252C;

    /* renamed from: D, reason: collision with root package name */
    public float f4253D;

    /* renamed from: E, reason: collision with root package name */
    public float f4254E;

    /* renamed from: F, reason: collision with root package name */
    public float f4255F;

    /* renamed from: G, reason: collision with root package name */
    public double f4256G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f4257H;

    /* renamed from: I, reason: collision with root package name */
    public float f4258I;

    /* renamed from: J, reason: collision with root package name */
    public double f4259J;

    /* renamed from: K, reason: collision with root package name */
    public double f4260K;
    public ScreenCoordinate L;
    public float M;
    public float N;

    /* renamed from: O, reason: collision with root package name */
    public float f4261O;

    /* renamed from: P, reason: collision with root package name */
    public double f4262P;

    /* renamed from: Q, reason: collision with root package name */
    public float f4263Q;

    /* renamed from: R, reason: collision with root package name */
    public ScreenCoordinate f4264R;

    /* renamed from: S, reason: collision with root package name */
    public ValueAnimator[] f4265S;

    /* renamed from: T, reason: collision with root package name */
    public ValueAnimator[] f4266T;

    /* renamed from: U, reason: collision with root package name */
    public final ArrayList f4267U;

    /* renamed from: V, reason: collision with root package name */
    public final N1.a f4268V;

    /* renamed from: W, reason: collision with root package name */
    public CoreGesturesHandler f4269W;

    /* renamed from: X, reason: collision with root package name */
    public final Handler f4270X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f4271Y;

    /* renamed from: Z, reason: collision with root package name */
    public O4.b f4272Z;

    /* renamed from: a, reason: collision with root package name */
    public final Context f4273a;

    /* renamed from: b, reason: collision with root package name */
    public float f4274b;

    /* renamed from: c, reason: collision with root package name */
    public Y f4275c;

    /* renamed from: d, reason: collision with root package name */
    public e f4276d;

    /* renamed from: e, reason: collision with root package name */
    public v f4277e;

    /* renamed from: f, reason: collision with root package name */
    public MapboxStyleManager f4278f;

    /* renamed from: l, reason: collision with root package name */
    public final LinkedHashSet f4279l;

    /* renamed from: m, reason: collision with root package name */
    public MapboxMap f4280m;

    /* renamed from: n, reason: collision with root package name */
    public MapboxMap f4281n;

    /* renamed from: o, reason: collision with root package name */
    public MapboxMap f4282o;

    /* renamed from: p, reason: collision with root package name */
    public D4.a f4283p;

    /* renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArraySet f4284q;

    /* renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArraySet f4285r;

    /* renamed from: s, reason: collision with root package name */
    public final CopyOnWriteArraySet f4286s;

    /* renamed from: t, reason: collision with root package name */
    public final CopyOnWriteArraySet f4287t;

    /* renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArraySet f4288u;

    /* renamed from: v, reason: collision with root package name */
    public final CopyOnWriteArraySet f4289v;

    /* renamed from: w, reason: collision with root package name */
    public final CopyOnWriteArraySet f4290w;

    /* renamed from: x, reason: collision with root package name */
    public final CopyOnWriteArraySet f4291x;

    /* renamed from: y, reason: collision with root package name */
    public ScreenCoordinate f4292y;

    /* renamed from: z, reason: collision with root package name */
    public ScreenCoordinate f4293z;

    static {
        f4249a0 = new u("Maps-Gestures", 0L, null);
    }

    public o(Context r42, float r52) {
        this.f4274b = 1.0f;
        this.f4279l = new LinkedHashSet();
        this.f4284q = new CopyOnWriteArraySet();
        this.f4285r = new CopyOnWriteArraySet();
        this.f4286s = new CopyOnWriteArraySet();
        this.f4287t = new CopyOnWriteArraySet();
        this.f4288u = new CopyOnWriteArraySet();
        this.f4289v = new CopyOnWriteArraySet();
        this.f4290w = new CopyOnWriteArraySet();
        this.f4291x = new CopyOnWriteArraySet();
        ScreenCoordinate r02 = new ScreenCoordinate(0.0d, 0.0d);
        this.f4292y = r02;
        this.f4293z = r02;
        this.f4250A = r02;
        this.f4251B = true;
        this.f4267U = new ArrayList();
        this.f4268V = new N1.a();
        this.f4273a = r42;
        this.f4274b = r52;
        TypedArray r43 = r42.obtainStyledAttributes(null, p.f4294a, 0, 0);
        kotlin.jvm.internal.l.f(r43, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        C0045n r53 = new C0045n(r43, 20);     // Catch: Throwable -> L6
        O4.a r03 = new O4.a();     // Catch: Throwable -> L6
        r53.invoke(r03);     // Catch: Throwable -> L6
        O4.b r54 = r03.a();     // Catch: Throwable -> L6
        r43.recycle();
        this.f4272Z = r54;
        this.f4270X = new Handler(Looper.getMainLooper());
        return;
    L6:
        th = move-exception;
        r43.recycle();
        throw th;
    }

    @Override // C4.o
    public final void a(Style r12) {
        this.f4278f = r12;
    }

    @Override // C4.a
    public final void d(Context r32, AttributeSet r42, float r52) {
        kotlin.jvm.internal.l.g(r32, "context");
        Y r02 = new Y(r32);
        this.f4275c = r02;
        this.f4277e = new v(r02);
        this.f4274b = r52;
        TypedArray r33 = r32.obtainStyledAttributes(r42, p.f4294a, 0, 0);
        kotlin.jvm.internal.l.f(r33, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        C0045n r43 = new C0045n(r33, 20);     // Catch: Throwable -> L6
        O4.a r53 = new O4.a();     // Catch: Throwable -> L6
        r43.invoke(r53);     // Catch: Throwable -> L6
        O4.b r44 = r53.a();     // Catch: Throwable -> L6
        r33.recycle();
        this.f4272Z = r44;
        return;
    L6:
        th = move-exception;
        r33.recycle();
        throw th;
    }

    @Override // C4.l
    public final void e(C4.k r42) {
        C4.j r12 = new C4.j(new n(this, 0), 0);
        r42.f994a.getStyle(r12);
        this.f4280m = r42.f997d;
        this.f4281n = r42.f995b;
        MapboxMap r13 = r42.f1001i;
        kotlin.jvm.internal.l.g(r13, "<set-?>");
        this.f4282o = r13;
        D4.a r43 = (D4.a) r42.f999f.getPlugin("MAPBOX_CAMERA_PLUGIN_ID");
        if (r43 == null) goto L15;
        this.f4283p = r43;
        d r02 = new d(this);
        ((D4.m) r43).f1631f.add(r02);
        MapboxMap r03 = this.f4280m;
        if (r03 == null) goto L12;
        MapboxMap r22 = this.f4281n;
        if (r22 == null) goto L10;
        this.f4269W = new CoreGesturesHandler(r03, r22);
        return;
    L10:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L12:
        kotlin.jvm.internal.l.l("mapTransformDelegate");
        throw null;
    L15:
        throw new C4.b("Can't look up an instance of plugin, is it available on the clazz path and loaded through the map?");
    }

    @Override // C4.l
    public final void g() {
        this.f4278f = null;
        LinkedHashSet r12 = this.f4279l;
        Iterator r22 = r12.iterator();
    L4:
        if (r22.hasNext() == false) goto L6;
        ((Cancelable) r22.next()).cancel();
        goto L4
    L6:
        r12.clear();
        this.f4284q.clear();
        this.f4270X.removeCallbacksAndMessages(null);
    }

    public final void h() {
        O4.b r02 = this.f4272Z;
        if (r02.f4612c == false) goto L12;
        Y r12 = this.f4275c;
        if (r12 != null) goto L7;
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L7:
        if (((C1304c) r12.f1207i).f13151q == false) goto L12;
        return;
    L12:
        if (r02.f4611b == false) goto L14;
    L17:
        Y r13 = this.f4275c;
        if (r13 != null) goto L20;
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L20:
        if (((l4.p) r13.f1204e).f13151q == false) goto L22;
        return;
    L22:
        if (r02.f4610a == false) goto L31;
        Y r14 = this.f4275c;
        if (r14 != null) goto L26;
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L26:
        if (((l4.i) r14.f1205f).f13151q == false) goto L31;
        return;
    L31:
        if (r02.f4614e == false) goto L39;
        Y r03 = this.f4275c;
        if (r03 != null) goto L35;
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L35:
        if (((l4.j) r03.g).f13151q == false) goto L39;
        return;
    L39:
        D4.a r04 = this.f4283p;
        if (r04 == null) goto L42;
        D4.m r05 = (D4.m) r04;
        r05.a(AbstractC1545k.J0(this.f4284q));
        return;
    L42:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L14:
        if (r02.f4617m == true) goto L17;
        if (r02.f4616l == false) goto L22;
        goto L17
    }

    public final ValueAnimator[] i(double r8, double r10, ScreenCoordinate r12, long r13) {
        int r02 = 2;
        int r22 = 1;
        if (this.f4283p == null) goto L14;
        Object[] r102 = Arrays.copyOf(new Double[]{Double.valueOf(r10 + r8)}, 1);
        kotlin.jvm.internal.l.g(r102, "targets");
        D4.n r9 = new D4.n(Arrays.copyOf(r102, r102.length), Double.valueOf(r8), "Maps-Gestures");
        N1.a r103 = this.f4268V;
        E4.j r6 = new E4.j(r9, new l(r103, r13, 3));
        r6.addListener(new k(this, r02));
        CoreGesturesHandler r82 = this.f4269W;
        if (r82 == null) goto L12;
        r6.addListener(r82.getCoreGestureAnimatorHandler());
        if (this.f4283p == null) goto L10;
        Object[] r83 = Arrays.copyOf(new ScreenCoordinate[]{r12}, 1);
        kotlin.jvm.internal.l.g(r83, "targets");
        E4.a r104 = new E4.a(new D4.n(Arrays.copyOf(r83, r83.length), r12, "Maps-Gestures"), new l(r103, r13, 2));
        r104.addListener(new k(this, r22));
        return new ValueAnimator[]{r6, r104};
    L10:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L12:
        kotlin.jvm.internal.l.l("coreGesturesHandler");
        throw null;
    L14:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    }

    @Override // C4.l
    public final void initialize() {
        int r02 = 2;
        int r12 = 1;
        int r22 = 3;
        Y r32 = this.f4275c;
        if (r32 == null) goto L18;
        HashSet r6 = new HashSet();
        r6.add(3);
        r6.add(1);
        HashSet r7 = new HashSet();
        r7.add(3);
        r7.add(2);
        HashSet r8 = new HashSet();
        r8.add(1);
        r8.add(6);
        List r62 = Arrays.asList(new Set[]{r6, r7, r8});
        ArrayList r72 = (ArrayList) r32.f1201b;
        r72.clear();
        r72.addAll(r62);
        ((l4.i) r32.f1205f).f13157v = 3.0f;
        ((l4.j) r32.g).f13161v = 45.0f;
        this.f4275c = r32;
        Context r63 = this.f4273a;
        i r33 = new i(this, r63.getResources().getDimension(R.dimen.mapbox_defaultScaleSpanSinceStartThreshold));
        this.f4276d = new e(this);
        this.f4253D = r63.getResources().getDimension(R.dimen.mapbox_minimum_scale_speed);
        this.f4254E = r63.getResources().getDimension(R.dimen.mapbox_minimum_angled_scale_speed);
        this.f4255F = r63.getResources().getDimension(R.dimen.mapbox_minimum_scale_velocity);
        this.f4256G = r63.getResources().getDimension(R.dimen.mapbox_density_constant) * 0.004d;
        g r73 = new g(this);
        this.M = r63.getResources().getDimension(R.dimen.mapbox_minimum_scale_span_when_rotating);
        this.N = r63.getResources().getDimension(R.dimen.mapbox_angular_velocity_multiplier);
        this.f4261O = r63.getResources().getDimension(R.dimen.mapbox_minimum_angular_velocity);
        this.f4262P = r63.getResources().getDimension(R.dimen.mapbox_density_constant) * 2.2000000000000003E-4d;
        this.f4263Q = r63.getResources().getDimension(R.dimen.mapbox_defaultScaleSpanSinceStartThreshold);
        f r64 = new f(this);
        h r82 = new h(this);
        j r9 = new j(this);
        Y r10 = this.f4275c;
        if (r10 == null) goto L16;
        ((l4.n) r10.f1203d).f13124h = r33;
        e r34 = this.f4276d;
        if (r34 == null) goto L14;
        ((C1304c) r10.f1207i).f13124h = r34;
        if (r10 == null) goto L12;
        ((l4.p) r10.f1204e).f13124h = r73;
        ((l4.i) r10.f1205f).f13124h = r64;
        ((l4.j) r10.g).f13124h = r82;
        ((C1307f) r10.f1206h).f13124h = r9;
        Cancelable r13 = k().addInteraction(ClickInteraction.Companion.map(new n(this, r12)));
        LinkedHashSet r35 = this.f4279l;
        r35.add(r13);
        r35.add(k().addInteraction(LongClickInteraction.Companion.map(new n(this, r02))));
        r35.add(k().addInteraction(DragInteraction.Companion.invoke(new n(this, r22), new n(this, 4), new n(this, 5))));
        return;
    L12:
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L14:
        kotlin.jvm.internal.l.l("moveGestureListener");
        throw null;
    L16:
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L18:
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    }

    public final void j() {
        if (this.f4271Y == false) goto L9;
        v r02 = this.f4277e;
        if (r02 == null) goto L7;
        r02.U(a.f4222a);
        this.f4271Y = false;
        return;
    L7:
        kotlin.jvm.internal.l.l("gestureState");
        throw null;
    }

    public final L4.c k() {
        MapboxMap r02 = this.f4282o;
        if (r02 == null) goto L5;
        return r02;
    L5:
        kotlin.jvm.internal.l.l("mapInteractionDelegate");
        throw null;
    }

    public final void l(boolean r10, ScreenCoordinate r11) {
        kotlin.jvm.internal.l.g(r11, "zoomFocalPoint");
        o(this.f4265S);
        Y r02 = this.f4275c;
        if (r02 == null) goto L18;
        kotlin.jvm.internal.l.f((l4.p) r02.f1204e, "gesturesManager.standardScaleGestureDetector");
        Iterator r03 = this.f4290w.iterator();
        if (r03.hasNext() == true) goto L17;
        MapboxMap r04 = this.f4281n;
        if (r04 == null) goto L14;
        double r22 = r04.getCameraState().getZoom();
        if (r10 == false) goto L11;
        int r102 = 1;
    L12:
        ValueAnimator[] r103 = i(r22, r102, r11, 300);
        this.f4265S = r103;
        n(r103);
        return;
    L11:
        r102 = -1;
        goto L12
    L14:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L17:
        throw r.o(r03);
    L18:
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    }

    public final boolean m(ScreenCoordinate r15) {
        MapboxStyleManager r02 = this.f4278f;
        if (r02 == null) goto L5;
        StylePropertyValue r03 = r02.getStyleProjectionProperty("name");
    L7:
        if (r03 != null) goto L10;
        return false;
    L10:
        if (r03.getKind() != StylePropertyValueKind.UNDEFINED) goto L12;
        String r04 = "MERCATOR";
    L14:
        if (r04.equals("MERCATOR") == true) goto L17;
        return false;
    L17:
        if (this.f4280m == null) goto L37;
        double r52 = 0.04d * r0.getSize().getHeight();
        double r32 = Math.min(10.0d, r52 / 2);
        double r7 = r15.getX();
        double r9 = 0.0d;
        if (Double.isNaN(r7) == false) goto L21;
        MapboxLogger.logE("Gestures", "isPointAboveHorizon: screen coordinate x is NaN.");
        r7 = 0.0d;
    L21:
        double r12 = r15.getY();
        if (Double.isNaN(r12) == false) goto L24;
        MapboxLogger.logE("Gestures", "isPointAboveHorizon: screen coordinate y is NaN.");
    L25:
        ScreenCoordinate r152 = new ScreenCoordinate(r7, r9 - r52);
        MapboxMap r05 = this.f4281n;
        if (r05 == null) goto L35;
        Point r06 = r05.coordinateForPixel(r152);
        MapboxMap r6 = this.f4281n;
        if (r6 != null) goto L30;
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L30:
        if (r6.pixelForCoordinate(r06).getY() < (r152.getY() + r32)) goto L39;
        return true;
    L39:
        return false;
    L35:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L24:
        r9 = r12;
        goto L25
    L37:
        kotlin.jvm.internal.l.l("mapTransformDelegate");
        throw null;
    L12:
        Object r07 = r03.getValue().getContents();
        kotlin.jvm.internal.l.e(r07, "null cannot be cast to non-null type kotlin.String");
        r04 = ((String) r07).toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(r04, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        goto L14
    L5:
        r03 = null;
        goto L7
    }

    public final void n(ValueAnimator[] r52) {
        int r02 = r52.length;
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L5;
        ValueAnimator r22 = r52[r12];
        this.f4267U.add(r22);
        r12 = r12 + 1;
        goto L3
    L5:
        Handler r53 = this.f4270X;
        r53.removeCallbacksAndMessages(null);
        r53.postDelayed(new RunnableC0079d(this, 8), 150);
    }

    public final void o(ValueAnimator[] r52) {
        if (r52 == null) goto L8;
        D4.a r02 = this.f4283p;
        if (r02 == null) goto L6;
        ValueAnimator[] r53 = (ValueAnimator[]) Arrays.copyOf(r52, r52.length);
        kotlin.jvm.internal.l.g(r53, "cameraAnimators");
        AnimationThreadController.INSTANCE.postOnMainThread(new D4.l(r53, (D4.m) r02, true));
        return;
    L6:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    }

    @Override // C4.n
    public final void onSizeChanged(int r42, int r52) {
        this.f4293z = new ScreenCoordinate(r42 / 2, r52 / 2);
        this.f4251B = true;
    }

    public o(Context r42, AttributeSet r52, float r6) {
        this.f4274b = 1.0f;
        this.f4279l = new LinkedHashSet();
        this.f4284q = new CopyOnWriteArraySet();
        this.f4285r = new CopyOnWriteArraySet();
        this.f4286s = new CopyOnWriteArraySet();
        this.f4287t = new CopyOnWriteArraySet();
        this.f4288u = new CopyOnWriteArraySet();
        this.f4289v = new CopyOnWriteArraySet();
        this.f4290w = new CopyOnWriteArraySet();
        this.f4291x = new CopyOnWriteArraySet();
        ScreenCoordinate r02 = new ScreenCoordinate(0.0d, 0.0d);
        this.f4292y = r02;
        this.f4293z = r02;
        this.f4250A = r02;
        this.f4251B = true;
        this.f4267U = new ArrayList();
        this.f4268V = new N1.a();
        this.f4273a = r42;
        this.f4274b = r6;
        TypedArray r43 = r42.obtainStyledAttributes(r52, p.f4294a, 0, 0);
        kotlin.jvm.internal.l.f(r43, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        C0045n r53 = new C0045n(r43, 20);     // Catch: Throwable -> L6
        O4.a r62 = new O4.a();     // Catch: Throwable -> L6
        r53.invoke(r62);     // Catch: Throwable -> L6
        O4.b r54 = r62.a();     // Catch: Throwable -> L6
        r43.recycle();
        this.f4272Z = r54;
        this.f4270X = new Handler(Looper.getMainLooper());
        return;
    L6:
        th = move-exception;
        r43.recycle();
        throw th;
    }
}
