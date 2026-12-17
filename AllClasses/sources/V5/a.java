package V5;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class a implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public static final a f7138a = null;

    static {
        f7138a = new a();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r12) {
        r12.run();
    }
}
