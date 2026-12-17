package okhttp3.internal.platform.android;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class CloseGuard {

    /* renamed from: d, reason: collision with root package name */
    public static final Companion f14760d = null;

    /* renamed from: a, reason: collision with root package name */
    public final Method f14761a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f14762b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f14763c;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f14760d = new Companion(0);
    }

    public CloseGuard(Method r12, Method r22, Method r32) {
        this.f14761a = r12;
        this.f14762b = r22;
        this.f14763c = r32;
    }
}
