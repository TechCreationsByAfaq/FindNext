package J5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p5.C1553s;

/* loaded from: classes.dex */
public abstract class k extends m {
    public static Object Y(g r12) {
        f r02 = new f(r12);
        if (r02.hasNext() == true) goto L7;
        return null;
    L7:
        return r02.next();
    }

    public static i Z(B5.c r32, Object r42) {
        if (r42 != null) goto L5;
        return e.f3134a;
    L5:
        return new g(new n(r42, 0), r32, 1);
    }

    public static g a0(i r22, B5.c r32) {
        return new g(new g(r22, r32), new o(1), 0);
    }

    public static List b0(i r22) {
        kotlin.jvm.internal.l.g(r22, "<this>");
        Iterator r23 = r22.iterator();
        if (r23.hasNext() == false) goto L5;
        Object r02 = r23.next();
        if (r23.hasNext() == false) goto L9;
        ArrayList r12 = new ArrayList();
        r12.add(r02);
    L12:
        if (r23.hasNext() == false) goto L14;
        r12.add(r23.next());
        goto L12
    L14:
        return r12;
    L9:
        return v0.c.W(r02);
    L5:
        return C1553s.f14914a;
    }
}
