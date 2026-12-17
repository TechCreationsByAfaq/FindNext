package e0;

import A.AbstractC0028w;

/* renamed from: e0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1000k implements InterfaceC1006q {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1006q f11163a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1006q f11164b;

    public C1000k(InterfaceC1006q r12, InterfaceC1006q r22) {
        this.f11163a = r12;
        this.f11164b = r22;
    }

    @Override // e0.InterfaceC1006q
    public final boolean b(B5.c r22) {
        if (this.f11163a.b(r22) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.f11164b.b(r22) == false) goto L7;
        return true;
    }

    @Override // e0.InterfaceC1006q
    public final /* synthetic */ InterfaceC1006q e(InterfaceC1006q r12) {
        return S0.r.d(this, r12);
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof C1000k) == false) goto L9;
        C1000k r33 = (C1000k) r32;
        InterfaceC1006q r02 = r33.f11163a;
        if (kotlin.jvm.internal.l.c(this.f11163a, r02) == false) goto L9;
        if (kotlin.jvm.internal.l.c(this.f11164b, r33.f11164b) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f11163a.hashCode();
        return (this.f11164b.hashCode() * 31) + r02;
    }

    @Override // e0.InterfaceC1006q
    public final Object i(Object r22, B5.e r32) {
        Object r23 = this.f11163a.i(r22, r32);
        return this.f11164b.i(r23, r32);
    }

    public final String toString() {
        return AbstractC0028w.q(new StringBuilder("["), (String) i("", C0999j.f11162a), ']');
    }
}
