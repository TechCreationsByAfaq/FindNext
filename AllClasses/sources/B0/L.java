package B0;

import D0.InterfaceC0141x;
import e0.AbstractC1005p;

/* loaded from: classes.dex */
public final class L extends AbstractC1005p implements InterfaceC0141x {

    /* renamed from: s, reason: collision with root package name */
    public B5.c f419s;

    /* renamed from: t, reason: collision with root package name */
    public long f420t;

    @Override // D0.InterfaceC0141x
    public final /* synthetic */ void d0(InterfaceC0066p r12) {
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return true;
    }

    @Override // D0.InterfaceC0141x
    public final void p(long r32) {
        if (Y0.j.a(this.f420t, r32) == true) goto L6;
        this.f419s.invoke(new Y0.j(r32));
        this.f420t = r32;
        return;
    }
}
