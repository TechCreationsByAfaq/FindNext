package v;

import android.os.Build;

/* loaded from: classes.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final K0.u f15996a = null;

    static {
        f15996a = new K0.u("MagnifierPositionInRoot");
    }

    public static boolean a() {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        return true;
    L5:
        return false;
    }
}
