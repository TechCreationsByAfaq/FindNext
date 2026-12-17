package R4;

import Q4.p;
import Q4.t;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class f extends e {

    /* renamed from: f, reason: collision with root package name */
    public final p f6284f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f6285l;

    public f(p r22) {
        l.g(r22, "indicatorBearingChangedListener");
        super(b.f6273b);
        this.f6284f = r22;
        this.f6285l = true;
    }

    @Override // R4.e
    public final void d(float r22, Object r32) {
        double r23 = ((Number) r32).doubleValue();
        if (this.f6285l == false) goto L9;
        t r02 = this.f6282c;
        if (r02 == null) goto L7;
        r02.k(r23);
    L7:
        this.f6284f.a();
        return;
    }
}
