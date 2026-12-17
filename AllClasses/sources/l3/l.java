package l3;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public enum l extends Enum implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public static final l f13115a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Handler f13116b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ l[] f13117c = null;

    static {
        l r12 = new l("INSTANCE", 0);
        f13115a = r12;
        f13117c = new l[]{r12};
        f13116b = new Handler(Looper.getMainLooper());
    }

    public static l valueOf(String r12) {
        return (l) Enum.valueOf(l.class, r12);
    }

    public static l[] values() {
        return (l[]) f13117c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r22) {
        f13116b.post(r22);
    }
}
