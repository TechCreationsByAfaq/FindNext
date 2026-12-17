package A;

import B0.InterfaceC0063m;
import java.util.List;
import p5.C1554t;

/* renamed from: A.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0018l implements B0.F {

    /* renamed from: b, reason: collision with root package name */
    public static final C0018l f154b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0018l f155c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f156a;

    static {
        f154b = new C0018l(0);
        f155c = new C0018l(1);
    }

    public /* synthetic */ C0018l(int r12) {
        this.f156a = r12;
    }

    @Override // B0.F
    public final /* synthetic */ int c(InterfaceC0063m r22, List r32, int r42) {
        int r02 = this.f156a;
        return AbstractC0028w.e(this, r22, r32, r42);
    }

    @Override // B0.F
    public final /* synthetic */ int d(InterfaceC0063m r22, List r32, int r42) {
        int r02 = this.f156a;
        return AbstractC0028w.h(this, r22, r32, r42);
    }

    @Override // B0.F
    public final /* synthetic */ int e(InterfaceC0063m r22, List r32, int r42) {
        int r02 = this.f156a;
        return AbstractC0028w.k(this, r22, r32, r42);
    }

    @Override // B0.F
    public final B0.G i(B0.H r32, List r42, long r52) {
        switch(this.f156a) {
            case 0: goto L14;
            default: goto L4;
        };
    L4:
        int r02 = 0;
        if (Y0.a.f(r52) == false) goto L7;
        int r43 = Y0.a.h(r52);
    L9:
        if (Y0.a.e(r52) == false) goto L12;
        r02 = Y0.a.g(r52);
    L12:
        return r32.i(r43, r02, C1554t.f14915a, C0017k.f149f);
    L7:
        r43 = 0;
        goto L9
    L14:
        return r32.i(Y0.a.j(r52), Y0.a.i(r52), C1554t.f14915a, C0017k.f145b);
    }

    @Override // B0.F
    public final /* synthetic */ int j(InterfaceC0063m r22, List r32, int r42) {
        int r02 = this.f156a;
        return AbstractC0028w.b(this, r22, r32, r42);
    }
}
