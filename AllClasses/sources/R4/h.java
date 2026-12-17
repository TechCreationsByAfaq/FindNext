package R4;

import Q4.t;
import android.view.animation.Interpolator;
import d4.AbstractC0984a;
import kotlin.jvm.internal.l;
import t1.AbstractC1709a;

/* loaded from: classes.dex */
public final class h extends e {

    /* renamed from: o, reason: collision with root package name */
    public static final Interpolator f6287o = null;

    /* renamed from: f, reason: collision with root package name */
    public final float f6288f;

    /* renamed from: l, reason: collision with root package name */
    public double f6289l;

    /* renamed from: m, reason: collision with root package name */
    public int f6290m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f6291n;

    static {
        Interpolator r02 = AbstractC1709a.b(0.0f, 0.0f, 0.25f, 1.0f);
        l.f(r02, "create(\n      0.0f,\n    …  0.25f,\n      1.0f\n    )");
        f6287o = r02;
    }

    public h(float r52) {
        super(b.f6273b);
        this.f6288f = r52;
        this.f6289l = r52 * 10.0d;
        this.f6290m = -16776961;
        this.f6291n = true;
        setDuration(3000);
        setRepeatMode(1);
        setRepeatCount(-1);
        setInterpolator(f6287o);
    }

    @Override // R4.e
    public final void d(float r7, Object r8) {
        double r02 = ((Number) r8).doubleValue();
        float r22 = 0.0f;
        float r32 = 1.0f;
        if (this.f6291n == false) goto L5;
        r32 = AbstractC0984a.v(1.0f - ((float) (r02 / this.f6289l)), 0.0f, 1.0f);
    L5:
        t r82 = this.f6282c;
        if (r82 == null) goto L13;
        int r42 = this.f6290m;
        float r03 = (float) r02;
        if (r7 <= 0.1f) goto L11;
        r22 = r32;
    L11:
        r82.j(r42, r03, Float.valueOf(r22));
        return;
    }

    public final void f() {
        if (this.f6289l > 0.0d) goto L6;
        this.f6289l = this.f6288f * 10.0d;
    L6:
        if (isRunning() == true) goto L8;
        a(new Double[]{Double.valueOf(0.0d), Double.valueOf(this.f6289l)}, null);
    L8:
        addListener(new D4.f(this, 2));
    }
}
