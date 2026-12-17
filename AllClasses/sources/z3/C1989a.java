package z3;

import T3.C0519a;
import T3.C0521b;
import T3.s0;
import T3.t0;
import com.google.protobuf.B;
import java.util.Iterator;
import y3.AbstractC1976o;

/* renamed from: z3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1989a extends c {
    @Override // z3.c
    public final t0 d(t0 r52) {
        if (AbstractC1976o.f(r52) == false) goto L9;
        C0521b r53 = r52.G();
        B r02 = (B) r53.j(5);
        if (r02.f10707a.equals(r53) == true) goto L8;
        r02.f();
        B.g(r02.f10708b, r53);
    L8:
        C0519a r03 = (C0519a) r02;
    L10:
        Iterator r54 = this.f17136a.iterator();
    L12:
        if (r54.hasNext() == false) goto L20;
        t0 r12 = (t0) r54.next();
        int r22 = 0;
    L15:
        if (r22 >= ((C0521b) r03.f10708b).A()) goto L12;
        if (AbstractC1976o.e(((C0521b) r03.f10708b).z(r22), r12) == true) goto L18;
        r22 = r22 + 1;
        goto L15
    L18:
        r03.f();
        C0521b.x((C0521b) r03.f10708b, r22);
        goto L15
    L20:
        s0 r55 = t0.T();
        r55.h(r03);
        return (t0) r55.b();
    L9:
        r03 = C0521b.B();
        goto L10
    }
}
