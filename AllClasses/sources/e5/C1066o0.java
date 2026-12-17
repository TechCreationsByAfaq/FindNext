package e5;

import B3.C0092q;
import c5.AbstractC0819g;
import c5.C0815c;

/* renamed from: e5.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1066o0 extends Y {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1020A f11746a;

    /* renamed from: b, reason: collision with root package name */
    public final C0092q f11747b;

    public C1066o0(InterfaceC1020A r12, C0092q r22) {
        this.f11746a = r12;
        this.f11747b = r22;
    }

    @Override // e5.InterfaceC1088w
    public final InterfaceC1079t c(C.G r22, c5.Z r32, C0815c r42, AbstractC0819g[] r52) {
        return new C1063n0(this, this.f11746a.c(r22, r32, r42, r52));
    }

    @Override // e5.Y
    public final InterfaceC1020A g() {
        return this.f11746a;
    }
}
