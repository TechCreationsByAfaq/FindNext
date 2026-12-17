package F4;

import android.graphics.PointF;
import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.PlatformEventInfo;
import com.mapbox.maps.PlatformEventType;
import com.mapbox.maps.ScreenCoordinate;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import l4.C1304c;
import o5.C1514n;

/* loaded from: classes.dex */
public final class e extends m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2285a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f2286b;

    public /* synthetic */ e(f r12, int r22) {
        this.f2285a = r22;
        this.f2286b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r9) {
        C1514n r02 = C1514n.f14137a;
        f r12 = this.f2286b;
        switch(this.f2285a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        l.g((InteractionContext) r9, "it");
        int r92 = f.f2287t;
        r12.g();
        return r02;
    L6:
        l.g((InteractionContext) r9, "it");
        if (r12.f2291d == null) goto L9;
        C1304c r22 = r12.f2296k;
        PointF r32 = r22.f13143n;
        ScreenCoordinate r93 = new ScreenCoordinate(r32.x, r32.y);
        r22.f13141l.size();
        r12.g();
        r12.f2290c.dispatch(new PlatformEventInfo(PlatformEventType.DRAG_END, r93));
    L9:
        return r02;
    }
}
