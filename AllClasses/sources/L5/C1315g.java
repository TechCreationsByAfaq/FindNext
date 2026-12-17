package l5;

import c5.AbstractC0834w;
import c5.C0813a;
import c5.C0814b;
import c5.L;
import c5.M;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: l5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1315g extends AbstractC1310b {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0834w f13199a;

    /* renamed from: b, reason: collision with root package name */
    public final L f13200b;

    public C1315g(AbstractC0834w r22, L r32) {
        v0.c.t(r22, "delegate");
        this.f13199a = r22;
        v0.c.t(r32, "healthListener");
        this.f13200b = r32;
    }

    @Override // c5.AbstractC0834w
    public final C0814b c() {
        C0814b r02 = this.f13199a.c();
        r02.getClass();
        C0813a r12 = M.f9898d;
        Boolean r22 = Boolean.TRUE;
        IdentityHashMap r32 = new IdentityHashMap(1);
        r32.put(r12, r22);
        Iterator r03 = r02.f9927a.entrySet().iterator();
    L4:
        if (r03.hasNext() == false) goto L9;
        Map.Entry r13 = (Map.Entry) r03.next();
        if (r32.containsKey(r13.getKey()) == true) goto L4;
        r32.put((C0813a) r13.getKey(), r13.getValue());
        goto L4
    L9:
        return new C0814b(r32);
    }

    @Override // c5.AbstractC0834w
    public final void o(L r32) {
        C1314f r02 = new C1314f(this, r32, 0);
        this.f13199a.o(r02);
    }

    @Override // l5.AbstractC1310b
    public final AbstractC0834w q() {
        return this.f13199a;
    }
}
