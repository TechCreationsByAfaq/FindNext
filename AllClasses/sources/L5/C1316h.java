package l5;

import c5.AbstractC0816d;
import c5.AbstractC0834w;
import c5.C0813a;
import c5.C0814b;
import c5.EnumC0823k;
import c5.H;
import c5.K;
import c5.L;
import c5.M;

/* renamed from: l5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1316h extends AbstractC1309a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13201d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f13202e;

    public /* synthetic */ C1316h(Object r12, int r22) {
        this.f13201d = r22;
        this.f13202e = r12;
    }

    @Override // l5.AbstractC1309a, c5.AbstractC0816d
    public AbstractC0834w h(H r42) {
        switch(this.f13201d) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        L r02 = (L) r42.c();
        AbstractC0834w r43 = super.h(r42);
        if (r02 == null) goto L12;
        C0814b r12 = r43.c();
        C0813a r22 = M.f9898d;
        if (r12.f9927a.get(r22) == null) goto L11;
        return r43;
    L11:
        return new C1315g(r43, r02);
    L12:
        return r43;
    L5:
        return super.h(r42);
    }

    @Override // l5.AbstractC1309a, c5.AbstractC0816d
    public void t(EnumC0823k r42, K r52) {
        switch(this.f13201d) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        super.t(r42, r52);
        return;
    L6:
        C1317i r02 = (C1317i) this.f13202e;
        if (r02.g.f13253f.containsKey(r02.f13203a) == false) goto L20;
        r02.f13206d = r42;
        r02.f13207e = r52;
        if (r02.f13208f == true) goto L18;
        C1332x r53 = r02.g;
        if (r53.f13254h == false) goto L14;
        return;
    L14:
        if (r42 != EnumC0823k.f10001d) goto L16;
        r02.f13204b.e();
    L16:
        r53.j();
        return;
    L18:
        return;
    }

    @Override // l5.AbstractC1309a
    public final AbstractC0816d u() {
        switch(this.f13201d) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return ((C1317i) this.f13202e).g.g;
    L7:
        return (AbstractC0816d) this.f13202e;
    }
}
