package r;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p5.AbstractC1544j;
import s.AbstractC1670a;

/* renamed from: r.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1590H {

    /* renamed from: a, reason: collision with root package name */
    public int[] f15005a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f15006b;

    /* renamed from: c, reason: collision with root package name */
    public int f15007c;

    public C1590H(int r22) {
        if (r22 != 0) goto L5;
        int[] r02 = AbstractC1670a.f15420a;
    L6:
        this.f15005a = r02;
        if (r22 != 0) goto L9;
        Object[] r23 = AbstractC1670a.f15422c;
    L10:
        this.f15006b = r23;
        return;
    L9:
        r23 = new Object[r22 << 1];
        goto L10
    L5:
        r02 = new int[r22];
        goto L6
    }

    public final int b(Object r6) {
        int r02 = this.f15007c * 2;
        Object[] r12 = this.f15006b;
        if (r6 != null) goto L11;
        int r62 = 1;
    L5:
        if (r62 >= r02) goto L18;
        if (r12[r62] == null) goto L9;
        r62 = r62 + 2;
        goto L5
    L9:
        return r62 >> 1;
    L18:
        return -1;
    L11:
        int r32 = 1;
    L12:
        if (r32 >= r02) goto L24;
        if (r6.equals(r12[r32]) == true) goto L16;
        r32 = r32 + 2;
        goto L12
    L16:
        return r32 >> 1;
    L24:
        return -1;
    }

    public final int c(int r6, Object r7) {
        int r02 = this.f15007c;
        if (r02 != 0) goto L6;
        return -1;
    L6:
        int r12 = AbstractC1670a.a(r02, r6, this.f15005a);
        if (r12 >= 0) goto L10;
        return r12;
    L10:
        if (kotlin.jvm.internal.l.c(r7, this.f15006b[r12 << 1]) == false) goto L12;
        return r12;
    L12:
        int r22 = r12 + 1;
    L13:
        if (r22 >= r02) goto L20;
        if (this.f15005a[r22] != r6) goto L20;
        if (kotlin.jvm.internal.l.c(r7, this.f15006b[r22 << 1]) == true) goto L18;
        r22 = r22 + 1;
        goto L13
    L18:
        return r22;
    L20:
        int r13 = r12 - 1;
    L21:
        if (r13 < 0) goto L29;
        if (this.f15005a[r13] != r6) goto L29;
        if (kotlin.jvm.internal.l.c(r7, this.f15006b[r13 << 1]) == true) goto L26;
        r13 = r13 - 1;
        goto L21
    L26:
        return r13;
    L29:
        return ~r22;
    }

    public final void clear() {
        if (this.f15007c <= 0) goto L6;
        this.f15005a = AbstractC1670a.f15420a;
        this.f15006b = AbstractC1670a.f15422c;
        this.f15007c = 0;
    L6:
        if (this.f15007c > 0) goto L9;
        return;
    L9:
        throw new ConcurrentModificationException();
    }

    public boolean containsKey(Object r12) {
        if (e(r12) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean containsValue(Object r12) {
        if (b(r12) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final int e(Object r22) {
        if (r22 != null) goto L5;
        return f();
    L5:
        return c(r22.hashCode(), r22);
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L44;
        return true;
    L44:
        if ((r8 instanceof C1590H) == false) goto L25;
        int r22 = this.f15007c;     // Catch: Throwable -> L43
        if (r22 == ((C1590H) r8).f15007c) goto L11;
        return false;
    L11:
        C1590H r82 = (C1590H) r8;     // Catch: Throwable -> L43
        int r32 = 0;
    L12:
        if (r32 >= r22) goto L23;
        Object r42 = g(r32);     // Catch: Throwable -> L43
        Object r52 = k(r32);     // Catch: Throwable -> L43
        Object r6 = r82.get(r42);     // Catch: Throwable -> L43
        if (r52 != null) goto L20;
        if (r6 != null) goto L18;
        if (r82.containsKey(r42) == false) goto L18;
    L22:
        r32 = r32 + 1;     // Catch: Throwable -> L43
    L18:
        return false;
    L20:
        if (r52.equals(r6) == true) goto L22;
        return false;
    L23:
        return true;
    L25:
        if ((r8 instanceof Map) == false) goto L42;
        if (this.f15007c == ((Map) r8).size()) goto L29;
        return false;
    L29:
        int r23 = this.f15007c;     // Catch: Throwable -> L43
        int r33 = 0;
    L30:
        if (r33 >= r23) goto L41;
        Object r43 = g(r33);     // Catch: Throwable -> L43
        Object r53 = k(r33);     // Catch: Throwable -> L43
        Object r62 = ((Map) r8).get(r43);     // Catch: Throwable -> L43
        if (r53 != null) goto L38;
        if (r62 != null) goto L36;
        if (((Map) r8).containsKey(r43) == false) goto L36;
    L40:
        r33 = r33 + 1;
    L36:
        return false;
    L38:
        if (r53.equals(r62) == true) goto L40;
        return false;
    L41:
        return true;
    L42:
        return false;
    }

    public final int f() {
        int r02 = this.f15007c;
        if (r02 != 0) goto L6;
        return -1;
    L6:
        int r12 = AbstractC1670a.a(r02, 0, this.f15005a);
        if (r12 >= 0) goto L10;
        return r12;
    L10:
        if (this.f15006b[r12 << 1] != null) goto L12;
        return r12;
    L12:
        int r22 = r12 + 1;
    L13:
        if (r22 >= r02) goto L20;
        if (this.f15005a[r22] != 0) goto L20;
        if (this.f15006b[r22 << 1] == null) goto L18;
        r22 = r22 + 1;
        goto L13
    L18:
        return r22;
    L20:
        int r13 = r12 - 1;
    L21:
        if (r13 < 0) goto L29;
        if (this.f15005a[r13] != 0) goto L29;
        if (this.f15006b[r13 << 1] == null) goto L26;
        r13 = r13 - 1;
        goto L21
    L26:
        return r13;
    L29:
        return ~r22;
    }

    public final Object g(int r42) {
        boolean r02 = false;
        if (r42 >= 0) goto L5;
    L7:
        if (r02 == true) goto L9;
        AbstractC1670a.c("Expected index to be within 0..size()-1, but was " + r42);
        throw null;
    L9:
        return this.f15006b[r42 << 1];
    L5:
        if (r42 >= this.f15007c) goto L7;
        r02 = true;
        goto L7
    }

    public Object get(Object r22) {
        int r23 = e(r22);
        if (r23 >= 0) goto L7;
        return null;
    L7:
        return this.f15006b[(r23 << 1) + 1];
    }

    public final Object getOrDefault(Object r12, Object r22) {
        int r13 = e(r12);
        if (r13 >= 0) goto L5;
        return r22;
    L5:
        return this.f15006b[(r13 << 1) + 1];
    }

    public final Object h(int r12) {
        if (r12 >= 0) goto L5;
    L7:
        boolean r22 = false;
    L9:
        if (r22 == false) goto L36;
        Object[] r23 = this.f15006b;
        int r42 = r12 << 1;
        Object r52 = r23[r42 + 1];
        int r6 = this.f15007c;
        if (r6 > 1) goto L13;
        clear();
    L33:
        return r52;
    L13:
        int r7 = r6 - 1;
        int[] r8 = this.f15005a;
        int r10 = 8;
        if (r8.length > 8) goto L16;
    L27:
        if (r12 >= r7) goto L29;
        int r02 = r12 + 1;
        AbstractC1544j.V(r12, r02, r6, r8, r8);
        Object[] r122 = this.f15006b;
        AbstractC1544j.Y(r122, r42, r122, r02 << 1, r6 << 1);
    L29:
        Object[] r123 = this.f15006b;
        int r03 = r7 << 1;
        r123[r03] = null;
        r123[r03 + 1] = null;
    L31:
        if (r6 != this.f15007c) goto L35;
        this.f15007c = r7;
        goto L33
    L35:
        throw new ConcurrentModificationException();
    L16:
        if (r6 >= (r8.length / 3)) goto L27;
        if (r6 <= 8) goto L19;
        r10 = r6 + (r6 >> 1);
    L19:
        int[] r32 = Arrays.copyOf(r8, r10);
        kotlin.jvm.internal.l.f(r32, "copyOf(this, newSize)");
        this.f15005a = r32;
        Object[] r33 = Arrays.copyOf(this.f15006b, r10 << 1);
        kotlin.jvm.internal.l.f(r33, "copyOf(this, newSize)");
        this.f15006b = r33;
        if (r6 != this.f15007c) goto L26;
        if (r12 <= 0) goto L23;
        AbstractC1544j.V(0, 0, r12, r8, this.f15005a);
        AbstractC1544j.Y(r23, 0, this.f15006b, 0, r42);
    L23:
        if (r12 >= r7) goto L31;
        int r34 = r12 + 1;
        AbstractC1544j.V(r12, r34, r6, r8, this.f15005a);
        AbstractC1544j.Y(r23, r42, this.f15006b, r34 << 1, r6 << 1);
        goto L31
    L26:
        throw new ConcurrentModificationException();
    L36:
        AbstractC1670a.c("Expected index to be within 0..size()-1, but was " + r12);
        throw null;
    L5:
        if (r12 >= this.f15007c) goto L7;
        r22 = true;
        goto L9
    }

    public final int hashCode() {
        int[] r02 = this.f15005a;
        Object[] r12 = this.f15006b;
        int r22 = this.f15007c;
        int r42 = 1;
        int r52 = 0;
        int r6 = 0;
    L3:
        if (r52 >= r22) goto L9;
        Object r7 = r12[r42];
        int r8 = r02[r52];
        if (r7 == null) goto L7;
        int r72 = r7.hashCode();
    L8:
        r6 = r6 + (r72 ^ r8);
        r52 = r52 + 1;
        r42 = r42 + 2;
        goto L3
    L7:
        r72 = 0;
        goto L8
    L9:
        return r6;
    }

    public final boolean isEmpty() {
        if (this.f15007c > 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final Object j(int r42, Object r52) {
        boolean r02 = false;
        if (r42 >= 0) goto L5;
    L7:
        if (r02 == false) goto L10;
        int r43 = (r42 << 1) + 1;
        Object[] r03 = this.f15006b;
        Object r12 = r03[r43];
        r03[r43] = r52;
        return r12;
    L10:
        AbstractC1670a.c("Expected index to be within 0..size()-1, but was " + r42);
        throw null;
    L5:
        if (r42 >= this.f15007c) goto L7;
        r02 = true;
        goto L7
    }

    public final Object k(int r42) {
        boolean r02 = false;
        if (r42 >= 0) goto L5;
    L7:
        if (r02 == true) goto L9;
        AbstractC1670a.c("Expected index to be within 0..size()-1, but was " + r42);
        throw null;
    L9:
        return this.f15006b[(r42 << 1) + 1];
    L5:
        if (r42 >= this.f15007c) goto L7;
        r02 = true;
        goto L7
    }

    public final Object put(Object r8, Object r9) {
        int r02 = this.f15007c;
        if (r8 == null) goto L5;
        int r12 = r8.hashCode();
    L6:
        if (r8 == null) goto L8;
        int r22 = c(r12, r8);
    L9:
        if (r22 < 0) goto L12;
        int r82 = (r22 << 1) + 1;
        Object[] r03 = this.f15006b;
        Object r13 = r03[r82];
        r03[r82] = r9;
        return r13;
    L12:
        int r23 = ~r22;
        int[] r32 = this.f15005a;
        if (r02 < r32.length) goto L26;
        int r42 = 8;
        if (r02 < 8) goto L18;
        r42 = (r02 >> 1) + r02;
    L21:
        int[] r33 = Arrays.copyOf(r32, r42);
        kotlin.jvm.internal.l.f(r33, "copyOf(this, newSize)");
        this.f15005a = r33;
        Object[] r34 = Arrays.copyOf(this.f15006b, r42 << 1);
        kotlin.jvm.internal.l.f(r34, "copyOf(this, newSize)");
        this.f15006b = r34;
        if (r02 == this.f15007c) goto L26;
        throw new ConcurrentModificationException();
    L18:
        if (r02 >= 4) goto L21;
        r42 = 4;
    L26:
        if (r23 >= r02) goto L28;
        int[] r35 = this.f15005a;
        int r43 = r23 + 1;
        AbstractC1544j.V(r43, r23, r02, r35, r35);
        Object[] r36 = this.f15006b;
        AbstractC1544j.Y(r36, r43 << 1, r36, r23 << 1, this.f15007c << 1);
    L28:
        int r37 = this.f15007c;
        if (r02 != r37) goto L35;
        int[] r04 = this.f15005a;
        if (r23 >= r04.length) goto L35;
        r04[r23] = r12;
        Object[] r05 = this.f15006b;
        int r14 = r23 << 1;
        r05[r14] = r8;
        r05[r14 + 1] = r9;
        this.f15007c = r37 + 1;
        return null;
    L35:
        throw new ConcurrentModificationException();
    L8:
        r22 = f();
        goto L9
    L5:
        r12 = 0;
        goto L6
    }

    public final Object putIfAbsent(Object r22, Object r32) {
        Object r02 = get(r22);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return put(r22, r32);
    }

    public Object remove(Object r12) {
        int r13 = e(r12);
        if (r13 >= 0) goto L7;
        return null;
    L7:
        return h(r13);
    }

    public final Object replace(Object r12, Object r22) {
        int r13 = e(r12);
        if (r13 >= 0) goto L7;
        return null;
    L7:
        return j(r13, r22);
    }

    public final int size() {
        return this.f15007c;
    }

    public final String toString() {
        if (isEmpty() == false) goto L6;
        return "{}";
    L6:
        StringBuilder r12 = new StringBuilder(this.f15007c * 28);
        r12.append('{');
        int r02 = this.f15007c;
        int r22 = 0;
    L7:
        if (r22 >= r02) goto L19;
        if (r22 <= 0) goto L10;
        r12.append(", ");
    L10:
        Object r32 = g(r22);
        if (r32 == r12) goto L13;
        r12.append(r32);
    L14:
        r12.append('=');
        Object r33 = k(r22);
        if (r33 == r12) goto L17;
        r12.append(r33);
    L18:
        r22 = r22 + 1;
        goto L7
    L17:
        r12.append("(this Map)");
        goto L18
    L13:
        r12.append("(this Map)");
        goto L14
    L19:
        r12.append('}');
        String r03 = r12.toString();
        kotlin.jvm.internal.l.f(r03, "StringBuilder(capacity).…builderAction).toString()");
        return r03;
    }

    public final boolean remove(Object r22, Object r32) {
        int r23 = e(r22);
        if (r23 >= 0) goto L5;
        return false;
    L5:
        if (kotlin.jvm.internal.l.c(r32, k(r23)) == false) goto L10;
        h(r23);
        return true;
    L10:
        return false;
    }

    public final boolean replace(Object r22, Object r32, Object r42) {
        int r23 = e(r22);
        if (r23 >= 0) goto L5;
        return false;
    L5:
        if (kotlin.jvm.internal.l.c(r32, k(r23)) == false) goto L10;
        j(r23, r42);
        return true;
    L10:
        return false;
    }
}
