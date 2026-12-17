package e5;

import B3.RunnableC0079d;
import c5.AbstractC0834w;
import c5.C0813a;
import c5.C0814b;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class P1 extends AbstractC0834w {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0834w f11383a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q1 f11384b;

    public P1(Q1 r12, AbstractC0834w r22) {
        this.f11384b = r12;
        this.f11383a = r22;
    }

    @Override // c5.AbstractC0834w
    public final void h(c5.j0 r32) {
        this.f11383a.h(r32);
        this.f11384b.f11397f.execute(new RunnableC0079d(this, 22));
    }

    @Override // c5.AbstractC0834w
    public final void l(c5.d0 r6) {
        C0813a r02 = Q1.g;
        C0814b r12 = r6.f9948b;
        if (r12.f9927a.get(r02) != null) goto L13;
        Collections.emptyList();
        C0814b r22 = C0814b.f9926b;
        r12.getClass();
        O1 r23 = new O1(this.f11384b);
        IdentityHashMap r32 = new IdentityHashMap(1);
        r32.put(r02, r23);
        Iterator r03 = r12.f9927a.entrySet().iterator();
    L6:
        if (r03.hasNext() == false) goto L10;
        Map.Entry r13 = (Map.Entry) r03.next();
        if (r32.containsKey(r13.getKey()) == true) goto L6;
        r32.put((C0813a) r13.getKey(), r13.getValue());
        goto L6
    L10:
        C0814b r04 = new C0814b(r32);
        c5.d0 r14 = new c5.d0(r6.f9947a, r04, r6.f9949c);
        this.f11383a.l(r14);
        return;
    L13:
        throw new IllegalStateException("RetryingNameResolver can only be used once to wrap a NameResolver");
    }
}
