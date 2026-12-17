package androidx.lifecycle;

/* renamed from: androidx.lifecycle.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0704u {

    /* renamed from: a, reason: collision with root package name */
    public EnumC0699o f9408a;

    /* renamed from: b, reason: collision with root package name */
    public r f9409b;

    public final void a(InterfaceC0703t r42, EnumC0698n r52) {
        EnumC0699o r02 = r52.a();
        EnumC0699o r12 = this.f9408a;
        kotlin.jvm.internal.l.g(r12, "state1");
        if (r02.compareTo(r12) >= 0) goto L5;
        r12 = r02;
    L5:
        this.f9408a = r12;
        this.f9409b.e(r42, r52);
        this.f9408a = r02;
    }
}
