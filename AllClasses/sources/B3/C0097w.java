package B3;

import c5.AbstractC0817e;
import c5.AbstractC0834w;
import c5.Z;
import c5.j0;
import com.google.protobuf.AbstractC0891a;

/* renamed from: B3.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0097w extends AbstractC0834w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B.K f673a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0817e[] f674b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A f675c;

    public C0097w(A r12, B.K r22, AbstractC0817e[] r32) {
        this.f675c = r12;
        this.f673a = r22;
        this.f674b = r32;
    }

    @Override // c5.AbstractC0834w
    public final void g(j0 r32, Z r42) {
        B.K r43 = this.f673a;     // Catch: Throwable -> L4
        RunnableC0081f r02 = new RunnableC0081f(1, r43, r32);     // Catch: Throwable -> L4
        ((C0077b) r43.f295c).a(r02);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        this.f675c.f510a.c(th);
    }

    @Override // c5.AbstractC0834w
    public final void i(Z r42) {
        B.K r02 = this.f673a;     // Catch: Throwable -> L4
        RunnableC0081f r12 = new RunnableC0081f(0, r02, r42);     // Catch: Throwable -> L4
        ((C0077b) r02.f295c).a(r12);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        this.f675c.f510a.c(th);
    }

    @Override // c5.AbstractC0834w
    public final void j(AbstractC0891a r6) {
        B.K r02 = this.f673a;     // Catch: Throwable -> L4
        int r12 = r02.f294b + 1;     // Catch: Throwable -> L4
        RunnableC0080e r32 = new RunnableC0080e(r02, r12, 0, r6);     // Catch: Throwable -> L4
        ((C0077b) r02.f295c).a(r32);     // Catch: Throwable -> L4
        r02.f294b = r12;     // Catch: Throwable -> L4
        this.f674b[0].c(1);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        this.f675c.f510a.c(th);
    }

    @Override // c5.AbstractC0834w
    public final void k() {
    }
}
