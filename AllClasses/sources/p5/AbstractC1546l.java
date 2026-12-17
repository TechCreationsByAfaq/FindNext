package p5;

import java.util.ArrayList;
import java.util.List;

/* renamed from: p5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1546l extends v0.c {
    public static ArrayList b0(Object... r32) {
        if (r32.length != 0) goto L6;
        return new ArrayList();
    L6:
        return new ArrayList(new C1542h(r32, true));
    }

    public static int c0(ArrayList r42, Comparable r52) {
        int r02 = r42.size();
        kotlin.jvm.internal.l.g(r42, "<this>");
        int r12 = r42.size();
        int r22 = 0;
        if (r02 < 0) goto L17;
        if (r02 > r12) goto L15;
        int r03 = r02 - 1;
    L6:
        if (r22 > r03) goto L13;
        int r13 = (r22 + r03) >>> 1;
        int r32 = K2.h.o((Comparable) r42.get(r13), r52);
        if (r32 < 0) goto L9;
        if (r32 <= 0) goto L25;
        r03 = r13 - 1;
        goto L6
    L25:
        return r13;
    L9:
        r22 = r13 + 1;
        goto L6
    L13:
        return -(r22 + 1);
    L15:
        throw new IndexOutOfBoundsException("toIndex (" + r02 + ") is greater than size (" + r12 + ").");
    L17:
        throw new IllegalArgumentException("fromIndex (0) is greater than toIndex (" + r02 + ").");
    }

    public static int d0(List r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        return r12.size() - 1;
    }

    public static List e0(Object... r12) {
        kotlin.jvm.internal.l.g(r12, "elements");
        if (r12.length <= 0) goto L6;
        return AbstractC1544j.U(r12);
    L6:
        return C1553s.f14914a;
    }

    public static ArrayList f0(Object... r32) {
        kotlin.jvm.internal.l.g(r32, "elements");
        if (r32.length != 0) goto L6;
        return new ArrayList();
    L6:
        return new ArrayList(new C1542h(r32, true));
    }

    public static final List g0(List r22) {
        int r02 = r22.size();
        if (r02 == 0) goto L9;
        if (r02 == 1) goto L10;
        return r22;
    L10:
        return v0.c.W(r22.get(0));
    L9:
        return C1553s.f14914a;
    }

    public static void h0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
