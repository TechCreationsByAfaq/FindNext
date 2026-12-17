package D0;

import j0.InterfaceC1220i;

/* renamed from: D0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0125g implements InterfaceC1220i {

    /* renamed from: a, reason: collision with root package name */
    public static final C0125g f1268a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f1269b;

    static {
        f1268a = new C0125g();
    }

    @Override // j0.InterfaceC1220i
    public final boolean a() {
        Boolean r02 = f1269b;
        if (r02 != null) goto L5;
        D5.b.Q("canFocus is read before it is written");
        throw null;
    L5:
        return r02.booleanValue();
    }

    @Override // j0.InterfaceC1220i
    public final /* synthetic */ void b(E0.r r12) {
    }

    @Override // j0.InterfaceC1220i
    public final void c(boolean r12) {
        f1269b = Boolean.valueOf(r12);
    }

    @Override // j0.InterfaceC1220i
    public final /* synthetic */ void d(E0.r r12) {
    }
}
