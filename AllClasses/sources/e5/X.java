package e5;

import c5.AbstractC0819g;
import c5.C0810D;
import c5.C0815c;
import l5.C1326r;

/* loaded from: classes.dex */
public final class X implements InterfaceC1088w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11548a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11549b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11550c;

    public X(c5.j0 r32, EnumC1082u r42) {
        this.f11548a = 0;
        v0.c.p("error must not be OK", !r32.e());
        this.f11549b = r32;
        this.f11550c = r42;
    }

    @Override // c5.InterfaceC0809C
    public final C0810D b() {
        switch(this.f11548a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return ((Z0) this.f11550c).b();
    L7:
        throw new UnsupportedOperationException("Not a real transport");
    }

    @Override // e5.InterfaceC1088w
    public final InterfaceC1079t c(C.G r7, c5.Z r8, C0815c r9, AbstractC0819g[] r10) {
        Object r02 = this.f11550c;
        Object r12 = this.f11549b;
        switch(this.f11548a) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        C0815c r22 = C0815c.f9934i;
        v0.c.t(r9, "callOptions cannot be null");
        boolean r32 = false;
        AbstractC0819g r13 = ((C1326r) r12).a(new Y2.b(r9, 0, false), r8);
        if (r10[r10.length - 1] != AbstractC1033d0.f11639o) goto L7;
        r32 = true;
    L7:
        v0.c.z("lb tracer already assigned", r32);
        r10[r10.length - 1] = r13;
        return ((Z0) r02).c(r7, r8, r9, r10);
    L10:
        return new W((c5.j0) r12, (EnumC1082u) r02, r10);
    }

    public X(C1326r r22, Z0 r32) {
        this.f11548a = 1;
        this.f11549b = r22;
        this.f11550c = r32;
    }
}
