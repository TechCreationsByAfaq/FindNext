package R4;

import Q4.q;
import Q4.t;
import d4.AbstractC0984a;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: f, reason: collision with root package name */
    public final q f6274f;

    /* renamed from: l, reason: collision with root package name */
    public int f6275l;

    /* renamed from: m, reason: collision with root package name */
    public int f6276m;

    public c(q r22) {
        l.g(r22, "accuracyRadiusChangedListener");
        super(b.f6273b);
        this.f6274f = r22;
        this.f6275l = -16776961;
        this.f6276m = -16776961;
    }

    @Override // R4.e
    public final void d(float r32, Object r42) {
        double r33 = ((Number) r42).doubleValue();
        if (this.f6283d == false) goto L11;
        float r34 = AbstractC0984a.p(0.0f, (float) r33);
        t r43 = this.f6282c;
        if (r43 == null) goto L7;
        r43.l(r34);
    L7:
        t r35 = this.f6282c;
        if (r35 == null) goto L10;
        r35.c(this.f6275l, this.f6276m);
    L10:
        this.f6274f.a();
        return;
    L11:
        t r36 = this.f6282c;
        if (r36 == null) goto L16;
        r36.l(0.0f);
        return;
    }
}
