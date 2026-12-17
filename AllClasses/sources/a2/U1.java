package a2;

import S.C0480l;
import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class U1 implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8068a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.X f8069b;

    public /* synthetic */ U1(S.X r12, int r22) {
        this.f8068a = r22;
        this.f8069b = r12;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r13) {
        switch(this.f8068a) {
            case 0: goto L18;
            default: goto L4;
        };
    L4:
        C0488p r8 = (C0488p) r12;
        if ((((Number) r13).intValue() & 3) == 2) goto L7;
    L10:
        r8.T(-1305183257);
        S.X r122 = this.f8069b;
        boolean r132 = r8.f(r122);
        Object r02 = r8.I();
        if (r132 == false) goto L13;
    L14:
        r02 = new A0(r122, 14);
        r8.c0(r02);
    L15:
        r8.p(false);
        P.E0.i((B5.a) r02, null, false, null, null, null, AbstractC0641w.f8645a, r8, 805306368, 510);
    L17:
        return C1514n.f14137a;
    L13:
        if (r02 != C0480l.f6456a) goto L15;
    L7:
        if (r8.z() == false) goto L10;
        r8.N();
        goto L17
    L18:
        C0488p r7 = (C0488p) r12;
        if ((((Number) r13).intValue() & 3) == 2) goto L21;
    L24:
        r7.T(1424437947);
        S.X r123 = this.f8069b;
        boolean r133 = r7.f(r123);
        Object r03 = r7.I();
        if (r133 == false) goto L27;
    L28:
        r03 = new A0(r123, 7);
        r7.c0(r03);
    L29:
        r7.p(false);
        P.E0.i((B5.a) r03, null, false, null, null, null, AbstractC0633u.f8613b, r7, 805306368, 510);
    L31:
        return C1514n.f14137a;
    L27:
        if (r03 != C0480l.f6456a) goto L29;
    L21:
        if (r7.z() == false) goto L24;
        r7.N();
        goto L31
    }
}
