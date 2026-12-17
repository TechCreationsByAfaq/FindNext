package N4;

import D4.u;
import I.v;
import S0.r;
import android.view.MotionEvent;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.PlatformEventInfo;
import com.mapbox.maps.PlatformEventType;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.util.CoreGesturesHandler;
import java.util.Iterator;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class i implements l4.m {

    /* renamed from: a, reason: collision with root package name */
    public final float f4234a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f4235b;

    public i(o r12, float r22) {
        this.f4235b = r12;
        this.f4234a = r22;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent r12) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent r11) {
        if (r11 != null) goto L5;
        return false;
    L5:
        o r12 = this.f4235b;
        r12.getClass();
        if (r11.getActionMasked() != 0) goto L13;
        r12.f4292y = D5.b.h(r11);
        v r22 = r12.f4277e;
        if (r22 == null) goto L10;
        r22.V(a.f4222a);
        r12.f4271Y = true;
        goto L13
    L10:
        kotlin.jvm.internal.l.l("gestureState");
        throw null;
    L13:
        if (r11.getActionMasked() != 1) goto L27;
        double r42 = Math.abs(r11.getX() - r12.f4292y.getX());
        double r6 = Math.abs(r11.getY() - r12.f4292y.getY());
        double r8 = this.f4234a;
        if (r42 <= r8) goto L17;
        return false;
    L17:
        if (r6 > r8) goto L29;
        O4.b r112 = r12.f4272Z;
        if (r112.f4616l == false) goto L30;
        ScreenCoordinate r113 = r112.f4619o;
        if (r113 == null) goto L25;
        r12.f4292y = r113;
    L25:
        r12.l(true, r12.f4292y);
        return true;
    L30:
        return false;
    L29:
        return false;
    L27:
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent r12) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent r23, MotionEvent r24, float r25, float r26) {
        boolean r22 = false;
        if (r23 == null) goto L61;
        if (r24 == null) goto L61;
        o r42 = this.f4235b;
        r42.getClass();
        if (r42.f4272Z.f4612c == true) goto L10;
    L48:
        return r22;
    L10:
        if (r42.m(D5.b.h(r24)) == true) goto L48;
        Iterator r52 = r42.f4287t.iterator();
        if (r52.hasNext() == true) goto L60;
        if (r42.f4272Z.f4622r == false) goto L48;
        float r53 = r42.f4274b;
        double r6 = Math.hypot(r25 / r53, r26 / r53);
        if (r6 < 1000.0d) goto L48;
        MapboxMap r27 = r42.f4281n;
        if (r27 == null) goto L57;
        double r10 = r27.getCameraState().getPitch();
        double r16 = 0.0d;
        if (r10 >= 60.0d) goto L26;
        double r102 = r10 / 10.0d;
    L31:
        double r103 = (r102 / r53) + 10.0d;
        O4.b r28 = r42.f4272Z;
        kotlin.jvm.internal.l.g(r28, "<this>");
        if (r28.f4615f != 2) goto L34;
        double r12 = 0.0d;
    L35:
        O4.b r02 = r42.f4272Z;
        kotlin.jvm.internal.l.g(r02, "<this>");
        r22 = true;
        if (r02.f4615f == 1) goto L39;
        r16 = r26 / r103;
    L39:
        D4.a r03 = r42.f4283p;
        if (r03 == null) goto L55;
        ((D4.m) r03).a(AbstractC1545k.J0(r42.f4284q));
        long r54 = (long) (r6 / r103);
        ScreenCoordinate r04 = new ScreenCoordinate(r42.f4293z.getX(), r42.f4293z.getY() * 2.0d);
        D4.a r7 = r42.f4283p;
        if (r7 == null) goto L53;
        MapboxMap r13 = r42.f4281n;
        if (r13 == null) goto L51;
        CameraOptions r05 = r13.cameraForDrag(r04, new ScreenCoordinate(r04.getX() + r12, r04.getY() + r16));
        Long r14 = Long.valueOf(r54);
        N1.a r55 = r42.f4268V;
        kotlin.jvm.internal.l.g(r55, "interpolator");
        u r62 = new u("Maps-Gestures", r14, r55);
        CoreGesturesHandler r15 = r42.f4269W;
        if (r15 == null) goto L49;
        ((D4.m) r7).d(r05, r62, r15.getCoreGestureAnimatorHandler());
        goto L48
    L49:
        kotlin.jvm.internal.l.l("coreGesturesHandler");
        throw null;
    L51:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L53:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L55:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L34:
        r12 = r25 / r103;
        goto L35
    L26:
        if (60.0d <= r10) goto L28;
    L30:
        r102 = 0.0d;
        goto L31
    L28:
        if (r10 > 85.0d) goto L30;
        double r18 = Math.log(6.0d);
        r102 = Math.exp((((r10 - 60.0d) * (Math.log(300.0d) - r18)) / 25.0d) + r18);
        goto L31
    L57:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L60:
        throw r.o(r52);
    L61:
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent r42) {
        if (r42 != null) goto L4;
        return;
    L4:
        this.f4235b.k().dispatch(new PlatformEventInfo(PlatformEventType.LONG_CLICK, D5.b.h(r42)));
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent r12, MotionEvent r22, float r32, float r42) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent r52) {
        if (r52 != null) goto L5;
        return false;
    L5:
        this.f4235b.k().dispatch(new PlatformEventInfo(PlatformEventType.CLICK, D5.b.h(r52)));
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent r22) {
        o r23 = this.f4235b;
        D4.a r02 = r23.f4283p;
        if (r02 == null) goto L6;
        D4.m r03 = (D4.m) r02;
        r03.a(AbstractC1545k.J0(r23.f4284q));
        return true;
    L6:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent r12) {
    }
}
