package T0;

import B.O;
import android.os.Build;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final c f6864a = null;

    static {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        c r02 = new O(13);
    L6:
        f6864a = r02;
        return;
    L5:
        r02 = new Z3.a(6);
        goto L6
    }
}
