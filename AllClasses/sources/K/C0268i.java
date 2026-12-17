package K;

import S.C0480l;
import S.C0488p;
import e0.InterfaceC1006q;

/* renamed from: K.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0268i extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B5.a f3270a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f3271b;

    public C0268i(B5.a r12, boolean r22) {
        this.f3270a = r12;
        this.f3271b = r22;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r6, Object r7, Object r8) {
        InterfaceC1006q r62 = (InterfaceC1006q) r6;
        C0488p r72 = (C0488p) r7;
        ((Number) r8).intValue();
        r72.T(-196777734);
        long r02 = ((W) r72.k(X.f3235a)).f3233a;
        boolean r82 = r72.e(r02);
        B5.a r22 = this.f3270a;
        boolean r83 = r82 | r72.f(r22);
        boolean r32 = this.f3271b;
        boolean r84 = r83 | r72.g(r32);
        Object r42 = r72.I();
        if (r84 == false) goto L5;
    L6:
        r42 = new C0267h(r02, r22, r32);
        r72.c0(r42);
    L7:
        InterfaceC1006q r63 = androidx.compose.ui.draw.a.b(r62, (B5.c) r42);
        r72.p(false);
        return r63;
    L5:
        if (r42 != C0480l.f6456a) goto L7;
        goto L6
    }
}
