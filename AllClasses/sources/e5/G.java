package e5;

import c5.AbstractC0834w;

/* loaded from: classes.dex */
public final class G extends AbstractRunnableC1022C {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11248c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0834w f11249d;

    /* renamed from: e, reason: collision with root package name */
    public final c5.j0 f11250e;

    public G(N0 r22, AbstractC0834w r32, c5.j0 r42) {
        this.f11248c = 0;
        super(r22.f11352c, 0);
        this.f11249d = r32;
        this.f11250e = r42;
    }

    @Override // e5.AbstractRunnableC1022C
    public final void b() {
        switch(this.f11248c) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        c5.Z r02 = new c5.Z();
        this.f11249d.g(this.f11250e, r02);
        return;
    L6:
        c5.Z r03 = new c5.Z();
        this.f11249d.g(this.f11250e, r03);
    }

    public G(H0 r22, AbstractC0834w r32, c5.j0 r42) {
        this.f11248c = 1;
        this.f11249d = r32;
        this.f11250e = r42;
        super(r22.f11293e, 0);
    }
}
