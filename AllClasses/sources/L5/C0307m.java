package L5;

import o5.C1514n;
import s5.InterfaceC1696j;

/* renamed from: L5.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0307m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3613a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3614b;

    public /* synthetic */ C0307m(Object r12, int r22) {
        this.f3613a = r22;
        this.f3614b = r12;
    }

    @Override // B5.f
    public final Object invoke(Object r22, Object r32, Object r42) {
        Throwable r23 = (Throwable) r22;
        switch(this.f3613a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        C1514n r33 = (C1514n) r32;
        InterfaceC1696j r43 = (InterfaceC1696j) r42;
        ((U5.h) this.f3614b).b();
        return C1514n.f14137a;
    L6:
        InterfaceC1696j r44 = (InterfaceC1696j) r42;
        ((D3.m) this.f3614b).invoke(r23);
        return C1514n.f14137a;
    }
}
