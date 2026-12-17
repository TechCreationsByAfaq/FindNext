package E0;

import android.view.MotionEvent;

/* loaded from: classes.dex */
public final class P0 {

    /* renamed from: a, reason: collision with root package name */
    public static final P0 f1919a = null;

    static {
        f1919a = new P0();
    }

    public final boolean a(MotionEvent r32, int r42) {
        float r02 = r1.i0.a(r32, r42);
        if (Float.isInfinite(r02) == false) goto L5;
    L11:
        return false;
    L5:
        if (Float.isNaN(r02) == true) goto L11;
        float r33 = r1.i0.k(r32, r42);
        if (Float.isInfinite(r33) == true) goto L11;
        if (Float.isNaN(r33) == true) goto L11;
        return true;
    }
}
