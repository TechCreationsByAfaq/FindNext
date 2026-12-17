package S;

import s5.InterfaceC1696j;

/* renamed from: S.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0475i0 implements X, L5.D {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1696j f6446a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X f6447b;

    public C0475i0(X r12, InterfaceC1696j r22) {
        this.f6446a = r22;
        this.f6447b = r12;
    }

    @Override // L5.D
    public final InterfaceC1696j d() {
        return this.f6446a;
    }

    @Override // S.Q0
    public final Object getValue() {
        return this.f6447b.getValue();
    }

    @Override // S.X
    public final void setValue(Object r22) {
        this.f6447b.setValue(r22);
    }
}
