package c5;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* renamed from: c5.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0825m {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0826n f10010a = null;

    static {
        AtomicReference r02 = new AtomicReference();
        AbstractC0826n r12 = (AbstractC0826n) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(AbstractC0826n.class).getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L5 ClassNotFoundException -> L7
    L12:
        f10010a = r12;
        Throwable r03 = (Throwable) r02.get();
        if (r03 == null) goto L18;
        C0827o.f10019a.log(Level.FINE, "Storage override doesn't exist. Using default", r03);
        return;
    L18:
        return;
    L7:
        e = move-exception;
        r02.set(e);
        r12 = new r0();
    L5:
        e = move-exception;
        throw new RuntimeException("Storage override failed to initialize", e);
    }
}
