package t1;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* renamed from: t1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1709a {
    public static Interpolator a(float r12, float r22) {
        return new PathInterpolator(r12, r22);
    }

    public static Interpolator b(float r12, float r22, float r32, float r42) {
        return new PathInterpolator(r12, r22, r32, r42);
    }

    public static Interpolator c(Path r12) {
        return new PathInterpolator(r12);
    }
}
