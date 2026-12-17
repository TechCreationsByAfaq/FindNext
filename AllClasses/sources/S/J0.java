package S;

import O5.InterfaceC0383i;
import o5.C1514n;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public final class J0 implements InterfaceC0383i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6350a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0475i0 f6351b;

    public /* synthetic */ J0(C0475i0 r12, int r22) {
        this.f6350a = r22;
        this.f6351b = r12;
    }

    @Override // O5.InterfaceC0383i
    public final Object b(Object r12, InterfaceC1690d r22) {
        switch(this.f6350a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        this.f6351b.setValue(r12);
        return C1514n.f14137a;
    L6:
        this.f6351b.setValue(r12);
        return C1514n.f14137a;
    }
}
