package b3;

import java.util.concurrent.Executor;

/* renamed from: b3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0732a extends Enum implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0732a f9539a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC0732a[] f9540b = null;

    static {
        EnumC0732a r12 = new EnumC0732a("INSTANCE", 0);
        f9539a = r12;
        f9540b = new EnumC0732a[]{r12};
    }

    public static EnumC0732a valueOf(String r12) {
        return (EnumC0732a) Enum.valueOf(EnumC0732a.class, r12);
    }

    public static EnumC0732a[] values() {
        return (EnumC0732a[]) f9540b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r12) {
        r12.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
