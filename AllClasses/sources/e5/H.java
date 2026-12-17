package e5;

import B3.RunnableC0078c;
import c5.AbstractC0834w;
import com.google.protobuf.AbstractC0891a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class H extends AbstractC0834w {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0834w f11286a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f11287b;

    /* renamed from: c, reason: collision with root package name */
    public List f11288c;

    public H(AbstractC0834w r22) {
        this.f11288c = new ArrayList();
        this.f11286a = r22;
    }

    @Override // c5.AbstractC0834w
    public final void g(c5.j0 r32, c5.Z r42) {
        q(new c5.m0(this, r32, r42, 3));
    }

    @Override // c5.AbstractC0834w
    public final void i(c5.Z r32) {
        if (this.f11287b == false) goto L5;
        this.f11286a.i(r32);
        return;
    L5:
        q(new D(3, this, r32));
    }

    @Override // c5.AbstractC0834w
    public final void j(AbstractC0891a r32) {
        if (this.f11287b == false) goto L5;
        this.f11286a.j(r32);
        return;
    L5:
        q(new D(4, this, r32));
    }

    @Override // c5.AbstractC0834w
    public final void k() {
        if (this.f11287b == false) goto L5;
        this.f11286a.k();
        return;
    L5:
        q(new RunnableC0078c(this, 9));
    }

    public final void q(Runnable r22) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f11287b == true) goto L10;
        this.f11288c.add(r22);     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
        r22.run();
    }
}
