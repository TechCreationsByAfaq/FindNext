package S;

/* loaded from: classes.dex */
public final class D implements InterfaceC0496t0 {

    /* renamed from: a, reason: collision with root package name */
    public final B5.c f6326a;

    /* renamed from: b, reason: collision with root package name */
    public E f6327b;

    public D(B5.c r12) {
        this.f6326a = r12;
    }

    @Override // S.InterfaceC0496t0
    public final void a() {
        F r02 = C0464d.f6419h;
        this.f6327b = (E) this.f6326a.invoke(r02);
    }

    @Override // S.InterfaceC0496t0
    public final void c() {
        E r02 = this.f6327b;
        if (r02 == null) goto L5;
        r02.a();
    L5:
        this.f6327b = null;
    }

    @Override // S.InterfaceC0496t0
    public final void b() {
    }
}
