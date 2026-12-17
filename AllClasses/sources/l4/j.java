package l4;

import I.v;
import S0.r;
import android.view.MotionEvent;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.util.CoreGesturesHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class j extends h {

    /* renamed from: y, reason: collision with root package name */
    public static final HashSet f13160y = null;

    /* renamed from: v, reason: collision with root package name */
    public float f13161v;

    /* renamed from: w, reason: collision with root package name */
    public float f13162w;

    /* renamed from: x, reason: collision with root package name */
    public float f13163x;

    static {
        HashSet r02 = new HashSet();
        f13160y = r02;
        r02.add(3);
    }

    @Override // l4.AbstractC1306e, l4.AbstractC1302a
    public final boolean b(int r22) {
        if (Math.abs(this.f13163x) >= this.f13162w) goto L5;
    L7:
        return false;
    L5:
        if (super.b(3) == false) goto L7;
        return true;
    }

    @Override // l4.AbstractC1306e
    public final boolean c() {
        MotionEvent r02 = this.f13122e;
        ArrayList r12 = this.f13141l;
        float r03 = r02.getY(r02.findPointerIndex(((Integer) r12.get(0)).intValue()));
        MotionEvent r32 = this.f13122e;
        float r33 = (r32.getY(r32.findPointerIndex(((Integer) r12.get(1)).intValue())) + r03) / 2.0f;
        MotionEvent r52 = this.f13121d;
        float r53 = r52.getY(r52.findPointerIndex(((Integer) r12.get(0)).intValue()));
        MotionEvent r6 = this.f13121d;
        float r13 = ((r6.getY(r6.findPointerIndex(((Integer) r12.get(1)).intValue())) + r53) / 2.0f) - r33;
        this.f13163x += r13;
        if (this.f13151q == false) goto L41;
        if (r13 == 0.0f) goto L41;
        N4.h r04 = (N4.h) this.f13124h;
        r04.getClass();
        N4.o r05 = r04.f4233a;
        r05.getClass();
        MapboxMap r54 = r05.f4281n;
        if (r54 == null) goto L38;
        double r7 = r54.getCameraState().getPitch() - (r13 * 0.1f);
        if (85.0d > r7) goto L13;
        r7 = 85.0d;
    L13:
        if (0.0d < r7) goto L17;
        r7 = 0.0d;
    L17:
        if (r05.f4252C == false) goto L19;
    L20:
        MapboxMap r14 = r05.f4281n;
        if (r14 == null) goto L36;
        Point r55 = r14.getCameraState().getCenter();
        kotlin.jvm.internal.l.f(r55, "mapCameraManagerDelegate.cameraState.center");
        r05.f4250A = r14.pixelForCoordinate(r55);
        r05.f4252C = false;
        r05.f4251B = false;
    L23:
        CoreGesturesHandler r15 = r05.f4269W;
        if (r15 == null) goto L34;
        r15.notifyCoreGestureStarted();
        D4.a r16 = r05.f4283p;
        if (r16 == null) goto L32;
        CameraOptions r22 = new CameraOptions.Builder().anchor(r05.f4250A).pitch(Double.valueOf(r7)).build();
        kotlin.jvm.internal.l.f(r22, "Builder().anchor(cameraC…ate).pitch(pitch).build()");
        ((D4.m) r16).d(r22, N4.o.f4249a0, null);
        Iterator r06 = r05.f4291x.iterator();
        if (r06.hasNext() == true) goto L31;
        return true;
    L31:
        throw r.o(r06);
    L32:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L34:
        kotlin.jvm.internal.l.l("coreGesturesHandler");
        throw null;
    L36:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L19:
        if (r05.f4251B == false) goto L23;
    L38:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L41:
        if (b(3) == false) goto L55;
        N4.h r07 = (N4.h) this.f13124h;
        r07.getClass();
        N4.o r08 = r07.f4233a;
        r08.getClass();
        if (r08.f4272Z.f4614e == false) goto L55;
        r08.h();
        v r17 = r08.f4277e;
        if (r17 == null) goto L53;
        r17.V(N4.a.f4225d);
        Iterator r09 = r08.f4291x.iterator();
        if (r09.hasNext() == true) goto L52;
        h();
        return true;
    L52:
        throw r.o(r09);
    L53:
        kotlin.jvm.internal.l.l("gestureState");
        throw null;
    L55:
        return false;
    }

    @Override // l4.AbstractC1306e
    public final boolean e() {
        if (super.e() == true) goto L10;
        HashMap r02 = this.f13142m;
        ArrayList r32 = this.f13141l;
        C1305d r03 = (C1305d) r02.get(new C1308g((Integer) r32.get(0), (Integer) r32.get(1)));
        double r22 = Math.toDegrees(Math.abs(Math.atan2(r03.f13137d, r03.f13136c)));
        double r52 = this.f13161v;
        if (r22 <= r52) goto L9;
        if ((180.0d - r22) <= r52) goto L9;
        return true;
    L9:
        return false;
    L10:
        return true;
    }

    @Override // l4.AbstractC1306e
    public final void g() {
        this.f13163x = 0.0f;
    }

    @Override // l4.h
    public final void i() {
        super.i();
        N4.h r02 = (N4.h) this.f13124h;
        r02.getClass();
        N4.o r03 = r02.f4233a;
        r03.getClass();
        v r12 = r03.f4277e;
        if (r12 == null) goto L9;
        r12.U(N4.a.f4225d);
        Iterator r04 = r03.f4291x.iterator();
        if (r04.hasNext() == true) goto L8;
        return;
    L8:
        throw r.o(r04);
    L9:
        kotlin.jvm.internal.l.l("gestureState");
        throw null;
    }

    @Override // l4.h
    public final HashSet j() {
        return f13160y;
    }
}
