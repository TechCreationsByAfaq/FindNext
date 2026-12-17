package Y5;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class y extends e {

    /* renamed from: m, reason: collision with root package name */
    public final Socket f7594m;

    public y(Socket r12) {
        this.f7594m = r12;
    }

    @Override // Y5.e
    public final void k() {
        Socket r12 = this.f7594m;
        r12.close();     // Catch: AssertionError -> L5 Exception -> L10
    L16:
        return;
    L5:
        e = move-exception;
        if (AbstractC0551b.f(e) == false) goto L9;
        q.f7575a.log(Level.WARNING, "Failed to close timed out socket " + r12, e);
        return;
    L9:
        throw e;
    L10:
        e = move-exception;
        q.f7575a.log(Level.WARNING, "Failed to close timed out socket " + r12, e);
    }

    public final IOException l(IOException r32) {
        SocketTimeoutException r02 = new SocketTimeoutException("timeout");
        if (r32 == null) goto L5;
        r02.initCause(r32);
    L5:
        return r02;
    }
}
