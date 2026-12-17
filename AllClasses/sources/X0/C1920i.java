package x0;

import java.util.concurrent.CancellationException;

/* renamed from: x0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1920i extends CancellationException {
    public C1920i(long r32) {
        super("Timed out waiting for " + r32 + " ms");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(AbstractC1925n.f16746b);
        return this;
    }
}
