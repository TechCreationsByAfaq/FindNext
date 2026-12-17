package C4;

import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.EdgeInsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import o5.C1507g;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final k f1002a;

    /* renamed from: b, reason: collision with root package name */
    public int f1003b;

    /* renamed from: c, reason: collision with root package name */
    public C1507g f1004c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f1005d;

    /* renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArraySet f1006e;

    /* renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet f1007f;
    public final CopyOnWriteArraySet g;

    /* renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArraySet f1008h;

    /* renamed from: i, reason: collision with root package name */
    public P4.b f1009i;

    public m(k r12) {
        this.f1002a = r12;
        this.f1003b = 2;
        this.f1005d = new LinkedHashMap();
        this.f1006e = new CopyOnWriteArraySet();
        this.f1007f = new CopyOnWriteArraySet();
        this.g = new CopyOnWriteArraySet();
        this.f1008h = new CopyOnWriteArraySet();
    }

    public final void a(CameraState r12) {
        Iterator r02 = this.f1006e.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        i r22 = (i) r02.next();
        Point r32 = r12.getCenter();
        kotlin.jvm.internal.l.f(r32, "cameraState.center");
        double r52 = r12.getZoom();
        double r7 = r12.getPitch();
        double r9 = r12.getBearing();
        EdgeInsets r42 = r12.getPadding();
        kotlin.jvm.internal.l.f(r42, "cameraState.padding");
        r22.b(r32, r42, r52, r7, r9);
        goto L4
    }

    public final void b(int r32) {
        if (r32 == this.f1003b) goto L21;
        this.f1003b = r32;
        int r33 = AbstractC1756i.e(r32);
        LinkedHashMap r02 = this.f1005d;
        if (r33 != 0) goto L7;
        Iterator r34 = r02.values().iterator();
    L17:
        if (r34.hasNext() == false) goto L34;
        l r03 = (l) r34.next();
        if ((r03 instanceof d) == false) goto L17;
        ((d) r03).onStart();
        goto L17
    L34:
        return;
    L7:
        if (r33 != 1) goto L32;
        Iterator r35 = r02.values().iterator();
    L11:
        if (r35.hasNext() == false) goto L33;
        l r04 = (l) r35.next();
        if ((r04 instanceof d) == false) goto L11;
        ((d) r04).onStop();
        goto L11
    L33:
        return;
    L32:
        return;
    }
}
