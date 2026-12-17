package D4;

import B.J;
import B3.AbstractC0083h;
import C.C0109k;
import C.C0110l;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraAnimationHint;
import com.mapbox.maps.CameraAnimationHintStage;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.threading.AnimationThreadController;
import com.mapbox.maps.util.CameraOptionsUtils;
import d4.AbstractC0984a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.y;
import o5.C1514n;
import p5.AbstractC1545k;
import p5.AbstractC1546l;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class m implements a, C4.i {

    /* renamed from: D, reason: collision with root package name */
    public static final /* synthetic */ I5.j[] f1622D = null;

    /* renamed from: A, reason: collision with root package name */
    public final J f1623A;

    /* renamed from: B, reason: collision with root package name */
    public s f1624B;

    /* renamed from: C, reason: collision with root package name */
    public final f f1625C;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f1626a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f1627b;

    /* renamed from: c, reason: collision with root package name */
    public t f1628c;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f1629d;

    /* renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArraySet f1630e;

    /* renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet f1631f;

    /* renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArraySet f1632l;

    /* renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArraySet f1633m;

    /* renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArraySet f1634n;

    /* renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArraySet f1635o;

    /* renamed from: p, reason: collision with root package name */
    public final List f1636p;

    /* renamed from: q, reason: collision with root package name */
    public final j f1637q;

    /* renamed from: r, reason: collision with root package name */
    public final j f1638r;

    /* renamed from: s, reason: collision with root package name */
    public final j f1639s;

    /* renamed from: t, reason: collision with root package name */
    public final j f1640t;

    /* renamed from: u, reason: collision with root package name */
    public final j f1641u;

    /* renamed from: v, reason: collision with root package name */
    public final j f1642v;

    /* renamed from: w, reason: collision with root package name */
    public final CameraOptions.Builder f1643w;

    /* renamed from: x, reason: collision with root package name */
    public C4.k f1644x;

    /* renamed from: y, reason: collision with root package name */
    public MapboxMap f1645y;

    /* renamed from: z, reason: collision with root package name */
    public MapboxMap f1646z;

    static {
        kotlin.jvm.internal.n r02 = new kotlin.jvm.internal.n(m.class, "center", "getCenter()Lcom/mapbox/geojson/Point;", 0);
        y.f12982a.getClass();
        f1622D = new I5.j[]{r02, new kotlin.jvm.internal.n(m.class, "zoom", "getZoom()Ljava/lang/Double;", 0), new kotlin.jvm.internal.n(m.class, "padding", "getPadding()Lcom/mapbox/maps/EdgeInsets;", 0), new kotlin.jvm.internal.n(m.class, "anchor", "getAnchor()Lcom/mapbox/maps/ScreenCoordinate;", 0), new kotlin.jvm.internal.n(m.class, "bearing", "getBearing()Ljava/lang/Double;", 0), new kotlin.jvm.internal.n(m.class, "pitch", "getPitch()Ljava/lang/Double;", 0)};
    }

    public m() {
        this.f1626a = new HashSet();
        this.f1627b = new LinkedHashSet();
        this.f1629d = new CopyOnWriteArraySet();
        this.f1630e = new CopyOnWriteArraySet();
        this.f1631f = new CopyOnWriteArraySet();
        this.f1632l = new CopyOnWriteArraySet();
        this.f1633m = new CopyOnWriteArraySet();
        this.f1634n = new CopyOnWriteArraySet();
        this.f1635o = new CopyOnWriteArraySet();
        this.f1636p = AbstractC1546l.e0(new Float[]{Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(0.75f), Float.valueOf(1.0f)});
        this.f1637q = new j(this, 0);
        this.f1638r = new j(this, 1);
        this.f1639s = new j(this, 2);
        this.f1640t = new j(this, 3);
        this.f1641u = new j(this, 4);
        this.f1642v = new j(this, 5);
        this.f1643w = new CameraOptions.Builder();
        this.f1623A = new J(this, 11);
        this.f1625C = new f(this, 0);
    }

    public final void a(List r6) {
        Iterator r02 = new HashSet(this.f1626a).iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        E4.d r12 = (E4.d) r02.next();
        if (AbstractC1545k.q0(r6, r12.f2204b) == true) goto L4;
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new d(r12, 0));
        goto L4
    L8:
        t r03 = this.f1628c;
        if (r03 == null) goto L11;
        String r04 = r03.f1683a;
    L13:
        if (AbstractC1545k.q0(r6, r04) == true) goto L23;
        t r62 = this.f1628c;
        if (r62 == null) goto L24;
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new e(r62, 0));
        return;
    L24:
        return;
    L23:
        return;
    L11:
        r04 = null;
        goto L13
    }

    @Override // C4.i
    public final void b(Point r32, EdgeInsets r42, double r52, double r7, double r9) {
        Double r92 = Double.valueOf(r9);
        I5.j[] r10 = f1622D;
        I5.j r02 = r10[4];
        this.f1641u.setValue(this, r02, r92);
        I5.j r93 = r10[0];
        this.f1637q.setValue(this, r93, r32);
        I5.j r33 = r10[2];
        this.f1639s.setValue(this, r33, r42);
        Double r34 = Double.valueOf(r7);
        I5.j r43 = r10[5];
        this.f1642v.setValue(this, r43, r34);
        Double r35 = Double.valueOf(r52);
        I5.j r44 = r10[1];
        this.f1638r.setValue(this, r44, r35);
    }

    public final Cancelable d(CameraOptions r12, u r13, AnimatorListenerAdapter r14) {
        kotlin.jvm.internal.l.g(r12, "cameraOptions");
        if (CameraOptionsUtils.isEmpty(r12) == false) goto L6;
        MapboxLogger.logW("Mbgl-CameraManager", "No-op easeTo camera high-level animation as CameraOptions.isEmpty == true.");
        return new c(0);
    L6:
        s r22 = this.f1624B;
        if (r22 == null) goto L32;
        N1.a r42 = s.f1678d;
        ArrayList r43 = new ArrayList();
        CameraState r23 = r22.f1682c.getCameraState();
        Point r52 = r12.getCenter();
        HashMap r6 = s.f1679e;
        if (r52 == null) goto L11;
        Object[] r53 = Arrays.copyOf(new Point[]{r52}, 1);
        kotlin.jvm.internal.l.g(r53, "targets");
        Point r8 = r23.getCenter();
        kotlin.jvm.internal.l.f(r8, "currentCameraState.center");
        n r9 = new n(Arrays.copyOf(r53, r53.length), r8, null);
        B5.c r54 = (B5.c) r6.get(o.f1650a);
        EdgeInsets r10 = E4.l.f2227a;
        r43.add(new E4.f(E4.k.f2224d, r9, r54));
    L11:
        ScreenCoordinate r55 = r12.getAnchor();
        if (r55 == null) goto L14;
        Object[] r82 = Arrays.copyOf(new ScreenCoordinate[]{r55}, 1);
        kotlin.jvm.internal.l.g(r82, "targets");
        r43.add(new E4.a(new n(Arrays.copyOf(r82, r82.length), r55, null), (B5.c) r6.get(o.f1654e)));
    L14:
        Double r56 = r12.getBearing();
        if (r56 == null) goto L17;
        Object[] r57 = Arrays.copyOf(new Double[]{r56}, 1);
        kotlin.jvm.internal.l.g(r57, "targets");
        r43.add(new E4.e(new n(Arrays.copyOf(r57, r57.length), Double.valueOf(r23.getBearing()), null), (B5.c) r6.get(o.f1652c)));
    L17:
        EdgeInsets r58 = r12.getPadding();
        if (r58 == null) goto L20;
        Object[] r59 = Arrays.copyOf(new EdgeInsets[]{r58}, 1);
        kotlin.jvm.internal.l.g(r59, "targets");
        EdgeInsets r83 = r23.getPadding();
        kotlin.jvm.internal.l.f(r83, "currentCameraState.padding");
        r43.add(new E4.g(new n(Arrays.copyOf(r59, r59.length), r83, null), (B5.c) r6.get(o.f1655f)));
    L20:
        Double r510 = r12.getPitch();
        if (r510 == null) goto L23;
        Object[] r511 = Arrays.copyOf(new Double[]{r510}, 1);
        kotlin.jvm.internal.l.g(r511, "targets");
        r43.add(new E4.h(new n(Arrays.copyOf(r511, r511.length), Double.valueOf(r23.getPitch()), null), (B5.c) r6.get(o.f1653d)));
    L23:
        Double r122 = r12.getZoom();
        if (r122 == null) goto L26;
        Object[] r123 = Arrays.copyOf(new Double[]{r122}, 1);
        kotlin.jvm.internal.l.g(r123, "targets");
        r43.add(new E4.j(new n(Arrays.copyOf(r123, r123.length), Double.valueOf(r23.getZoom()), null), (B5.c) r6.get(o.f1651b)));
    L26:
        ArrayList r124 = new ArrayList(AbstractC1547m.i0(r43));
        Iterator r02 = r43.iterator();
    L28:
        if (r02.hasNext() == false) goto L30;
        ValueAnimator r24 = (ValueAnimator) r02.next();
        kotlin.jvm.internal.l.e(r24, "null cannot be cast to non-null type com.mapbox.maps.plugin.animation.animator.CameraAnimator<*>");
        r124.add((E4.d) r24);
        goto L28
    L30:
        Object[] r125 = r124.toArray(new E4.d[0]);
        kotlin.jvm.internal.l.e(r125, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return k((E4.d[]) r125, r13, r14);
    L32:
        kotlin.jvm.internal.l.l("cameraAnimationsFactory");
        throw null;
    }

    @Override // C4.l
    public final void e(C4.k r22) {
        this.f1644x = r22;
        this.f1645y = r22.f995b;
        this.f1646z = r22.f997d;
        C4.k r02 = this.f1644x;
        if (r02 == null) goto L6;
        this.f1624B = new s(r02);
        return;
    L6:
        kotlin.jvm.internal.l.l("mapDelegateProvider");
        throw null;
    }

    @Override // C4.l
    public final void g() {
        HashSet r02 = this.f1626a;
        Object[] r12 = r02.toArray(new E4.d[0]);
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        E4.d[] r13 = (E4.d[]) r12;
        ValueAnimator[] r14 = (ValueAnimator[]) Arrays.copyOf(r13, r13.length);
        kotlin.jvm.internal.l.g(r14, "cameraAnimators");
        AnimationThreadController r22 = AnimationThreadController.INSTANCE;
        r22.postOnMainThread(new l(r14, this, true));
        t r15 = this.f1628c;
        if (r15 == null) goto L5;
        r22.postOnAnimatorThread(new e(r15, 0));
    L5:
        this.f1629d.clear();
        this.f1630e.clear();
        this.f1633m.clear();
        this.f1634n.clear();
        this.f1632l.clear();
        this.f1631f.clear();
        this.f1635o.clear();
        r02.clear();
    }

    public final ScreenCoordinate h() {
        I5.j r02 = f1622D[3];
        return (ScreenCoordinate) this.f1640t.getValue(this, r02);
    }

    public final void i(ValueAnimator... r9) {
        if (r9.length != 0) goto L6;
        MapboxLogger.logW("Mbgl-CameraManager", "No-op playAnimatorsTogether() as no animators are passed");
        return;
    L6:
        ArrayList r02 = new ArrayList();
        int r22 = r9.length;
        int r42 = 0;
    L7:
        if (r42 >= r22) goto L16;
        ValueAnimator r52 = r9[r42];
        if ((r52 instanceof E4.d) == false) goto L14;
        E4.d r6 = (E4.d) r52;
        r6.f2213p = true;
        if (r6.f2204b != null) goto L13;
        r6.f2204b = "Maps-CameraInternal";
    L13:
        r02.add(r52);
    L15:
        r42 = r42 + 1;
        goto L7
    L14:
        MapboxLogger.logE("Mbgl-CameraManager", "All animators must be CameraAnimator's to be played together!");
        goto L15
    L16:
        Object[] r92 = r02.toArray(new E4.d[0]);
        kotlin.jvm.internal.l.e(r92, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        E4.d[] r93 = (E4.d[]) r92;
        ValueAnimator[] r94 = (ValueAnimator[]) Arrays.copyOf(r93, r93.length);
        kotlin.jvm.internal.l.g(r94, "cameraAnimators");
        AnimationThreadController r23 = AnimationThreadController.INSTANCE;
        r23.postOnMainThread(new C0110l(5, r94, this));
        AnimatorSet r95 = new AnimatorSet();
        Object[] r03 = r02.toArray(new E4.d[0]);
        kotlin.jvm.internal.l.e(r03, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        E4.d[] r04 = (E4.d[]) r03;
        r95.playTogether((Animator[]) Arrays.copyOf(r04, r04.length));
        r23.postOnAnimatorThread(new J(r95, 12));
    }

    public final void j(ScreenCoordinate r32) {
        I5.j r02 = f1622D[3];
        this.f1640t.setValue(this, r02, r32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.mapbox.geojson.Point, com.mapbox.maps.EdgeInsets, com.mapbox.maps.ScreenCoordinate, java.lang.Double] */
    /* JADX WARN: Type inference failed for: r8v5 */
    public final Cancelable k(E4.d[] r20, u r21, AnimatorListenerAdapter r22) {
        if (r20.length != 0) goto L6;
        MapboxLogger.logW("Mbgl-CameraManager", "No-op camera high-level animation as CameraOptions are empty.");
        return new c(0);
    L6:
        int r32 = r20.length;
        int r52 = 0;
    L7:
        String r6 = r21.f1685a;
        if (r52 >= r32) goto L10;
        E4.d r7 = r20[r52];
        r7.f2213p = true;
        r7.f2204b = r6;
        r52 = r52 + 1;
        goto L7
    L10:
        t r33 = this.f1628c;
        if (r33 == null) goto L13;
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new e(r33, 0));
    L13:
        ValueAnimator[] r34 = (ValueAnimator[]) Arrays.copyOf(r20, r20.length);
        kotlin.jvm.internal.l.g(r34, "cameraAnimators");
        AnimationThreadController r53 = AnimationThreadController.INSTANCE;
        r53.postOnMainThread(new C0110l(5, r34, this));
        AnimatorSet r35 = new AnimatorSet();
        r35.setDuration(r21.f1686b.longValue());
        TimeInterpolator r23 = r21.f1687c;
        if (r23 == null) goto L16;
        r35.setInterpolator(r23);
    L16:
        r53.postOnAnimatorThread(new C0109k(r35, this, r22, 5));
        r35.playTogether((Animator[]) Arrays.copyOf(r20, r20.length));
        List r02 = this.f1636p;
        kotlin.jvm.internal.l.g(r02, "fractions");
        ArrayList<Animator> r24 = r35.getChildAnimations();
        kotlin.jvm.internal.l.f(r24, "childAnimations");
        ArrayList r54 = new ArrayList();
        Iterator<T> r25 = r24.iterator();
    L18:
        if (r25.hasNext() == false) goto L22;
        Object r72 = r25.next();
        if ((r72 instanceof E4.d) == false) goto L18;
        r54.add(r72);
        goto L18
    L22:
        ?? r8 = 0;
        if (r54.size() == r35.getChildAnimations().size()) goto L26;
        MapboxLogger.logW("Mbgl-CameraManager", "Incompatible animators: all should be instances of CameraAnimator");
    L25:
        String r17 = r6;
        CameraAnimationHint r03 = null;
    L87:
        if (r03 == null) goto L93;
        MapboxMap r26 = this.f1646z;
        if (r26 == null) goto L91;
        r26.setCameraAnimationHint(r03);
        goto L93
    L91:
        kotlin.jvm.internal.l.l("mapTransformDelegate");
        throw null;
    L93:
        t r04 = new t(r17, r35);
        this.f1628c = r04;
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new e(r04, 1));
        return r04;
    L26:
        long r11 = 0;
        if (r35.getStartDelay() == 0) goto L30;
        MapboxLogger.logW("Mbgl-CameraManager", "AnimatorSets with non-zero startDelay are not supported.");
        goto L25
    L30:
        if (r35.getChildAnimations().isEmpty() == false) goto L33;
        MapboxLogger.logW("Mbgl-CameraManager", "AnimatorSet has no child animations.");
        goto L25
    L33:
        if (r35.getDuration() < 0) goto L35;
        long r9 = r35.getDuration();
    L52:
        if (r54.isEmpty() == true) goto L25;
        if (r9 == 0) goto L25;
        if (r9 != (-1)) goto L60;
    L67:
        r17 = r6;
        MapboxLogger.logW("Mbgl-CameraManager", "Animators with infinite duration are not supported. Please use finite duration for all animators.");
        r03 = null;
        goto L87
    L60:
        if (r54.isEmpty() == true) goto L68;
        Iterator r27 = r54.iterator();
    L64:
        if (r27.hasNext() == false) goto L68;
        if (((E4.d) r27.next()).getDuration() != (-1)) goto L64;
    L68:
        CameraOptions.Builder r28 = new CameraOptions.Builder();
        ArrayList r73 = new ArrayList(AbstractC1547m.i0(r02));
        Iterator r13 = r02.iterator();
    L70:
        if (r13.hasNext() == false) goto L85;
        float r14 = ((Number) r13.next()).floatValue();
        r28.center(r8);
        r28.padding(r8);
        r28.anchor(r8);
        r28.zoom(r8);
        r28.bearing(r8);
        r28.pitch(r8);
        ArrayList r15 = new ArrayList(AbstractC1547m.i0(r54));
        Iterator r16 = r54.iterator();
    L73:
        if (r16.hasNext() == false) goto L84;
        E4.d r82 = (E4.d) r16.next();
        ArrayList r212 = r54;
        String r172 = r6;
        long r55 = r82.getDuration();     // Catch: UnsupportedOperationException -> L81
        if (r55 > r11) goto L78;
        float r112 = 1.0f;
    L79:
        v0.c.Z(r82, r82.n(r112), r28);     // Catch: UnsupportedOperationException -> L81
    L83:
        r15.add(C1514n.f14137a);
        r54 = r212;
        r6 = r172;
        r11 = 0;
        goto L73
    L78:
        r112 = AbstractC0984a.v(((r9 * r14) - r82.getStartDelay()) / r55, 0.0f, 1.0f);     // Catch: UnsupportedOperationException -> L81
    L81:
        e = move-exception;
        MapboxLogger.logW("Mbgl-CameraManager", "Unable to calculate animated value ahead of time for " + r82.o().name() + ": " + e.getMessage());
        goto L83
    L84:
        r73.add(new CameraAnimationHintStage.Builder().camera(r28.build()).progress((long) (r9 * r14)).build());
        r54 = r54;
        r6 = r6;
        r8 = 0;
        r11 = 0;
        goto L70
    L85:
        r17 = r6;
        r03 = new CameraAnimationHint.Builder().stages(r73).build();
        goto L87
    L35:
        Iterator r29 = r54.iterator();
        if (r29.hasNext() == false) goto L96;
        E4.d r74 = (E4.d) r29.next();
        if (Build.VERSION.SDK_INT < 24) goto L40;
        long r132 = AbstractC0083h.d(r74);
    L42:
        if (r29.hasNext() == false) goto L50;
        E4.d r75 = (E4.d) r29.next();
        if (Build.VERSION.SDK_INT < 24) goto L46;
        long r152 = AbstractC0083h.d(r75);
    L48:
        if (r132 >= r152) goto L42;
        r132 = r152;
        goto L42
    L46:
        r152 = r75.getStartDelay() + r75.getDuration();
        goto L48
    L50:
        r9 = r132;
        goto L52
    L40:
        r132 = r74.getDuration() + r74.getStartDelay();
        goto L42
    L96:
        throw new NoSuchElementException();
    }

    @Override // C4.l
    public final void initialize() {
    }
}
