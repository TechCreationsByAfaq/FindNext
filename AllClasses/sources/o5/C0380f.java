package O5;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* renamed from: O5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0380f implements InterfaceC0382h {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0382h f4698a;

    public C0380f(InterfaceC0382h r12) {
        this.f4698a = r12;
    }

    @Override // O5.InterfaceC0382h
    public final Object k(InterfaceC0383i r32, InterfaceC1690d r42) {
        kotlin.jvm.internal.x r02 = new kotlin.jvm.internal.x();
        r02.f12981a = P5.c.f5608b;
        C0379e r12 = new C0379e(this, r02, r32);
        Object r33 = this.f4698a.k(r12, r42);
        if (r33 != EnumC1740a.f15587a) goto L6;
        return r33;
    L6:
        return C1514n.f14137a;
    }
}
