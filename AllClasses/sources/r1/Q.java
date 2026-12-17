package r1;

import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public abstract class Q {
    public static int a(ViewConfiguration r02, int r12, int r22, int r32) {
        return r02.getScaledMaximumFlingVelocity(r12, r22, r32);
    }

    public static int b(ViewConfiguration r02, int r12, int r22, int r32) {
        return r02.getScaledMinimumFlingVelocity(r12, r22, r32);
    }
}
