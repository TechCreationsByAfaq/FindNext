package N4;

import D0.Y;
import android.graphics.PointF;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.PlatformEventInfo;
import com.mapbox.maps.PlatformEventType;
import com.mapbox.maps.ScreenCoordinate;
import java.util.ArrayList;
import l4.C1304c;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public C1304c f4229a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f4230b;

    public e(o r12) {
        this.f4230b = r12;
    }

    public final void a(C1304c r11, float r12, float r13) {
        kotlin.jvm.internal.l.g(r11, "detector");
        if (r12 == 0.0f) goto L5;
    L7:
        ArrayList r02 = r11.f13141l;
        if (r02.size() <= 2) goto L10;
        return;
    L10:
        o r14 = this.f4230b;
        if (r14.f4272Z.f4626v == false) goto L13;
    L15:
        Y r03 = r14.f4275c;
        if (r03 != null) goto L18;
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L18:
        if (((l4.j) r03.g).f13151q == false) goto L20;
        return;
    L20:
        PointF r04 = r11.f13143n;
        double r52 = r04.x;
        double r7 = r04.y;
        if (Double.isInfinite(r52) == false) goto L23;
    L55:
        MapboxLogger.logE("Gestures", "Invalid focal point=" + r11.f13143n + " to perform map panning!");
        return;
    L23:
        if (Double.isNaN(r52) == true) goto L55;
        if (Double.isInfinite(r7) == true) goto L55;
        if (Double.isNaN(r7) == true) goto L55;
        if (Float.isInfinite(r12) == false) goto L31;
    L53:
        MapboxLogger.logE("Gestures", "Invalid distanceX=" + r12 + " or distanceY=" + r13 + " to perform map panning!");
        return;
    L31:
        if (Float.isNaN(r12) == true) goto L53;
        if (Float.isInfinite(r13) == true) goto L53;
        if (Float.isNaN(r13) == true) goto L53;
        if (r14.m(new ScreenCoordinate(r52, r7)) == false) goto L39;
        return;
    L39:
        O4.b r112 = r14.f4272Z;
        kotlin.jvm.internal.l.g(r112, "<this>");
        if (r112.f4615f != 2) goto L42;
        boolean r113 = true;
    L43:
        double r22 = 0.0d;
        if (r113 == false) goto L46;
        double r114 = 0.0d;
    L47:
        O4.b r9 = r14.f4272Z;
        kotlin.jvm.internal.l.g(r9, "<this>");
        if (r9.f4615f == 1) goto L51;
        r22 = r13;
    L51:
        r14.k().dispatch(new PlatformEventInfo(PlatformEventType.DRAG, new ScreenCoordinate(r52 - r114, r7 - r22)));
        return;
    L46:
        r114 = r12;
        goto L47
    L42:
        r113 = false;
        goto L43
    L13:
        if (r02.size() <= 1) goto L15;
        return;
    L5:
        if (r13 != 0.0f) goto L7;
    }
}
