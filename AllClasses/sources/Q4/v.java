package Q4;

import B.K;
import B.O;
import B3.C0092q;
import S.P0;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.util.MathUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final S4.d f5937a;

    /* renamed from: b, reason: collision with root package name */
    public final C4.k f5938b;

    /* renamed from: c, reason: collision with root package name */
    public final O f5939c;

    /* renamed from: d, reason: collision with root package name */
    public final C0092q f5940d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f5941e;

    /* renamed from: f, reason: collision with root package name */
    public Point f5942f;
    public final u g;

    /* renamed from: h, reason: collision with root package name */
    public double f5943h;

    /* renamed from: i, reason: collision with root package name */
    public final u f5944i;
    public final D4.f j;

    /* renamed from: k, reason: collision with root package name */
    public double f5945k;

    /* renamed from: l, reason: collision with root package name */
    public final u f5946l;

    /* renamed from: m, reason: collision with root package name */
    public final t f5947m;

    public v(S4.d r22, WeakReference r32, C4.k r42, O r52, C0092q r6) {
        kotlin.jvm.internal.l.g(r32, "weakContext");
        kotlin.jvm.internal.l.g(r42, "delegateProvider");
        this.f5937a = r22;
        this.f5938b = r42;
        this.f5939c = r52;
        this.f5940d = r6;
        this.f5941e = true;
        this.g = new u(this, 2);
        this.f5943h = r42.f995b.getCameraState().getBearing();
        this.f5944i = new u(this, 1);
        this.j = new D4.f(this, 1);
        this.f5946l = new u(this, 0);
        C4.g r23 = r22.f6765r;
        if ((r23 instanceof C4.e) == false) goto L6;
        C4.e r24 = (C4.e) r23;
        kotlin.jvm.internal.l.g(r24, "puckOptions");
        t r43 = new C0092q(r24, r32);
    L8:
        this.f5947m = r43;
        return;
    L6:
        if ((r23 instanceof C4.f) == false) goto L11;
        C4.f r25 = (C4.f) r23;
        kotlin.jvm.internal.l.g(r25, "locationModelLayerOptions");
        r43 = new w(r25);
        goto L8
    L11:
        throw new I0.f();
    }

    public static void b(v r42, double[] r52, int r6) {
        if ((r6 & 4) == 0) goto L5;
        boolean r62 = false;
    L6:
        r42.getClass();
        kotlin.jvm.internal.l.g(r52, "bearings");
        S4.d r22 = r42.f5937a;
        C0092q r32 = r42.f5940d;
        if (r22.f6762o == false) goto L10;
        ((R4.f) r32.f649c).f6285l = true;
        r42.a(r52, null, r62);
        return;
    L10:
        if (((R4.f) r32.f649c).f6285l == false) goto L14;
        r42.a(new double[]{0.0d}, new u(r42, 3), r62);
        return;
    L14:
        return;
    L5:
        r62 = true;
        goto L6
    }

    public final void a(double[] r52, B5.c r6, boolean r7) {
        kotlin.jvm.internal.l.g(r52, "bearings");
        if (r7 == false) goto L5;
    L11:
        K r72 = new K(10, (byte) 0);
        double r02 = this.f5943h;
        int r22 = r72.f294b;
        r72.f294b = r22 + 1;
        ((double[]) r72.f296d)[r22] = r02;
        int r03 = r72.f294b;
        r72.f294b = r03 + 1;
        ((Object[]) r72.f295c)[r03] = r52;
        double[] r53 = r72.j();
        double[] r54 = Arrays.copyOf(r53, r53.length);
        C0092q r73 = this.f5940d;
        kotlin.jvm.internal.l.g(r54, "targets");
        Double[] r55 = AbstractC1544j.l0(MathUtils.INSTANCE.prepareOptimalBearingPath(r54));
        ((R4.f) r73.f649c).a(Arrays.copyOf(r55, r55.length), r6);
        return;
    L5:
        if (r52.length == 0) goto L10;
        if (Math.abs(r52[r52.length - 1] - this.f5943h) >= 1.0d) goto L11;
        return;
    L10:
        throw new NoSuchElementException("Array is empty.");
    }

    public final void c(Point[] r42) {
        kotlin.jvm.internal.l.g(r42, "points");
        if (this.f5937a.f6753a == true) goto L5;
    L7:
        Point r02 = this.f5942f;
        if (r02 == null) goto L11;
        P0 r12 = new P0(3);
        ArrayList r22 = r12.f6391b;
        r22.add(r02);
        r12.a(r42);
        Point[] r03 = (Point[]) r22.toArray(new Point[r22.size()]);
        if (r03 == null) goto L11;
    L12:
        Point[] r43 = (Point[]) Arrays.copyOf(r03, r03.length);
        C0092q r04 = this.f5940d;
        kotlin.jvm.internal.l.g(r43, "targets");
        Object[] r44 = Arrays.copyOf(r43, r43.length);
        ((R4.g) r04.f648b).a(r44, null);
        return;
    L11:
        P0 r05 = new P0(3);
        r05.a(r42);
        r05.a(r42);
        ArrayList r45 = r05.f6391b;
        r03 = (Point[]) r45.toArray(new Point[r45.size()]);
        goto L12
    L5:
        if (this.f5941e == false) goto L7;
        this.f5941e = false;
        this.f5947m.a();
        goto L7
    }

    public final void d(double[] r10) {
        kotlin.jvm.internal.l.g(r10, "radius");
        K r02 = new K(10, (byte) 0);
        double r12 = this.f5945k;
        int r32 = r02.f294b;
        r02.f294b = r32 + 1;
        ((double[]) r02.f296d)[r32] = r12;
        int r13 = r02.f294b;
        r02.f294b = r13 + 1;
        ((Object[]) r02.f295c)[r13] = r10;
        double[] r03 = r02.j();
        double[] r04 = Arrays.copyOf(r03, r03.length);
        C0092q r14 = this.f5940d;
        kotlin.jvm.internal.l.g(r04, "targets");
        Double[] r05 = AbstractC1544j.l0(r04);
        ((R4.c) r14.f650d).a(Arrays.copyOf(r05, r05.length), null);
        if (r10.length == 0) goto L12;
        double r22 = r10[r10.length - 1];
        S4.d r102 = this.f5937a;
        if (((int) r102.f6756d) != (-1)) goto L13;
        C4.k r06 = this.f5938b;
        MapboxMap r42 = r06.f996c;
        MapboxMap r07 = r06.f995b;
        double r23 = r22 / r42.getMetersPerPixelAtLatitude(r07.getCameraState().getCenter().latitude(), r07.getCameraState().getZoom());
        R4.h r08 = (R4.h) r14.f651e;
        boolean r103 = r102.f6754b;
        r08.f6283d = r103;
        if (r103 == false) goto L9;
        r08.f6289l = r23;
        r08.f();
        return;
    L9:
        r08.b();
        return;
    L13:
        return;
    L12:
        throw new NoSuchElementException("Array is empty.");
    }
}
