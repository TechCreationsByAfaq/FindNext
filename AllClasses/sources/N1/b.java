package N1;

import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public abstract class b implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f4126a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4127b;

    public b(float[] r22) {
        this.f4126a = r22;
        this.f4127b = 1.0f / (r22.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float r52) {
        if (r52 < 1.0f) goto L6;
        return 1.0f;
    L6:
        if (r52 > 0.0f) goto L8;
        return 0.0f;
    L8:
        float[] r02 = this.f4126a;
        int r12 = Math.min((int) ((r02.length - 1) * r52), r02.length - 2);
        float r32 = this.f4127b;
        float r53 = (r52 - (r12 * r32)) / r32;
        float r22 = r02[r12];
        return ((r02[r12 + 1] - r22) * r53) + r22;
    }
}
