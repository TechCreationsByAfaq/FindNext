package p5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import s5.AbstractC1693g;

/* renamed from: p5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1544j extends AbstractC1693g {
    public static List U(Object[] r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        List r13 = Arrays.asList(r12);
        kotlin.jvm.internal.l.f(r13, "asList(...)");
        return r13;
    }

    public static void V(int r12, int r22, int r32, int[] r42, int[] r52) {
        kotlin.jvm.internal.l.g(r42, "<this>");
        kotlin.jvm.internal.l.g(r52, "destination");
        System.arraycopy(r42, r22, r52, r12, r32 - r22);
    }

    public static void W(byte[] r12, int r22, byte[] r32, int r42, int r52) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        kotlin.jvm.internal.l.g(r32, "destination");
        System.arraycopy(r12, r42, r32, r22, r52 - r42);
    }

    public static void X(char[] r12, char[] r22, int r32, int r42, int r52) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        kotlin.jvm.internal.l.g(r22, "destination");
        System.arraycopy(r12, r42, r22, r32, r52 - r42);
    }

    public static void Y(Object[] r12, int r22, Object[] r32, int r42, int r52) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        kotlin.jvm.internal.l.g(r32, "destination");
        System.arraycopy(r12, r42, r32, r22, r52 - r42);
    }

    public static /* synthetic */ void Z(int r22, int r32, int r42, int[] r52, int[] r6) {
        if ((r42 & 2) == 0) goto L6;
        r22 = 0;
    L6:
        if ((r42 & 8) == 0) goto L8;
        r32 = r52.length;
    L8:
        V(r22, 0, r32, r52, r6);
    }

    public static /* synthetic */ void a0(Object[] r12, int r22, Object[] r32, int r42, int r52) {
        if ((r52 & 4) == 0) goto L5;
        r22 = 0;
    L5:
        Y(r12, 0, r32, r22, r42);
    }

    public static Object[] b0(Object[] r12, int r22, int r32) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        AbstractC1693g.r(r32, r12.length);
        Object[] r13 = Arrays.copyOfRange(r12, r22, r32);
        kotlin.jvm.internal.l.f(r13, "copyOfRange(...)");
        return r13;
    }

    public static void c0(Object[] r12, int r22, int r32) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        Arrays.fill(r12, r22, r32, null);
    }

    public static void d0(long[] r42) {
        int r02 = r42.length;
        kotlin.jvm.internal.l.g(r42, "<this>");
        Arrays.fill(r42, 0, r02, -9187201950435737472L);
    }

    public static /* synthetic */ void e0(Object[] r22) {
        c0(r22, 0, r22.length);
    }

    public static ArrayList f0(Object[] r42) {
        ArrayList r02 = new ArrayList();
        int r12 = r42.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L8;
        Object r32 = r42[r22];
        if (r32 == null) goto L7;
        r02.add(r32);
    L7:
        r22 = r22 + 1;
        goto L3
    L8:
        return r02;
    }

    public static int g0(Object[] r32, Object r42) {
        kotlin.jvm.internal.l.g(r32, "<this>");
        int r02 = 0;
        if (r42 != null) goto L10;
        int r43 = r32.length;
    L5:
        if (r02 >= r43) goto L16;
        if (r32[r02] == null) goto L8;
        r02 = r02 + 1;
        goto L5
    L8:
        return r02;
    L16:
        return -1;
    L10:
        int r12 = r32.length;
    L11:
        if (r02 >= r12) goto L22;
        if (r42.equals(r32[r02]) == true) goto L14;
        r02 = r02 + 1;
        goto L11
    L14:
        return r02;
    L22:
        return -1;
    }

    public static String h0(int r7, Object[] r8) {
        if ((r7 & 1) == 0) goto L5;
        String r02 = ", ";
    L6:
        String r22 = "";
        if ((r7 & 2) == 0) goto L9;
        String r12 = "";
    L11:
        if ((r7 & 4) != 0) goto L14;
        r22 = "]";
    L14:
        kotlin.jvm.internal.l.g(r8, "<this>");
        StringBuilder r72 = new StringBuilder();
        r72.append(r12);
        int r13 = r8.length;
        int r32 = 0;
        int r42 = 0;
    L15:
        if (r32 >= r13) goto L20;
        Object r52 = r8[r32];
        r42 = r42 + 1;
        if (r42 <= 1) goto L19;
        r72.append(r02);
    L19:
        v0.c.j(r72, r52, null);
        r32 = r32 + 1;
        goto L15
    L20:
        r72.append(r22);
        return r72.toString();
    L9:
        r12 = "[";
        goto L11
    L5:
        r02 = ",";
        goto L6
    }

    public static int[] i0(int[] r32, int[] r42) {
        kotlin.jvm.internal.l.g(r32, "<this>");
        kotlin.jvm.internal.l.g(r42, "elements");
        int r02 = r32.length;
        int r12 = r42.length;
        int[] r33 = Arrays.copyOf(r32, r02 + r12);
        System.arraycopy(r42, 0, r33, r02, r12);
        kotlin.jvm.internal.l.d(r33);
        return r33;
    }

    public static List j0(long[] r52) {
        kotlin.jvm.internal.l.g(r52, "<this>");
        int r02 = r52.length;
        if (r02 == 0) goto L11;
        int r12 = 0;
        if (r02 == 1) goto L13;
        ArrayList r03 = new ArrayList(r52.length);
        int r22 = r52.length;
    L7:
        if (r12 >= r22) goto L14;
        r03.add(Long.valueOf(r52[r12]));
        r12 = r12 + 1;
        goto L7
    L14:
        return r03;
    L13:
        return v0.c.W(Long.valueOf(r52[0]));
    L11:
        return C1553s.f14914a;
    }

    public static List k0(Object[] r32) {
        kotlin.jvm.internal.l.g(r32, "<this>");
        int r02 = r32.length;
        if (r02 == 0) goto L9;
        if (r02 == 1) goto L11;
        return new ArrayList(new C1542h(r32, false));
    L11:
        return v0.c.W(r32[0]);
    L9:
        return C1553s.f14914a;
    }

    public static Double[] l0(double[] r52) {
        kotlin.jvm.internal.l.g(r52, "<this>");
        Double[] r02 = new Double[r52.length];
        int r12 = r52.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02[r22] = Double.valueOf(r52[r22]);
        r22 = r22 + 1;
        goto L3
    L5:
        return r02;
    }
}
