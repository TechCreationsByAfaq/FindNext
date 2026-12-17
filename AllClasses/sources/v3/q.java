package v3;

import T3.t0;
import java.util.ArrayList;
import java.util.Iterator;
import y3.AbstractC1976o;
import y3.C1969h;
import y3.C1971j;
import y3.C1972k;

/* loaded from: classes.dex */
public final class q extends j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f16230d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f16231e;

    public q(C1971j r22, i r32, t0 r42) {
        this.f16230d = 2;
        super(r22, r32, r42);
        D5.b.B(AbstractC1976o.i(r42), "KeyFieldFilter expects a ReferenceValue", new Object[0]);
        this.f16231e = C1969h.c(r42.O());
    }

    public static ArrayList h(i r7, t0 r8) {
        if (r7 != i.f16205o) goto L5;
    L8:
        boolean r02 = true;
    L9:
        D5.b.B(r02, "extractDocumentKeysFromArrayValue requires IN or NOT_IN operators", new Object[0]);
        D5.b.B(AbstractC1976o.f(r8), "KeyFieldInFilter/KeyFieldNotInFilter expects an ArrayValue", new Object[0]);
        ArrayList r03 = new ArrayList();
        Iterator r82 = r8.G().a().iterator();
    L11:
        if (r82.hasNext() == false) goto L13;
        t0 r22 = (t0) r82.next();
        D5.b.B(AbstractC1976o.i(r22), S0.r.u(new StringBuilder("Comparing on key with "), r7.f16208a, ", but an array value was not a ReferenceValue"), new Object[0]);
        r03.add(C1969h.c(r22.O()));
        goto L11
    L13:
        return r03;
    L5:
        if (r7 == i.f16206p) goto L8;
        r02 = false;
        goto L9
    }

    @Override // v3.j, v3.k
    public final boolean d(C1972k r22) {
        switch(this.f16230d) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return g(r22.f17077a.a((C1969h) this.f16231e));
    L7:
        return !((ArrayList) this.f16231e).contains(r22.f17077a);
    L9:
        return ((ArrayList) this.f16231e).contains(r22.f17077a);
    }

    public q(C1971j r12, t0 r22, int r32) {
        this.f16230d = r32;
        switch(r32) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        i r33 = i.f16205o;
        super(r12, r33, r22);
        ArrayList r13 = new ArrayList();
        this.f16231e = r13;
        r13.addAll(h(r33, r22));
        return;
    L6:
        i r34 = i.f16206p;
        super(r12, r34, r22);
        ArrayList r14 = new ArrayList();
        this.f16231e = r14;
        r14.addAll(h(r34, r22));
    }
}
