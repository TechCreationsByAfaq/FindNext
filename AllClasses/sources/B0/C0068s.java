package B0;

import A.AbstractC0028w;
import D0.InterfaceC0142y;
import e0.AbstractC1005p;

/* renamed from: B0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0068s extends AbstractC1005p implements InterfaceC0142y {

    /* renamed from: s, reason: collision with root package name */
    public B5.f f475s;

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int a(D0.Q r12, E r22, int r32) {
        return AbstractC0028w.l(this, r12, r22, r32);
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int d(D0.Q r12, E r22, int r32) {
        return AbstractC0028w.i(this, r12, r22, r32);
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int f(D0.Q r12, E r22, int r32) {
        return AbstractC0028w.f(this, r12, r22, r32);
    }

    @Override // D0.InterfaceC0142y
    public final G g(H r32, E r42, long r52) {
        return (G) this.f475s.invoke(r32, r42, new Y0.a(r52));
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int h(D0.Q r12, E r22, int r32) {
        return AbstractC0028w.c(this, r12, r22, r32);
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.f475s + ')';
    }
}
