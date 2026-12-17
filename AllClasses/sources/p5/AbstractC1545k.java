package p5;

import A.AbstractC0028w;
import A.x0;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* renamed from: p5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1545k extends AbstractC1551q {
    public static Object A0(List r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        if (r12.isEmpty() == true) goto L7;
        return r12.get(AbstractC1546l.d0(r12));
    L7:
        throw new NoSuchElementException("List is empty.");
    }

    public static Object B0(List r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        if (r12.isEmpty() == false) goto L6;
        return null;
    L6:
        return r12.get(r12.size() - 1);
    }

    public static ArrayList C0(Collection r32, List r42) {
        kotlin.jvm.internal.l.g(r32, "<this>");
        int r12 = r32.size();
        ArrayList r02 = new ArrayList(r42.size() + r12);
        r02.addAll(r32);
        r02.addAll(r42);
        return r02;
    }

    public static ArrayList D0(List r22, Object r32) {
        kotlin.jvm.internal.l.g(r22, "<this>");
        ArrayList r02 = new ArrayList(r22.size() + 1);
        r02.addAll(r22);
        r02.add(r32);
        return r02;
    }

    public static List E0(List r32, Comparator r42) {
        kotlin.jvm.internal.l.g(r32, "<this>");
        if (r32.size() <= 1) goto L5;
        Object[] r33 = r32.toArray(new Object[0]);
        kotlin.jvm.internal.l.g(r33, "<this>");
        if (r33.length <= 1) goto L10;
        Arrays.sort(r33, r42);
    L10:
        return AbstractC1544j.U(r33);
    L5:
        return J0(r32);
    }

    public static List F0(int r42, List r52) {
        kotlin.jvm.internal.l.g(r52, "<this>");
        if (r42 < 0) goto L23;
        if (r42 != 0) goto L8;
        return C1553s.f14914a;
    L8:
        if (r42 < r52.size()) goto L12;
        return J0(r52);
    L12:
        if (r42 == 1) goto L14;
        ArrayList r12 = new ArrayList(r42);
        Iterator r53 = r52.iterator();
        int r22 = 0;
    L17:
        if (r53.hasNext() == false) goto L21;
        r12.add(r53.next());
        r22 = r22 + 1;
        if (r22 != r42) goto L17;
    L21:
        return AbstractC1546l.g0(r12);
    L14:
        return v0.c.W(t0(r52));
    L23:
        throw new IllegalArgumentException(AbstractC0028w.o("Requested element count ", r42, " is less than zero.").toString());
    }

    public static byte[] G0(ArrayList r42) {
        byte[] r02 = new byte[r42.size()];
        Iterator r43 = r42.iterator();
        int r12 = 0;
    L4:
        if (r43.hasNext() == false) goto L6;
        r02[r12] = ((Number) r43.next()).byteValue();
        r12 = r12 + 1;
        goto L4
    L6:
        return r02;
    }

    public static final void H0(Iterable r12, AbstractCollection r22) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        Iterator r13 = r12.iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        r22.add(r13.next());
        goto L4
    }

    public static int[] I0(ArrayList r42) {
        int[] r02 = new int[r42.size()];
        Iterator r43 = r42.iterator();
        int r12 = 0;
    L4:
        if (r43.hasNext() == false) goto L6;
        r02[r12] = ((Number) r43.next()).intValue();
        r12 = r12 + 1;
        goto L4
    L6:
        return r02;
    }

    public static List J0(Iterable r32) {
        kotlin.jvm.internal.l.g(r32, "<this>");
        if ((r32 instanceof Collection) == false) goto L17;
        Collection r02 = (Collection) r32;
        int r12 = r02.size();
        if (r12 == 0) goto L15;
        if (r12 == 1) goto L10;
        return L0(r02);
    L10:
        if ((r32 instanceof List) == false) goto L12;
        Object r33 = ((List) r32).get(0);
    L19:
        return v0.c.W(r33);
    L12:
        r33 = r02.iterator().next();
        goto L19
    L15:
        return C1553s.f14914a;
    L17:
        return AbstractC1546l.g0(M0(r32));
    }

    public static long[] K0(List r52) {
        kotlin.jvm.internal.l.g(r52, "<this>");
        long[] r02 = new long[r52.size()];
        Iterator r53 = r52.iterator();
        int r12 = 0;
    L4:
        if (r53.hasNext() == false) goto L6;
        r02[r12] = ((Number) r53.next()).longValue();
        r12 = r12 + 1;
        goto L4
    L6:
        return r02;
    }

    public static ArrayList L0(Collection r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        return new ArrayList(r12);
    }

    public static final List M0(Iterable r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        if ((r12 instanceof Collection) == true) goto L5;
        ArrayList r02 = new ArrayList();
        H0(r12, r02);
        return r02;
    L5:
        return L0((Collection) r12);
    }

    public static Set N0(Iterable r52) {
        kotlin.jvm.internal.l.g(r52, "<this>");
        boolean r02 = r52 instanceof Collection;
        C1555u r12 = C1555u.f14916a;
        if (r02 == false) goto L14;
        Collection r03 = (Collection) r52;
        int r42 = r03.size();
        if (r42 == 0) goto L20;
        if (r42 == 1) goto L9;
        LinkedHashSet r13 = new LinkedHashSet(AbstractC1557w.X(r03.size()));
        H0(r52, r13);
        return r13;
    L9:
        if ((r52 instanceof List) == false) goto L11;
        Object r53 = ((List) r52).get(0);
    L12:
        Set r14 = Collections.singleton(r53);
        kotlin.jvm.internal.l.f(r14, "singleton(...)");
        return r14;
    L11:
        r53 = r03.iterator().next();
        goto L12
    L20:
        return r12;
    L14:
        LinkedHashSet r04 = new LinkedHashSet();
        H0(r52, r04);
        int r54 = r04.size();
        if (r54 == 0) goto L22;
        if (r54 != 1) goto L23;
        Set r15 = Collections.singleton(r04.iterator().next());
        kotlin.jvm.internal.l.f(r15, "singleton(...)");
        return r15;
    L23:
        return r04;
    L22:
        return r12;
    }

    public static ArrayList O0(List r8, int r9, int r10) {
        kotlin.jvm.internal.l.g(r8, "<this>");
        if (r9 <= 0) goto L32;
        if (r10 <= 0) goto L32;
        if ((r8 instanceof RandomAccess) == false) goto L23;
        int r02 = r8.size();
        int r12 = r02 / r10;
        if ((r02 % r10) != 0) goto L10;
        int r22 = 0;
    L11:
        ArrayList r23 = new ArrayList(r12 + r22);
        int r13 = 0;
    L12:
        if (r13 < 0) goto L22;
        if (r13 >= r02) goto L22;
        int r42 = r02 - r13;
        if (r9 > r42) goto L18;
        r42 = r9;
    L18:
        ArrayList r52 = new ArrayList(r42);
        int r6 = 0;
    L19:
        if (r6 >= r42) goto L21;
        r52.add(r8.get(r6 + r13));
        r6 = r6 + 1;
        goto L19
    L21:
        r23.add(r52);
        r13 = r13 + r10;
    L22:
        return r23;
    L10:
        r22 = 1;
        goto L11
    L23:
        ArrayList r03 = new ArrayList();
        Iterator r82 = r8.iterator();
        kotlin.jvm.internal.l.g(r82, "iterator");
        if (r82.hasNext() == true) goto L26;
        Iterator r83 = C1552r.f14913a;
    L28:
        if (r83.hasNext() == false) goto L30;
        r03.add((List) r83.next());
        goto L28
    L30:
        return r03;
    L26:
        r83 = K2.h.H(new C1534A(r9, r10, r82, null));
    L32:
        if (r9 == r10) goto L34;
        String r84 = "Both size " + r9 + " and step " + r10 + " must be greater than zero.";
    L36:
        throw new IllegalArgumentException(r84.toString());
    L34:
        r84 = AbstractC0028w.o("size ", r9, " must be greater than zero.");
        goto L36
    }

    public static final int o0(int r42, List r52) {
        if (r42 >= 0) goto L4;
    L7:
        StringBuilder r43 = f5.f.u("Element index ", r42, " must be in range [");
        r43.append(new H5.g(0, AbstractC1546l.d0(r52), 1));
        r43.append("].");
        throw new IndexOutOfBoundsException(r43.toString());
    L4:
        if (r42 > AbstractC1546l.d0(r52)) goto L7;
        return AbstractC1546l.d0(r52) - r42;
    }

    public static final int p0(int r42, List r52) {
        if (r42 >= 0) goto L4;
    L7:
        StringBuilder r43 = f5.f.u("Position index ", r42, " must be in range [");
        r43.append(new H5.g(0, r52.size(), 1));
        r43.append("].");
        throw new IndexOutOfBoundsException(r43.toString());
    L4:
        if (r42 > r52.size()) goto L7;
        return r52.size() - r42;
    }

    public static boolean q0(Iterable r32, Object r42) {
        kotlin.jvm.internal.l.g(r32, "<this>");
        if ((r32 instanceof Collection) == false) goto L7;
        return ((Collection) r32).contains(r42);
    L7:
        if ((r32 instanceof List) == false) goto L9;
        int r33 = ((List) r32).indexOf(r42);
    L21:
        if (r33 < 0) goto L27;
        return true;
    L27:
        return false;
    L9:
        Iterator r34 = r32.iterator();
        int r02 = 0;
    L11:
        if (r34.hasNext() == false) goto L20;
        Object r22 = r34.next();
        if (r02 < 0) goto L18;
        if (kotlin.jvm.internal.l.c(r42, r22) == true) goto L16;
        r02 = r02 + 1;
        goto L11
    L16:
        r33 = r02;
        goto L21
    L18:
        AbstractC1546l.h0();
        throw null;
    L20:
        r33 = -1;
        goto L21
    }

    public static List r0(List r42) {
        int r12 = 1;
        int r02 = r42.size() - 1;
        if (r02 <= 0) goto L5;
        if (r02 == 1) goto L8;
        ArrayList r22 = new ArrayList(r02);
        if ((r42 instanceof RandomAccess) == false) goto L14;
        int r03 = r42.size();
    L12:
        if (r12 >= r03) goto L18;
        r22.add(r42.get(r12));
        r12 = r12 + 1;
    L18:
        return r22;
    L14:
        ListIterator r43 = r42.listIterator(1);
    L16:
        if (r43.hasNext() == false) goto L18;
        r22.add(r43.next());
        goto L16
    L8:
        return v0.c.W(A0(r42));
    L5:
        return C1553s.f14914a;
    }

    public static List s0(List r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        int r02 = r12.size() - 1;
        if (r02 >= 0) goto L6;
        r02 = 0;
    L6:
        return F0(r02, r12);
    }

    public static Object t0(Iterable r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        if ((r12 instanceof List) == true) goto L5;
        Iterator r13 = r12.iterator();
        if (r13.hasNext() == false) goto L11;
        return r13.next();
    L11:
        throw new NoSuchElementException("Collection is empty.");
    L5:
        return u0((List) r12);
    }

    public static Object u0(List r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        if (r12.isEmpty() == true) goto L7;
        return r12.get(0);
    L7:
        throw new NoSuchElementException("List is empty.");
    }

    public static Object v0(List r12) {
        if (r12.isEmpty() == false) goto L6;
        return null;
    L6:
        return r12.get(0);
    }

    public static Object w0(int r12, List r22) {
        kotlin.jvm.internal.l.g(r22, "<this>");
        if (r12 >= 0) goto L5;
    L7:
        return null;
    L5:
        if (r12 >= r22.size()) goto L7;
        return r22.get(r12);
    }

    public static final void x0(Iterable r12, StringBuilder r22, CharSequence r32, CharSequence r42, CharSequence r52, CharSequence r6, B5.c r7) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        r22.append(r42);
        Iterator r13 = r12.iterator();
        int r43 = 0;
    L4:
        if (r13.hasNext() == false) goto L9;
        Object r62 = r13.next();
        r43 = r43 + 1;
        if (r43 <= 1) goto L8;
        r22.append(r32);
    L8:
        v0.c.j(r22, r62, r7);
        goto L4
    L9:
        r22.append(r52);
    }

    public static /* synthetic */ void y0(List r7, StringBuilder r8, x0 r9, int r10) {
        if ((r10 & 64) == 0) goto L5;
        r9 = null;
    L5:
        x0(r7, r8, "\n", "", "", "...", r9);
    }

    public static String z0(Iterable r7, String r8, String r9, String r10, B5.c r11, int r12) {
        if ((r12 & 1) == 0) goto L5;
        r8 = ", ";
    L5:
        String r22 = r8;
        if ((r12 & 2) == 0) goto L8;
        String r32 = "";
    L10:
        if ((r12 & 4) == 0) goto L12;
        String r42 = "";
    L14:
        if ((r12 & 32) == 0) goto L16;
        r11 = null;
    L16:
        kotlin.jvm.internal.l.g(r7, "<this>");
        StringBuilder r82 = new StringBuilder();
        x0(r7, r82, r22, r32, r42, "...", r11);
        return r82.toString();
    L12:
        r42 = r10;
        goto L14
    L8:
        r32 = r9;
        goto L10
    }
}
