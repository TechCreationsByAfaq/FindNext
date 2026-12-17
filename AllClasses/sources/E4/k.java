package E4;

import com.mapbox.geojson.Point;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.ScreenCoordinate;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class k implements i {

    /* renamed from: b, reason: collision with root package name */
    public static final k f2222b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final k f2223c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final k f2224d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final k f2225e = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2226a;

    static {
        f2222b = new k(0);
        f2223c = new k(1);
        f2224d = new k(2);
        f2225e = new k(3);
    }

    public /* synthetic */ k(int r12) {
        this.f2226a = r12;
    }

    @Override // E4.i
    public final boolean a(Serializable r22, Object r32, Object[] r42) {
        switch(this.f2226a) {
            case 0: goto L13;
            case 1: goto L11;
            case 2: goto L9;
            case 3: goto L7;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g(r22, "cameraCurrentValue");
        kotlin.jvm.internal.l.g(r32, "startValue");
        kotlin.jvm.internal.l.g(r42, "values");
        return false;
    L7:
        return I2.b.q(r22, r32, r42);
    L9:
        return I2.b.q(r22, r32, r42);
    L11:
        return I2.b.q(r22, r32, r42);
    L13:
        return I2.b.q(r22, r32, r42);
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float r22, Object r23, Object r24) {
        switch(this.f2226a) {
            case 0: goto L56;
            case 1: goto L32;
            case 2: goto L19;
            case 3: goto L6;
            default: goto L5;
        };
    L6:
        ScreenCoordinate r25 = (ScreenCoordinate) r23;
        ScreenCoordinate r32 = (ScreenCoordinate) r24;
        if (r22 != 1.0f) goto L10;
    L18:
        return r32;
    L10:
        if (r22 == 0.0f) goto L67;
        double r42 = r32.getX() - r25.getX();
        double r6 = r32.getY() - r25.getY();
        if (r42 == 0.0d) goto L15;
    L17:
        double r10 = r22;
        r32 = new ScreenCoordinate((r42 * r10) + r25.getX(), (r10 * r6) + r25.getY());
        goto L18
    L15:
        if (r6 != 0.0d) goto L17;
        return r25;
    L67:
        return r25;
    L19:
        Point r26 = (Point) r23;
        Point r33 = (Point) r24;
        if (r22 != 1.0f) goto L23;
        return r33;
    L23:
        if (r22 == 0.0f) goto L70;
        double r43 = r33.longitude() - r26.longitude();
        double r62 = r33.latitude() - r26.latitude();
        if (r43 == 0.0d) goto L28;
    L30:
        double r102 = r22;
        return Point.fromLngLat((r43 * r102) + r26.longitude(), (r102 * r62) + r26.latitude());
    L28:
        if (r62 != 0.0d) goto L30;
        return r26;
    L70:
        return r26;
    L32:
        EdgeInsets r27 = (EdgeInsets) r23;
        EdgeInsets r34 = (EdgeInsets) r24;
        if (r34 != null) goto L37;
        MapboxLogger.logW("Mbgl-CameraManager", "End edge insets are null (fraction: " + r22 + ')');
        r34 = l.f2227a;
    L37:
        if (r22 == 1.0f) goto L73;
        if (r27 != null) goto L43;
        MapboxLogger.logW("Mbgl-CameraManager", "Start edge insets are null (fraction: " + r22 + ')');
        r27 = l.f2227a;
    L43:
        if (r22 == 0.0f) goto L72;
        double r44 = r34.getTop() - r27.getTop();
        double r63 = r34.getLeft() - r27.getLeft();
        double r8 = r34.getBottom() - r27.getBottom();
        double r103 = r34.getRight() - r27.getRight();
        if (r44 == 0.0d) goto L48;
    L54:
        double r14 = r22;
        return new EdgeInsets((r44 * r14) + r27.getTop(), (r63 * r14) + r27.getLeft(), (r8 * r14) + r27.getBottom(), (r14 * r103) + r27.getRight());
    L48:
        if (r63 != 0.0d) goto L54;
        if (r8 != 0.0d) goto L54;
        if (r103 != 0.0d) goto L54;
    L72:
        return r27;
    L73:
        return r34;
    L56:
        Double r28 = (Double) r23;
        Double r35 = (Double) r24;
        if (r22 != 1.0f) goto L60;
        return r35;
    L60:
        if (r22 == 0.0f) goto L75;
        double r36 = r35.doubleValue();
        kotlin.jvm.internal.l.f(r28, "startValue");
        double r37 = r36 - r28.doubleValue();
        if (r37 != 0.0d) goto L66;
        return r28;
    L66:
        return Double.valueOf((r22 * r37) + r28.doubleValue());
    L75:
        return r28;
    L5:
        return (ScreenCoordinate) l.f2229c.evaluate(r22, (ScreenCoordinate) r23, (ScreenCoordinate) r24);
    }
}
