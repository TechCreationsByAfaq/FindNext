package E0;

import b0.C0723k;
import b0.InterfaceC0721i;
import b0.InterfaceC0722j;

/* loaded from: classes.dex */
public final class D0 implements InterfaceC0722j {

    /* renamed from: a, reason: collision with root package name */
    public final D4.l f1798a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0723k f1799b;

    public D0(C0723k r12, D4.l r22) {
        this.f1798a = r22;
        this.f1799b = r12;
    }

    @Override // b0.InterfaceC0722j
    public final boolean b(Object r22) {
        return this.f1799b.b(r22);
    }

    @Override // b0.InterfaceC0722j
    public final Object c(String r22) {
        return this.f1799b.c(r22);
    }

    @Override // b0.InterfaceC0722j
    public final InterfaceC0721i d(String r22, B5.a r32) {
        return this.f1799b.d(r22, r32);
    }
}
