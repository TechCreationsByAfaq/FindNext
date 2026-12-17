package D4;

import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.util.CameraOptionsUtils;
import java.util.LinkedHashSet;
import o5.C1514n;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1610a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f1611b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E4.d f1612c;

    public i(m r22, E4.d r32) {
        this.f1610a = 1;
        this.f1611b = r22;
        this.f1612c = r32;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f1610a) {
            case 0: goto L51;
            default: goto L4;
        };
    L4:
        m r02 = this.f1611b;
        LinkedHashSet r12 = r02.f1627b;
        E4.d r22 = this.f1612c;
        r12.add(r22);
        if (r22.o() != o.f1654e) goto L7;
        r02.j((ScreenCoordinate) r22.getAnimatedValue());
    L50:
        return C1514n.f14137a;
    L7:
        Object r13 = r22.getAnimatedValue();
        CameraOptions.Builder r32 = r02.f1643w;
        v0.c.Z(r22, r13, r32);
        CameraOptions r14 = r32.anchor(r02.h()).build();
        kotlin.jvm.internal.l.f(r14, "cameraOptionsBuilder.anchor(anchor).build()");
        if (CameraOptionsUtils.isEmpty(r14) == false) goto L11;
    L48:
        r32.center(null);
        r32.padding(null);
        r32.anchor(null);
        r32.zoom(null);
        r32.bearing(null);
        r32.pitch(null);
        goto L50
    L11:
        if (r14.getAnchor() != null) goto L53;
        Double r23 = r14.getPitch();
        I5.j[] r52 = m.f1622D;
        if (r23 == null) goto L22;
        if (r23.doubleValue() >= 60.0d) goto L53;
        double r6 = r23.doubleValue();
        Double r24 = (Double) r02.f1642v.getValue(r02, r52[5]);
        if (r24 == null) goto L53;
        if (r6 != r24.doubleValue()) goto L53;
    L22:
        if (r14.getZoom() == null) goto L27;
        if (kotlin.jvm.internal.l.b(r14.getZoom(), (Double) r02.f1638r.getValue(r02, r52[1])) == false) goto L53;
    L27:
        if (r14.getBearing() == null) goto L32;
        if (kotlin.jvm.internal.l.b(r14.getBearing(), (Double) r02.f1641u.getValue(r02, r52[4])) == false) goto L53;
    L32:
        if (r14.getCenter() == null) goto L37;
        if (kotlin.jvm.internal.l.c(r14.getCenter(), (Point) r02.f1637q.getValue(r02, r52[0])) == false) goto L53;
    L37:
        if (r14.getPadding() == null) goto L48;
        if (kotlin.jvm.internal.l.c(r14.getPadding(), (EdgeInsets) r02.f1639s.getValue(r02, r52[2])) == true) goto L48;
    L53:
        MapboxMap r03 = r02.f1645y;     // Catch: Exception -> L43
        if (r03 == null) goto L45;
        r03.setCamera(r14);     // Catch: Exception -> L43
        goto L48
    L45:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");     // Catch: Exception -> L43
        throw null;     // Catch: Exception -> L43
    L43:
        e = move-exception;
        MapboxLogger.logE("Mbgl-CameraManager", "Exception while setting camera options : " + e.getMessage() + " CameraOptions = " + r14);
        goto L48
    L51:
        this.f1612c.l(new h(this.f1611b, 0));
        return C1514n.f14137a;
    }

    public i(E4.d r22, m r32) {
        this.f1610a = 0;
        this.f1612c = r22;
        this.f1611b = r32;
        super(0);
    }
}
