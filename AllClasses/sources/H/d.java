package H;

import android.os.Build;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f2759a = false;

    static {
        if (Build.VERSION.SDK_INT < 34) goto L5;
        boolean r02 = true;
    L6:
        f2759a = r02;
        return;
    L5:
        r02 = false;
        goto L6
    }
}
