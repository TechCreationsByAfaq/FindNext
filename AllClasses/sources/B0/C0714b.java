package b0;

import B.O;
import S.InterfaceC0496t0;
import S.Q;
import S0.E;
import T3.A;
import c0.o;

/* renamed from: b0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0714b implements InterfaceC0496t0 {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC0725m f9435a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0722j f9436b;

    /* renamed from: c, reason: collision with root package name */
    public String f9437c;

    /* renamed from: d, reason: collision with root package name */
    public Object f9438d;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f9439e;

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC0721i f9440f;

    /* renamed from: l, reason: collision with root package name */
    public final E f9441l;

    public C0714b(InterfaceC0725m r12, InterfaceC0722j r22, String r32, Object r42, Object[] r52) {
        this.f9435a = r12;
        this.f9436b = r22;
        this.f9437c = r32;
        this.f9438d = r42;
        this.f9439e = r52;
        this.f9441l = new E(this, 2);
    }

    @Override // S.InterfaceC0496t0
    public final void a() {
        d();
    }

    @Override // S.InterfaceC0496t0
    public final void b() {
        InterfaceC0721i r02 = this.f9440f;
        if (r02 == null) goto L6;
        ((O) r02).K();
        return;
    }

    @Override // S.InterfaceC0496t0
    public final void c() {
        InterfaceC0721i r02 = this.f9440f;
        if (r02 == null) goto L6;
        ((O) r02).K();
        return;
    }

    public final void d() {
        InterfaceC0722j r02 = this.f9436b;
        if (this.f9440f != null) goto L25;
        if (r02 == null) goto L26;
        E r12 = this.f9441l;
        Object r22 = r12.invoke();
        if (r22 != null) goto L8;
    L22:
        this.f9440f = r02.d(this.f9437c, r12);
        return;
    L8:
        if (r02.b(r22) == true) goto L22;
        if ((r22 instanceof o) == false) goto L19;
        o r23 = (o) r22;
        if (r23.a() != Q.f6393c) goto L14;
    L18:
        String r13 = "MutableState containing " + r23.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
    L21:
        throw new IllegalArgumentException(r13);
    L14:
        if (r23.a() == Q.f6396f) goto L18;
        if (r23.a() == Q.f6394d) goto L18;
        r13 = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
        goto L21
    L19:
        r13 = A.w(r22);
        goto L21
    L26:
        return;
    L25:
        throw new IllegalArgumentException(("entry(" + this.f9440f + ") is not null").toString());
    }
}
