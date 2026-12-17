package N4;

import S0.r;
import android.graphics.PointF;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.util.CoreGesturesHandler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import l4.C1304c;
import o5.C1514n;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4247a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f4248b;

    public /* synthetic */ n(o r12, int r22) {
        this.f4247a = r22;
        this.f4248b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r9) {
        switch(this.f4247a) {
            case 0: goto L84;
            case 1: goto L71;
            case 2: goto L58;
            case 3: goto L44;
            case 4: goto L18;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g((InteractionContext) r9, "it");
        o r92 = this.f4248b;
        e r02 = r92.f4276d;
        if (r02 != null) goto L7;
        kotlin.jvm.internal.l.l("moveGestureListener");
        throw null;
    L7:
        if (r02.f4229a == null) goto L14;
        Iterator r93 = r92.f4288u.iterator();
        if (r93.hasNext() == true) goto L13;
        return C1514n.f14137a;
    L13:
        throw r.o(r93);
    L14:
        kotlin.jvm.internal.l.l("detector");
        throw null;
    L18:
        InteractionContext r94 = (InteractionContext) r9;
        kotlin.jvm.internal.l.g(r94, "it");
        ScreenCoordinate r95 = r94.getScreenCoordinate();
        kotlin.jvm.internal.l.f(r95, "it.screenCoordinate");
        o r03 = this.f4248b;
        r03.getClass();
        e r12 = r03.f4276d;
        if (r12 == null) goto L42;
        C1304c r13 = r12.f4229a;
        if (r13 == null) goto L40;
        Iterator r32 = r03.f4288u.iterator();
        if (r32.hasNext() == true) goto L39;
        PointF r14 = r13.f13143n;
        double r33 = r14.x;
        double r52 = r14.y;
        CoreGesturesHandler r15 = r03.f4269W;
        if (r15 == null) goto L36;
        r15.notifyCoreGestureStarted();
        MapboxMap r16 = r03.f4281n;
        if (r16 == null) goto L34;
        CameraOptions r96 = r16.cameraForDrag(new ScreenCoordinate(r33, r52), r95);
        D4.a r04 = r03.f4283p;
        if (r04 == null) goto L32;
        ((D4.m) r04).d(r96, o.f4249a0, null);
        return C1514n.f14137a;
    L32:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L34:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L36:
        kotlin.jvm.internal.l.l("coreGesturesHandler");
        throw null;
    L39:
        throw r.o(r32);
    L40:
        kotlin.jvm.internal.l.l("detector");
        throw null;
    L42:
        kotlin.jvm.internal.l.l("moveGestureListener");
        throw null;
    L44:
        kotlin.jvm.internal.l.g((InteractionContext) r9, "it");
        o r97 = this.f4248b;
        r97.h();
        e r05 = r97.f4276d;
        if (r05 != null) goto L47;
        kotlin.jvm.internal.l.l("moveGestureListener");
        throw null;
    L47:
        if (r05.f4229a == null) goto L54;
        Iterator r98 = r97.f4288u.iterator();
        if (r98.hasNext() == true) goto L53;
        return Boolean.TRUE;
    L53:
        throw r.o(r98);
    L54:
        kotlin.jvm.internal.l.l("detector");
        throw null;
    L58:
        InteractionContext r99 = (InteractionContext) r9;
        kotlin.jvm.internal.l.g(r99, "it");
        ScreenCoordinate r910 = r99.getScreenCoordinate();
        kotlin.jvm.internal.l.f(r910, "it.screenCoordinate");
        o r06 = this.f4248b;
        r06.getClass();
        CopyOnWriteArraySet r17 = r06.f4286s;
        if (r17.isEmpty() == true) goto L70;
        MapboxMap r07 = r06.f4281n;
        if (r07 == null) goto L67;
        r07.coordinateForPixel(r910);
        Iterator r911 = r17.iterator();
        if (r911.hasNext() == false) goto L70;
        throw r.o(r911);
    L67:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L70:
        return Boolean.TRUE;
    L71:
        InteractionContext r912 = (InteractionContext) r9;
        kotlin.jvm.internal.l.g(r912, "context");
        ScreenCoordinate r913 = r912.getScreenCoordinate();
        kotlin.jvm.internal.l.f(r913, "context.screenCoordinate");
        o r08 = this.f4248b;
        r08.getClass();
        CopyOnWriteArraySet r18 = r08.f4285r;
        if (r18.isEmpty() == true) goto L83;
        MapboxMap r09 = r08.f4281n;
        if (r09 == null) goto L80;
        r09.coordinateForPixel(r913);
        Iterator r914 = r18.iterator();
        if (r914.hasNext() == false) goto L83;
        throw r.o(r914);
    L80:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L83:
        return Boolean.TRUE;
    L84:
        MapboxStyleManager r915 = (MapboxStyleManager) r9;
        kotlin.jvm.internal.l.g(r915, "it");
        this.f4248b.f4278f = r915;
        return C1514n.f14137a;
    }
}
