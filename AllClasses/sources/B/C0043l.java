package B;

import B0.AbstractC0056f;
import B0.W;
import C.C0114p;
import e0.InterfaceC1006q;

/* renamed from: B.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0043l implements C0.e {

    /* renamed from: d, reason: collision with root package name */
    public static final C0041j f349d = null;

    /* renamed from: a, reason: collision with root package name */
    public final C0114p f350a;

    /* renamed from: b, reason: collision with root package name */
    public final L3.c f351b;

    /* renamed from: c, reason: collision with root package name */
    public final Y0.k f352c;

    static {
        f349d = new C0041j();
    }

    public C0043l(C0114p r12, L3.c r22, Y0.k r32) {
        this.f350a = r12;
        this.f351b = r22;
        this.f352c = r32;
    }

    @Override // e0.InterfaceC1006q
    public final boolean b(B5.c r12) {
        return ((Boolean) r12.invoke(this)).booleanValue();
    }

    @Override // e0.InterfaceC1006q
    public final /* synthetic */ InterfaceC1006q e(InterfaceC1006q r12) {
        return S0.r.d(this, r12);
    }

    @Override // C0.e
    public final C0.g getKey() {
        return AbstractC0056f.f458a;
    }

    @Override // e0.InterfaceC1006q
    public final Object i(Object r12, B5.e r22) {
        return r22.invoke(r12, this);
    }

    public final boolean j(C0040i r42, int r52) {
        if (W.f(r52, 5) == false) goto L5;
        boolean r02 = true;
    L7:
        if (r02 == false) goto L10;
        boolean r03 = true;
    L21:
        if (r03 == false) goto L24;
        return false;
    L24:
        if (k(r52) == false) goto L30;
        if (r42.f345b >= (this.f350a.f846a.l() - 1)) goto L31;
        return true;
    L31:
        return false;
    L30:
        if (r42.f344a <= 0) goto L31;
        return true;
    L10:
        if (W.f(r52, 3) == false) goto L12;
        boolean r04 = true;
    L13:
        if (r04 == false) goto L16;
    L14:
        r03 = false;
        goto L21
    L16:
        if (W.f(r52, 1) == false) goto L18;
        boolean r05 = true;
    L19:
        if (r05 == true) goto L14;
        throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
    L18:
        r05 = W.f(r52, 2);
        goto L19
    L12:
        r04 = W.f(r52, 4);
        goto L13
    L5:
        r02 = W.f(r52, 6);
        goto L7
    }

    public final boolean k(int r52) {
        if (W.f(r52, 1) == false) goto L6;
    L30:
        return false;
    L6:
        if (W.f(r52, 2) == false) goto L9;
        return true;
    L9:
        if (W.f(r52, 5) == true) goto L30;
        if (W.f(r52, 6) == true) goto L35;
        boolean r12 = W.f(r52, 3);
        Y0.k r32 = this.f352c;
        if (r12 == false) goto L23;
        int r53 = r32.ordinal();
        if (r53 == 0) goto L30;
        if (r53 != 1) goto L21;
        return true;
    L21:
        throw new I0.f();
    L23:
        if (W.f(r52, 4) == false) goto L32;
        int r54 = r32.ordinal();
        if (r54 == 0) goto L33;
        if (r54 == 1) goto L30;
        throw new I0.f();
    L33:
        return true;
    L32:
        throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
    L35:
        return true;
    }

    @Override // C0.e
    public final Object getValue() {
        return this;
    }
}
