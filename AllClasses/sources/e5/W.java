package e5;

import c5.AbstractC0819g;

/* loaded from: classes.dex */
public final class W extends C1037e1 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f11541b;

    /* renamed from: c, reason: collision with root package name */
    public final c5.j0 f11542c;

    /* renamed from: d, reason: collision with root package name */
    public final EnumC1082u f11543d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0819g[] f11544e;

    public W(c5.j0 r32, EnumC1082u r42, AbstractC0819g[] r52) {
        v0.c.p("error must not be OK", !r32.e());
        this.f11542c = r32;
        this.f11543d = r42;
        this.f11544e = r52;
    }

    @Override // e5.C1037e1, e5.InterfaceC1079t
    public final void e(InterfaceC1085v r6) {
        v0.c.z("already started", !this.f11541b);
        this.f11541b = true;
        AbstractC0819g[] r02 = this.f11544e;
        int r12 = r02.length;
        int r22 = 0;
    L3:
        c5.j0 r32 = this.f11542c;
        if (r22 >= r12) goto L6;
        r02[r22].m(r32);
        r22 = r22 + 1;
        goto L3
    L6:
        r6.e(r32, this.f11543d, new c5.Z());
    }

    @Override // e5.C1037e1, e5.InterfaceC1079t
    public final void h(S.P0 r32) {
        r32.b(this.f11542c, "error");
        r32.b(this.f11543d, "progress");
    }

    public W(c5.j0 r22, AbstractC0819g[] r32) {
        this(r22, EnumC1082u.f11816a, r32);
    }
}
