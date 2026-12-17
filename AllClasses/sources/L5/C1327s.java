package l5;

import c5.AbstractC0816d;
import c5.AbstractC0834w;
import c5.C0813a;
import c5.C0814b;
import c5.C0824l;
import c5.C0830s;
import c5.EnumC0823k;
import c5.H;
import c5.L;
import c5.j0;
import c5.p0;
import java.lang.reflect.Array;
import java.net.SocketAddress;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: l5.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1327s extends AbstractC1310b {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0834w f13236a;

    /* renamed from: b, reason: collision with root package name */
    public C1319k f13237b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13238c;

    /* renamed from: d, reason: collision with root package name */
    public C0824l f13239d;

    /* renamed from: e, reason: collision with root package name */
    public L f13240e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC0816d f13241f;
    public final /* synthetic */ C1328t g;

    public C1327s(C1328t r6, H r7, C1316h r8) {
        this.g = r6;
        L r62 = (L) r7.c();
        if (r62 == null) goto L5;
        this.f13240e = r62;
        C1314f r02 = new C1314f(this, r62, 1);
        r7.getClass();
        H r63 = H.d();
        r63.e(r7.f9885b);
        C0814b r12 = r7.f9886c;
        v0.c.t(r12, "attrs");
        r63.f9886c = r12;
        Object[][] r72 = r7.f9887d;
        Object[][] r13 = (Object[][]) Array.newInstance(Object.class, new int[]{r72.length, 2});
        r63.f9887d = r13;
        System.arraycopy(r72, 0, r13, 0, r72.length);
        r63.a(r02);
        this.f13236a = r8.h(r63.b());
    L6:
        this.f13241f = this.f13236a.d();
        return;
    L5:
        this.f13236a = r8.h(r7);
        goto L6
    }

    @Override // c5.AbstractC0834w
    public final C0814b c() {
        C1319k r02 = this.f13237b;
        AbstractC0834w r12 = this.f13236a;
        if (r02 == null) goto L13;
        C0814b r03 = r12.c();
        r03.getClass();
        C0813a r13 = C1328t.f13242n;
        C1319k r22 = this.f13237b;
        IdentityHashMap r32 = new IdentityHashMap(1);
        r32.put(r13, r22);
        Iterator r04 = r03.f9927a.entrySet().iterator();
    L6:
        if (r04.hasNext() == false) goto L11;
        Map.Entry r14 = (Map.Entry) r04.next();
        if (r32.containsKey(r14.getKey()) == true) goto L6;
        r32.put((C0813a) r14.getKey(), r14.getValue());
        goto L6
    L11:
        return new C0814b(r32);
    L13:
        return r12.c();
    }

    @Override // l5.AbstractC1310b, c5.AbstractC0834w
    public final void n() {
        C1319k r02 = this.f13237b;
        if (r02 == null) goto L5;
        this.f13237b = null;
        r02.f13216f.remove(this);
    L5:
        super.n();
    }

    @Override // c5.AbstractC0834w
    public final void o(L r32) {
        if (this.f13240e == null) goto L5;
        q().o(r32);
        return;
    L5:
        this.f13240e = r32;
        C1314f r02 = new C1314f(this, r32, 1);
        q().o(r02);
    }

    @Override // l5.AbstractC1310b, c5.AbstractC0834w
    public final void p(List r6) {
        boolean r02 = C1328t.g(b());
        C1328t r12 = this.g;
        if (r02 == false) goto L13;
        if (C1328t.g(r6) == false) goto L13;
        C1320l r03 = r12.f13243f;
        C1319k r42 = this.f13237b;
        if (r03.f13217a.containsValue(r42) == false) goto L9;
        C1319k r04 = this.f13237b;
        r04.getClass();
        this.f13237b = null;
        r04.f13216f.remove(this);
    L9:
        SocketAddress r05 = (SocketAddress) ((C0830s) r6.get(0)).f10046a.get(0);
        if (r12.f13243f.f13217a.containsKey(r05) == false) goto L26;
        ((C1319k) r12.f13243f.f13217a.get(r05)).a(this);
    L26:
        this.f13236a.p(r6);
        return;
    L13:
        if (C1328t.g(b()) == false) goto L20;
        if (C1328t.g(r6) == true) goto L20;
        C1320l r06 = r12.f13243f;
        Object r43 = a().f10046a.get(0);
        if (r06.f13217a.containsKey(r43) == false) goto L26;
        C1320l r07 = r12.f13243f;
        Object r13 = a().f10046a.get(0);
        C1319k r08 = (C1319k) r07.f13217a.get(r13);
        r08.getClass();
        this.f13237b = null;
        r08.f13216f.remove(this);
        p0 r14 = r08.f13212b;
        ((AtomicLong) r14.f10032b).set(0);
        ((AtomicLong) r14.f10033c).set(0);
        p0 r09 = r08.f13213c;
        ((AtomicLong) r09.f10032b).set(0);
        ((AtomicLong) r09.f10033c).set(0);
    L20:
        if (C1328t.g(b()) == true) goto L26;
        if (C1328t.g(r6) == false) goto L26;
        SocketAddress r010 = (SocketAddress) ((C0830s) r6.get(0)).f10046a.get(0);
        if (r12.f13243f.f13217a.containsKey(r010) == false) goto L26;
        ((C1319k) r12.f13243f.f13217a.get(r010)).a(this);
        goto L26
    }

    @Override // l5.AbstractC1310b
    public final AbstractC0834w q() {
        return this.f13236a;
    }

    public final void r() {
        this.f13238c = true;
        L r12 = this.f13240e;
        j0 r22 = j0.f9992n;
        v0.c.p("The error status must not be OK", !r22.e());
        r12.a(new C0824l(EnumC0823k.f10000c, r22));
        this.f13241f.n(2, "Subchannel ejected: {0}", new Object[]{this});
    }

    @Override // l5.AbstractC1310b
    public final String toString() {
        return "OutlierDetectionSubchannel{addresses=" + this.f13236a.b() + '}';
    }
}
