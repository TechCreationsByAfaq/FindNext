package U5;

import C.y;
import D3.m;
import L5.C0307m;
import L5.C0309n;
import L5.InterfaceC0305l;
import L5.N0;
import Q5.r;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.C1514n;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class c implements InterfaceC0305l, N0 {

    /* renamed from: a, reason: collision with root package name */
    public final C0309n f7060a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f7061b;

    public c(d r12, C0309n r22) {
        this.f7061b = r12;
        this.f7060a = r22;
    }

    @Override // L5.N0
    public final void a(r r22, int r32) {
        this.f7060a.a(r22, r32);
    }

    @Override // L5.InterfaceC0305l
    public final boolean f(Throwable r22) {
        return this.f7060a.f(r22);
    }

    @Override // s5.InterfaceC1690d
    public final InterfaceC1696j getContext() {
        return this.f7060a.f3620e;
    }

    @Override // L5.InterfaceC0305l
    public final void j(Object r52, B5.f r6) {
        C1514n r53 = C1514n.f14137a;
        AtomicReferenceFieldUpdater r62 = d.g;
        d r02 = this.f7061b;
        r62.set(r02, null);
        m r63 = new m(2, r02, this);
        C0309n r03 = this.f7060a;
        r03.B(r53, r03.f3563c, new C0307m(r63, 0));
    }

    @Override // L5.InterfaceC0305l
    public final y m(Object r32, B5.f r42) {
        final d r02 = this.f7061b;
        B5.f r43 = new b(r02, this);
        C0309n r12 = this.f7060a;
        y r33 = r12.E((C1514n) r32, r43);
        if (r33 == null) goto L5;
        d.g.set(r02, null);
    L5:
        return r33;
    }

    @Override // L5.InterfaceC0305l
    public final void o(Object r22) {
        this.f7060a.o(r22);
    }

    @Override // s5.InterfaceC1690d
    public final void resumeWith(Object r22) {
        this.f7060a.resumeWith(r22);
    }
}
