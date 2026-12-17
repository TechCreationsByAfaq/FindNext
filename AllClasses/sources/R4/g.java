package R4;

import Q4.o;
import Q4.t;
import com.mapbox.geojson.Point;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class g extends e {

    /* renamed from: f, reason: collision with root package name */
    public final o f6286f;

    public g(o r22) {
        l.g(r22, "indicatorPositionChangedListener");
        super(b.f6272a);
        this.f6286f = r22;
    }

    @Override // R4.e
    public final void d(float r12, Object r22) {
        Point r23 = (Point) r22;
        l.g(r23, "value");
        t r13 = this.f6282c;
        if (r13 == null) goto L5;
        r13.q(r23);
    L5:
        this.f6286f.a(r23);
    }
}
