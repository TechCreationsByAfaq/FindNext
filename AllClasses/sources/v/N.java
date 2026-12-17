package v;

import C.C0110l;
import D0.AbstractC0124f;
import D0.InterfaceC0130l;
import e0.AbstractC1005p;

/* loaded from: classes.dex */
public final class N extends AbstractC1005p implements InterfaceC0130l, D0.f0 {

    /* renamed from: s, reason: collision with root package name */
    public B.w f15937s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f15938t;

    @Override // D0.f0
    public final void A() {
        kotlin.jvm.internal.x r02 = new kotlin.jvm.internal.x();
        AbstractC0124f.s(this, new C0110l(23, r02, this));
        B.w r03 = (B.w) r02.f12981a;
        if (this.f15938t == false) goto L12;
        B.w r12 = this.f15937s;
        if (r12 == null) goto L7;
        r12.b();
    L7:
        if (r03 == null) goto L9;
        r03.a();
    L10:
        this.f15937s = r03;
        return;
    L9:
        r03 = null;
        goto L10
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    @Override // e0.AbstractC1005p
    public final void o0() {
        B.w r02 = this.f15937s;
        if (r02 == null) goto L5;
        r02.b();
    L5:
        this.f15937s = null;
    }
}
