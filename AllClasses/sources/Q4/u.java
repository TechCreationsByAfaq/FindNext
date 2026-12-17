package Q4;

import android.animation.ValueAnimator;
import com.mapbox.geojson.Point;
import o5.C1514n;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5935a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f5936b;

    public /* synthetic */ u(v r12, int r22) {
        this.f5935a = r22;
        this.f5936b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r32) {
        switch(this.f5935a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        ValueAnimator r33 = (ValueAnimator) r32;
        kotlin.jvm.internal.l.g(r33, "$this$animateToBearing");
        r33.setDuration(0);
        r33.addListener(this.f5936b.j);
        return C1514n.f14137a;
    L6:
        Point r34 = (Point) r32;
        kotlin.jvm.internal.l.g(r34, "it");
        this.f5936b.f5942f = r34;
        return C1514n.f14137a;
    L8:
        this.f5936b.f5943h = ((Number) r32).doubleValue();
        return C1514n.f14137a;
    L10:
        this.f5936b.f5945k = ((Number) r32).doubleValue();
        return C1514n.f14137a;
    }
}
