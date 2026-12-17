package b0;

import B.O;
import o5.C1514n;

/* renamed from: b0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0713a extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0714b f9429a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0725m f9430b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0722j f9431c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9432d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9433e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object[] f9434f;

    public C0713a(C0714b r12, InterfaceC0725m r22, InterfaceC0722j r32, String r42, Object r52, Object[] r6) {
        this.f9429a = r12;
        this.f9430b = r22;
        this.f9431c = r32;
        this.f9432d = r42;
        this.f9433e = r52;
        this.f9434f = r6;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        C0714b r02 = this.f9429a;
        InterfaceC0722j r12 = r02.f9436b;
        InterfaceC0722j r22 = this.f9431c;
        boolean r32 = true;
        if (r12 == r22) goto L5;
        r02.f9436b = r22;
        boolean r13 = true;
    L6:
        String r23 = r02.f9437c;
        String r42 = this.f9432d;
        if (kotlin.jvm.internal.l.c(r23, r42) == true) goto L9;
        r02.f9437c = r42;
    L10:
        r02.f9435a = this.f9430b;
        r02.f9438d = this.f9433e;
        r02.f9439e = this.f9434f;
        InterfaceC0721i r14 = r02.f9440f;
        if (r14 == null) goto L15;
        if (r32 == false) goto L15;
        ((O) r14).K();
        r02.f9440f = null;
        r02.d();
    L15:
        return C1514n.f14137a;
    L9:
        r32 = r13;
        goto L10
    L5:
        r13 = false;
        goto L6
    }
}
