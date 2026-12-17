package e5;

import c5.AbstractC0834w;
import c5.C0813a;
import c5.C0814b;
import l5.C1319k;
import l5.C1326r;
import l5.C1328t;

/* renamed from: e5.n1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1064n1 extends c5.K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11741a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11742b;

    public C1064n1(c5.I r22) {
        this.f11741a = 0;
        v0.c.t(r22, "result");
        this.f11742b = r22;
    }

    @Override // c5.K
    public final c5.I a(C1073q1 r52) {
        switch(this.f11741a) {
            case 0: goto L9;
            default: goto L4;
        };
    L4:
        c5.I r53 = ((c5.K) this.f11742b).a(r52);
        AbstractC0834w r02 = r53.f9889a;
        if (r02 == null) goto L10;
        C0814b r22 = r02.c();
        C0813a r32 = C1328t.f13242n;
        return c5.I.b(r02, new C1326r((C1319k) r22.f9927a.get(r32), r53.f9890b));
    L10:
        return r53;
    L9:
        return (c5.I) this.f11742b;
    }

    public String toString() {
        switch(this.f11741a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        S.N r02 = new S.N(C1064n1.class.getSimpleName());
        r02.a((c5.I) this.f11742b, "result");
        return r02.toString();
    L5:
        return super.toString();
    }

    public C1064n1(c5.K r22) {
        this.f11741a = 1;
        this.f11742b = r22;
    }
}
