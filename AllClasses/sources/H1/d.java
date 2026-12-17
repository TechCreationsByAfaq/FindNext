package H1;

import D1.InterfaceC0152i;
import O5.InterfaceC0382h;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class d implements InterfaceC0152i {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0152i f2770a;

    public d(InterfaceC0152i r12) {
        this.f2770a = r12;
    }

    @Override // D1.InterfaceC0152i
    public final Object a(B5.e r32, AbstractC1789i r42) {
        c r02 = new c(r32, null);
        return this.f2770a.a(r02, r42);
    }

    @Override // D1.InterfaceC0152i
    public final InterfaceC0382h b() {
        return this.f2770a.b();
    }
}
