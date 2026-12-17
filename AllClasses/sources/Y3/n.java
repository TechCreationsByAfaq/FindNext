package Y3;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public enum n extends Enum implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public static final n f7515a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ n[] f7516b = null;

    static {
        n r12 = new n("INSTANCE", 0);
        f7515a = r12;
        f7516b = new n[]{r12};
    }

    public static n[] values() {
        return (n[]) f7516b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r22) {
        f.a().f7499a.post(r22);
    }
}
