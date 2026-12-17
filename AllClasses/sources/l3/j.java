package l3;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public enum j extends Enum implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public static final j f13107a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ j[] f13108b = null;

    static {
        j r12 = new j("INSTANCE", 0);
        f13107a = r12;
        f13108b = new j[]{r12};
    }

    public static j valueOf(String r12) {
        return (j) Enum.valueOf(j.class, r12);
    }

    public static j[] values() {
        return (j[]) f13108b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r12) {
        r12.run();
    }
}
