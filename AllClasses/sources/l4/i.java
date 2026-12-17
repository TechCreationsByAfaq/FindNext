package l4;

import D0.Y;
import S0.r;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.util.CoreGesturesHandler;
import d4.AbstractC0984a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class i extends h {

    /* renamed from: y, reason: collision with root package name */
    public static final HashSet f13156y = null;

    /* renamed from: v, reason: collision with root package name */
    public float f13157v;

    /* renamed from: w, reason: collision with root package name */
    public float f13158w;

    /* renamed from: x, reason: collision with root package name */
    public float f13159x;

    static {
        HashSet r02 = new HashSet();
        f13156y = r02;
        r02.add(2);
    }

    @Override // l4.AbstractC1306e, l4.AbstractC1302a
    public final boolean b(int r22) {
        if (Math.abs(this.f13158w) >= this.f13157v) goto L5;
    L7:
        return false;
    L5:
        if (super.b(2) == false) goto L7;
        return true;
    }

    @Override // l4.AbstractC1306e
    public final boolean c() {
        HashMap r32 = this.f13142m;
        ArrayList r52 = this.f13141l;
        C1305d r33 = (C1305d) r32.get(new C1308g((Integer) r52.get(0), (Integer) r52.get(1)));
        float r34 = (float) Math.toDegrees(Math.atan2(r33.f13135b, r33.f13134a) - Math.atan2(r33.f13137d, r33.f13136c));
        this.f13159x = r34;
        this.f13158w += r34;
        if (this.f13151q == false) goto L52;
        if (r34 == 0.0f) goto L52;
        N4.f r42 = (N4.f) this.f13124h;
        r42.getClass();
        N4.o r43 = r42.f4231a;
        r43.getClass();
        MapboxMap r6 = r43.f4281n;
        if (r6 == null) goto L49;
        double r62 = r6.getCameraState().getBearing();
        D4.a r8 = r43.f4283p;
        if (r8 == null) goto L47;
        r43.f4264R = ((D4.m) r8).h();
        double r63 = r62 + r34;
        ScreenCoordinate r35 = r43.f4272Z.f4619o;
        if (r35 != null) goto L14;
        PointF r36 = this.f13143n;
        r35 = new ScreenCoordinate(r36.x, r36.y);
    L14:
        CoreGesturesHandler r82 = r43.f4269W;
        if (r82 == null) goto L45;
        r82.notifyCoreGestureStarted();
        if (r43.f4272Z.f4613d == false) goto L31;
        D4.a r83 = r43.f4283p;
        if (r83 == null) goto L29;
        Object[] r64 = Arrays.copyOf(new Double[]{Double.valueOf(r63)}, 1);
        kotlin.jvm.internal.l.g(r64, "targets");
        E4.e r65 = AbstractC1693g.t(r83, new D4.n(Arrays.copyOf(r64, r64.length), null, "Maps-Gestures"), N4.m.f4243c);
        if (r43.f4283p == null) goto L27;
        Object[] r37 = Arrays.copyOf(new ScreenCoordinate[]{r35}, 1);
        kotlin.jvm.internal.l.g(r37, "targets");
        E4.a r84 = new E4.a(new D4.n(Arrays.copyOf(r37, r37.length), null, "Maps-Gestures"), N4.m.f4242b);
        D4.a r38 = r43.f4283p;
        if (r38 == null) goto L25;
        ((D4.m) r38).i(new ValueAnimator[]{r84, r65});
    L34:
        D4.a r02 = r43.f4283p;
        if (r02 == null) goto L41;
        ((D4.m) r02).j(r43.f4264R);
        Iterator r03 = r43.f4289v.iterator();
        if (r03.hasNext() == true) goto L40;
        return true;
    L40:
        throw r.o(r03);
    L41:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L25:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L27:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L29:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L31:
        D4.a r04 = r43.f4283p;
        if (r04 == null) goto L43;
        CameraOptions r22 = new CameraOptions.Builder().anchor(r35).bearing(Double.valueOf(r63)).build();
        kotlin.jvm.internal.l.f(r22, "Builder()\n          .anc…aring)\n          .build()");
        ((D4.m) r04).d(r22, N4.o.f4249a0, null);
        goto L34
    L43:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L45:
        kotlin.jvm.internal.l.l("coreGesturesHandler");
        throw null;
    L47:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L49:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L52:
        if (b(2) == false) goto L93;
        N4.f r05 = (N4.f) this.f13124h;
        r05.getClass();
        N4.o r06 = r05.f4231a;
        r06.getClass();
        if (r06.f4272Z.f4610a == false) goto L93;
        float r39 = Math.abs(this.f13159x);
        double r66 = this.f13121d.getEventTime();
        double r85 = this.f13122e.getEventTime();
        if (r66 == r85) goto L93;
        double r310 = r39 / (r66 - r85);
        float r67 = Math.abs(this.f13158w);
        if (r310 < 0.04d) goto L93;
        if (r310 <= 0.07d) goto L66;
        if (r67 < 5.0f) goto L93;
    L66:
        if (r310 <= 0.15d) goto L70;
        if (r67 < 7.0f) goto L93;
    L70:
        if (r310 > 0.5d) goto L72;
    L73:
        Y r311 = r06.f4275c;
        if (r311 == null) goto L91;
        p r312 = (p) r311.f1204e;
        boolean r44 = r312.f13151q;
        if (r44 == false) goto L81;
        if (r67 < 16.0f) goto L93;
    L81:
        if (r06.f4272Z.f4624t == false) goto L85;
        r312.f13176E = r06.M;
        if (r44 == false) goto L85;
        r312.f13152r = true;
    L85:
        r06.h();
        Iterator r07 = r06.f4289v.iterator();
        if (r07.hasNext() == true) goto L90;
        h();
        return true;
    L90:
        throw r.o(r07);
    L91:
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L72:
        if (r67 >= 15.0f) goto L73;
    L93:
        return false;
    }

    @Override // l4.AbstractC1306e
    public final void g() {
        this.f13158w = 0.0f;
    }

    @Override // l4.h
    public final void i() {
        super.i();
        if (this.f13159x != 0.0f) goto L5;
        this.f13154t = 0.0f;
        this.f13155u = 0.0f;
    L5:
        float r42 = this.f13154t;
        float r6 = this.f13155u;
        float r43 = Math.abs((float) (((r7.y * r42) + (r6 * r8)) / (Math.pow(this.f13143n.y, 2.0d) + Math.pow(this.f13143n.x, 2.0d))));
        if (this.f13159x >= 0.0f) goto L8;
        r43 = -r43;
    L8:
        N4.f r52 = (N4.f) this.f13124h;
        float r62 = this.f13154t;
        float r7 = this.f13155u;
        r52.getClass();
        N4.o r53 = r52.f4231a;
        r53.getClass();
        if (r53.f4272Z.f4624t == false) goto L15;
        Y r8 = r53.f4275c;
        if (r8 == null) goto L13;
        ((p) r8.f1204e).f13176E = r53.f4263Q;
        goto L15
    L13:
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L15:
        Iterator r82 = r53.f4289v.iterator();
        if (r82.hasNext() == true) goto L60;
        float r44 = AbstractC0984a.p(-30.0f, AbstractC0984a.s(30.0f, r43 * r53.N));
        double r63 = Math.abs(this.f13159x) / (Math.abs(r7) + Math.abs(r62));
        if (r53.f4272Z.f4621q == true) goto L20;
        return;
    L20:
        if (Math.abs(r44) < r53.f4261O) goto L62;
        Y r83 = r53.f4275c;
        if (r83 != null) goto L24;
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L24:
        if (((p) r83.f1204e).f13151q == true) goto L26;
    L28:
        long r64 = (long) ((Math.log((1 / Math.pow(2.718281828459045d, 2.0d)) + Math.abs(r44)) + 2) * 150.0d);
        ScreenCoordinate r84 = r53.f4272Z.f4619o;
        if (r84 != null) goto L32;
        PointF r85 = this.f13143n;
        r84 = new ScreenCoordinate(r85.x, r85.y);
    L32:
        long r10 = (r64 / 16) + 1;
        N1.a r15 = r53.f4268V;
        if (1 > r10) goto L39;
        float r16 = r44;
        long r12 = 1;
    L35:
        r16 = ((1 - r15.getInterpolation(r12 / r10)) * r44) + r16;
        if (r12 == r10) goto L38;
        r12 = r12 + 1;
        goto L35
    L38:
        r44 = r16;
    L39:
        MapboxMap r13 = r53.f4281n;
        if (r13 == null) goto L54;
        double r14 = r13.getCameraState().getBearing();
        double r9 = r44 + r14;
        D4.a r45 = r53.f4283p;
        if (r45 == null) goto L52;
        Object[] r92 = Arrays.copyOf(new Double[]{Double.valueOf(r9)}, 1);
        kotlin.jvm.internal.l.g(r92, "targets");
        E4.e r17 = AbstractC1693g.t(r45, new D4.n(Arrays.copyOf(r92, r92.length), Double.valueOf(r14), "Maps-Gestures"), new N4.l(r15, r64, 1));
        CoreGesturesHandler r22 = r53.f4269W;
        if (r22 == null) goto L50;
        r17.addListener(r22.getCoreGestureAnimatorHandler());
        ScreenCoordinate r23 = new ScreenCoordinate(r84.getX(), r84.getY());
        if (r53.f4283p == null) goto L48;
        Object[] r46 = Arrays.copyOf(new ScreenCoordinate[]{r23}, 1);
        kotlin.jvm.internal.l.g(r46, "targets");
        E4.a r47 = new E4.a(new D4.n(Arrays.copyOf(r46, r46.length), r23, "Maps-Gestures"), new N4.l(r15, r64, 0));
        r47.addListener(new N4.k(r53, 0));
        ValueAnimator[] r24 = {r17, r47};
        r53.f4266T = r24;
        r53.n(r24);
        return;
    L48:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L50:
        kotlin.jvm.internal.l.l("coreGesturesHandler");
        throw null;
    L52:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L54:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L26:
        if (r63 >= r53.f4262P) goto L28;
        return;
    L62:
        return;
    L60:
        throw r.o(r82);
    }

    @Override // l4.h
    public final HashSet j() {
        return f13156y;
    }
}
