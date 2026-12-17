package S;

import java.util.concurrent.CancellationException;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class O implements InterfaceC0496t0 {

    /* renamed from: a, reason: collision with root package name */
    public final B5.e f6383a;

    /* renamed from: b, reason: collision with root package name */
    public final Q5.c f6384b;

    /* renamed from: c, reason: collision with root package name */
    public L5.D0 f6385c;

    public O(InterfaceC1696j r12, B5.e r22) {
        this.f6383a = r22;
        this.f6384b = L5.F.b(r12);
    }

    @Override // S.InterfaceC0496t0
    public final void a() {
        L5.D0 r02 = this.f6385c;
        if (r02 == null) goto L5;
        CancellationException r22 = new CancellationException("Old job was still running!");
        r22.initCause(null);
        r02.cancel(r22);
    L5:
        B5.e r23 = this.f6383a;
        this.f6385c = L5.F.x(this.f6384b, null, r23, 3);
    }

    @Override // S.InterfaceC0496t0
    public final void b() {
        L5.D0 r02 = this.f6385c;
        if (r02 == null) goto L5;
        r02.r(new P5.o());
    L5:
        this.f6385c = null;
    }

    @Override // S.InterfaceC0496t0
    public final void c() {
        L5.D0 r02 = this.f6385c;
        if (r02 == null) goto L5;
        r02.r(new P5.o());
    L5:
        this.f6385c = null;
    }
}
