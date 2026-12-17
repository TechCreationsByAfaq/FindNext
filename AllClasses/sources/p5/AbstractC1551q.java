package p5;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: p5.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1551q extends AbstractC1550p {
    public static void k0(Iterable r12, List r22) {
        kotlin.jvm.internal.l.g(r22, "<this>");
        kotlin.jvm.internal.l.g(r12, "elements");
        if ((r12 instanceof Collection) == false) goto L6;
        r22.addAll((Collection) r12);
        return;
    L6:
        Iterator r13 = r12.iterator();
    L8:
        if (r13.hasNext() == false) goto L10;
        r22.add(r13.next());
        goto L8
    }

    public static void l0(Collection r12, Object[] r22) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        kotlin.jvm.internal.l.g(r22, "elements");
        r12.addAll(AbstractC1544j.U(r22));
    }

    public static final boolean m0(Iterable r32, B5.c r42) {
        Iterator r33 = r32.iterator();
        boolean r02 = false;
    L4:
        if (r33.hasNext() == false) goto L8;
        if (((Boolean) r42.invoke(r33.next())).booleanValue() != true) goto L4;
        r33.remove();
        r02 = true;
        goto L4
    L8:
        return r02;
    }

    public static void n0(List r6, B5.c r7) {
        kotlin.jvm.internal.l.g(r6, "<this>");
        if ((r6 instanceof RandomAccess) == false) goto L5;
        int r02 = AbstractC1546l.d0(r6);
        int r12 = 0;
        if (r02 < 0) goto L25;
        int r22 = 0;
    L15:
        Object r32 = r6.get(r12);
        if (((Boolean) r7.invoke(r32)).booleanValue() == true) goto L21;
        if (r22 == r12) goto L20;
        r6.set(r22, r32);
    L20:
        r22 = r22 + 1;
    L21:
        if (r12 == r02) goto L23;
        r12 = r12 + 1;
        goto L15
    L23:
        r12 = r22;
    L25:
        if (r12 >= r6.size()) goto L34;
        int r72 = AbstractC1546l.d0(r6);
        if (r12 > r72) goto L35;
    L28:
        r6.remove(r72);
        if (r72 == r12) goto L36;
        r72 = r72 - 1;
        goto L28
    L36:
        return;
    L35:
        return;
    L34:
        return;
    L5:
        if ((r6 instanceof C5.a) == true) goto L7;
    L11:
        m0(r6, r7);
        return;
    L7:
        if ((r6 instanceof C5.b) == true) goto L11;
        kotlin.jvm.internal.A.f(r6, "kotlin.collections.MutableIterable");
        throw null;
    }
}
