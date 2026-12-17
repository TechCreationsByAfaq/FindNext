package l0;

import android.graphics.Path;
import android.graphics.PathMeasure;

/* renamed from: l0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1282j {

    /* renamed from: a, reason: collision with root package name */
    public final PathMeasure f13054a;

    public C1282j(PathMeasure r12) {
        this.f13054a = r12;
    }

    public final void a(float r32, float r42, C1281i r52) {
        if ((r52 instanceof C1281i) == false) goto L7;
        Path r53 = r52.f13051a;
        this.f13054a.getSegment(r32, r42, r53, true);
        return;
    L7:
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }
}
