package N3;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f4217c = null;

    /* renamed from: a, reason: collision with root package name */
    public final Context f4218a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4219b;

    static {
        f4217c = new HashMap();
    }

    public q(Context r12, String r22) {
        this.f4218a = r12;
        this.f4219b = r22;
    }

    public final synchronized void a() {
        monitor-enter(this);
        this.f4218a.deleteFile(this.f4219b);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
