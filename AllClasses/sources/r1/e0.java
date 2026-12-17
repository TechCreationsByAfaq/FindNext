package r1;

import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    public float f15309a;

    /* renamed from: b, reason: collision with root package name */
    public final Interpolator f15310b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15311c;

    public e0(Interpolator r12, long r22) {
        this.f15310b = r12;
        this.f15311c = r22;
    }

    public long a() {
        return this.f15311c;
    }

    public float b() {
        Interpolator r02 = this.f15310b;
        if (r02 == null) goto L7;
        return r02.getInterpolation(this.f15309a);
    L7:
        return this.f15309a;
    }

    public void c(float r12) {
        this.f15309a = r12;
    }
}
