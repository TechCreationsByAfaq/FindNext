package C;

import S.C0459a0;
import S.C0461b0;

/* loaded from: classes.dex */
public final class M extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f743a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N f744b;

    public /* synthetic */ M(N r12, int r22) {
        this.f743a = r22;
        this.f744b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f743a) {
            case 0: goto L19;
            default: goto L4;
        };
    L4:
        N r02 = this.f744b;
        if (r02.j.b() == true) goto L7;
        int r12 = r02.j();
    L18:
        return Integer.valueOf(r02.i(r12));
    L7:
        C0461b0 r13 = r02.f767r;
        if (r13.f() == (-1)) goto L11;
        r12 = r13.f();
        goto L18
    L11:
        if (Math.abs(((C0459a0) r02.f754c.f725e).f()) >= Math.abs(Math.min(r02.f765p.t(S.f783a), r02.m() / 2.0f) / r02.m())) goto L13;
        r12 = r02.j();
        goto L18
    L13:
        if (((Boolean) r02.f750F.getValue()).booleanValue() == false) goto L15;
        r12 = r02.f755d + 1;
        goto L18
    L15:
        r12 = r02.f755d;
        goto L18
    L19:
        N r03 = this.f744b;
        if (r03.j.b() == false) goto L22;
        int r04 = r03.f768s.f();
    L24:
        return Integer.valueOf(r04);
    L22:
        r04 = r03.j();
        goto L24
    }
}
