package S;

import android.os.Looper;

/* renamed from: S.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0460b {

    /* renamed from: a, reason: collision with root package name */
    public static final long f6408a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f6409b = 0;

    static {
        I2.b.L(C0458a.f6404b);
        long r02 = Looper.getMainLooper().getThread().getId();     // Catch: Exception -> L5
    L6:
        f6408a = r02;
        return;
    L5:
        r02 = -1;
        goto L6
    }
}
