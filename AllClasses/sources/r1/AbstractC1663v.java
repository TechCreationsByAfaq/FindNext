package r1;

import android.view.VelocityTracker;

/* renamed from: r1.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1663v {
    public static float a(VelocityTracker r02, int r12) {
        return r02.getAxisVelocity(r12);
    }

    public static float b(VelocityTracker r02, int r12, int r22) {
        return r02.getAxisVelocity(r12, r22);
    }

    public static boolean c(VelocityTracker r02, int r12) {
        return r02.isAxisSupported(r12);
    }
}
