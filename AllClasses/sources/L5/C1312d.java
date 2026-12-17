package l5;

import c5.AbstractC0816d;
import c5.AbstractC0834w;
import c5.C0830s;
import c5.EnumC0823k;
import c5.H;
import c5.K;
import c5.M;
import e5.C1064n1;
import java.util.List;

/* renamed from: l5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1312d extends AbstractC1309a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13185d;

    /* renamed from: e, reason: collision with root package name */
    public Object f13186e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ M f13187f;

    public C1312d(C1313e r22) {
        this.f13185d = 0;
        this.f13187f = r22;
    }

    @Override // l5.AbstractC1309a, c5.AbstractC0816d
    public AbstractC0834w h(H r6) {
        switch(this.f13185d) {
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        C1316h r12 = (C1316h) this.f13186e;
        C1328t r22 = (C1328t) this.f13187f;
        C1327s r02 = new C1327s(r22, r6, r12);
        List r62 = r6.f9885b;
        if (C1328t.g(r62) == false) goto L13;
        C1320l r13 = r22.f13243f;
        Object r42 = ((C0830s) r62.get(0)).f10046a.get(0);
        if (r13.f13217a.containsKey(r42) == false) goto L13;
        Object r63 = ((C0830s) r62.get(0)).f10046a.get(0);
        C1319k r64 = (C1319k) r22.f13243f.f13217a.get(r63);
        r64.a(r02);
        if (r64.f13214d == null) goto L13;
        r02.r();
    L13:
        return r02;
    L5:
        return super.h(r6);
    }

    @Override // l5.AbstractC1309a, c5.AbstractC0816d
    public final void t(EnumC0823k r6, K r7) {
        switch(this.f13185d) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((C1316h) this.f13186e).t(r6, new C1064n1(r7));
        return;
    L6:
        M r02 = (M) this.f13186e;
        C1313e r12 = (C1313e) this.f13187f;
        M r22 = r12.f13192k;
        EnumC0823k r32 = EnumC0823k.f9999b;
        if (r02 != r22) goto L12;
        v0.c.z("there's pending lb while current lb has been out of READY", r12.f13195n);
        r12.f13193l = r6;
        r12.f13194m = r7;
        if (r6 != r32) goto L23;
        r12.h();
        return;
    L23:
        return;
    L12:
        if (r02 != r12.f13191i) goto L25;
        if (r6 != r32) goto L15;
        boolean r03 = true;
    L16:
        r12.f13195n = r03;
        if (r03 == false) goto L19;
    L21:
        r12.g.t(r6, r7);
        return;
    L19:
        if (r22 == r12.f13189f) goto L21;
        r12.h();
        return;
    L15:
        r03 = false;
        goto L16
    }

    @Override // l5.AbstractC1309a
    public final AbstractC0816d u() {
        switch(this.f13185d) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return (C1316h) this.f13186e;
    L7:
        return ((C1313e) this.f13187f).g;
    }

    public C1312d(C1328t r22, AbstractC0816d r32) {
        this.f13185d = 1;
        this.f13187f = r22;
        this.f13186e = new C1316h(r32, 0);
    }
}
