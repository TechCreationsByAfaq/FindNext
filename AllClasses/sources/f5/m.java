package f5;

import c5.j0;
import c5.p0;
import e5.C1098z0;
import h5.EnumC1144a;
import java.io.IOException;
import java.util.Map;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f12041a;

    /* renamed from: b, reason: collision with root package name */
    public final h5.h f12042b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12043c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f12044d;

    public m(n r22, h5.h r32) {
        this.f12044d = r22;
        this.f12041a = new p0(Level.FINE);
        this.f12043c = true;
        this.f12042b = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String r02 = Thread.currentThread().getName();
        Thread.currentThread().setName("OkHttpClientTransport");
    L63:
    L9:
        th = move-exception;
        n r32 = this.f12044d;     // Catch: Throwable -> L48
        EnumC1144a r42 = EnumC1144a.f12242c;     // Catch: Throwable -> L48
        j0 r22 = j0.f9991m.g("error in frame handler").f(th);     // Catch: Throwable -> L48
        Map r52 = n.f12045P;     // Catch: Throwable -> L48
        r32.u(0, r42, r22);     // Catch: Throwable -> L48
        this.f12042b.close();     // Catch: RuntimeException -> L37 IOException -> L39
    L46:
        n r12 = this.f12044d;
    L30:
        r12.f12065h.r();
        Thread.currentThread().setName(r02);
        return;
    L39:
        e = move-exception;
        n.f12046Q.log(Level.INFO, "Exception closing frame reader", e);
    L37:
        e = move-exception;
        if ("bio == null".equals(e.getMessage()) == true) goto L46;
        throw e;
    L48:
        th = move-exception;
        this.f12042b.close();     // Catch: RuntimeException -> L51 IOException -> L53
    L59:
        this.f12044d.f12065h.r();
        Thread.currentThread().setName(r02);
        throw th;
    L53:
        e = move-exception;
        n.f12046Q.log(Level.INFO, "Exception closing frame reader", e);
    L51:
        e = move-exception;
        if ("bio == null".equals(e.getMessage()) == true) goto L59;
        throw e;
    L5:
        if (this.f12042b.b(this) == false) goto L11;
        C1098z0 r23 = this.f12044d.f12052F;     // Catch: Throwable -> L9
        if (r23 == null) goto L63;
        r23.a();     // Catch: Throwable -> L9
        goto L63
    L11:
        Object r24 = this.f12044d.f12067k;     // Catch: Throwable -> L9
        monitor-enter(r24);     // Catch: Throwable -> L9
        j0 r33 = this.f12044d.f12078v;     // Catch: Throwable -> L31
        monitor-exit(r24);     // Catch: Throwable -> L31
        if (r33 != null) goto L17;
        r33 = j0.f9992n.g("End of stream or IOException");     // Catch: Throwable -> L9
    L17:
        this.f12044d.u(0, EnumC1144a.f12243d, r33);     // Catch: Throwable -> L9
        this.f12042b.close();     // Catch: RuntimeException -> L20 IOException -> L22
    L29:
        r12 = this.f12044d;
        goto L30
    L22:
        e = move-exception;
        n.f12046Q.log(Level.INFO, "Exception closing frame reader", e);
    L20:
        e = move-exception;
        if ("bio == null".equals(e.getMessage()) == true) goto L29;
        throw e;
    L31:
        th = move-exception;
        throw th;     // Catch: Throwable -> L9
    }
}
