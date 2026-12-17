package L5;

import A.AbstractC0028w;

/* loaded from: classes.dex */
public final class U implements InterfaceC0296g0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3569a;

    public U(boolean r12) {
        this.f3569a = r12;
    }

    @Override // L5.InterfaceC0296g0
    public final x0 c() {
        return null;
    }

    @Override // L5.InterfaceC0296g0
    public final boolean isActive() {
        return this.f3569a;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Empty{");
        if (this.f3569a == false) goto L5;
        String r12 = "Active";
    L7:
        return AbstractC0028w.q(r02, r12, '}');
    L5:
        r12 = "New";
        goto L7
    }
}
