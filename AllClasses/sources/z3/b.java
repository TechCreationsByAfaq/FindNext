package z3;

import T3.C0519a;
import T3.C0521b;
import T3.s0;
import T3.t0;
import com.google.protobuf.B;
import java.util.Iterator;
import y3.AbstractC1976o;

/* loaded from: classes.dex */
public final class b extends c {
    @Override // z3.c
    public final t0 d(t0 r42) {
        if (AbstractC1976o.f(r42) == false) goto L9;
        C0521b r43 = r42.G();
        B r02 = (B) r43.j(5);
        if (r02.f10707a.equals(r43) == true) goto L8;
        r02.f();
        B.g(r02.f10708b, r43);
    L8:
        C0519a r03 = (C0519a) r02;
    L10:
        Iterator r44 = this.f17136a.iterator();
    L12:
        if (r44.hasNext() == false) goto L16;
        t0 r12 = (t0) r44.next();
        if (AbstractC1976o.d(r03, r12) == true) goto L12;
        r03.f();
        C0521b.v((C0521b) r03.f10708b, r12);
        goto L12
    L16:
        s0 r45 = t0.T();
        r45.h(r03);
        return (t0) r45.b();
    L9:
        r03 = C0521b.B();
        goto L10
    }
}
