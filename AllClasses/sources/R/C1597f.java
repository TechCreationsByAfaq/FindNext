package r;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import p5.AbstractC1544j;
import p5.AbstractC1545k;
import s.AbstractC1670a;

/* renamed from: r.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1597f implements Collection, Set, C5.b, C5.f {

    /* renamed from: a, reason: collision with root package name */
    public int[] f15025a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f15026b;

    /* renamed from: c, reason: collision with root package name */
    public int f15027c;

    public C1597f(int r22) {
        this.f15025a = AbstractC1670a.f15420a;
        this.f15026b = AbstractC1670a.f15422c;
        if (r22 <= 0) goto L6;
        AbstractC1605n.a(this, r22);
        return;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object r11) {
        int r02 = this.f15027c;
        if (r11 != null) goto L5;
        int r22 = AbstractC1605n.b(this, null, 0);
        int r32 = 0;
    L6:
        if (r22 >= 0) goto L35;
        int r23 = ~r22;
        int[] r42 = this.f15025a;
        if (r02 < r42.length) goto L25;
        int r52 = 8;
        if (r02 < 8) goto L14;
        r52 = (r02 >> 1) + r02;
    L17:
        Object[] r6 = this.f15026b;
        AbstractC1605n.a(this, r52);
        if (r02 != this.f15027c) goto L24;
        int[] r53 = this.f15025a;
        if (r53.length == 0) goto L25;
        AbstractC1544j.Z(0, r42.length, 6, r42, r53);
        AbstractC1544j.a0(r6, 0, this.f15026b, r6.length, 6);
        goto L25
    L24:
        throw new ConcurrentModificationException();
    L14:
        if (r02 >= 4) goto L17;
        r52 = 4;
    L25:
        if (r23 >= r02) goto L27;
        int[] r12 = this.f15025a;
        int r43 = r23 + 1;
        AbstractC1544j.V(r43, r23, r02, r12, r12);
        Object[] r13 = this.f15026b;
        AbstractC1544j.Y(r13, r43, r13, r23, r02);
    L27:
        int r14 = this.f15027c;
        if (r02 != r14) goto L34;
        int[] r03 = this.f15025a;
        if (r23 >= r03.length) goto L34;
        r03[r23] = r32;
        this.f15026b[r23] = r11;
        this.f15027c = r14 + 1;
        return true;
    L34:
        throw new ConcurrentModificationException();
    L35:
        return false;
    L5:
        int r24 = r11.hashCode();
        r32 = r24;
        r22 = AbstractC1605n.b(this, r11, r24);
        goto L6
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection r8) {
        kotlin.jvm.internal.l.g(r8, "elements");
        int r02 = this.f15027c;
        int r12 = r8.size() + r02;
        int r03 = this.f15027c;
        int[] r22 = this.f15025a;
        boolean r42 = false;
        if (r22.length >= r12) goto L8;
        Object[] r32 = this.f15026b;
        AbstractC1605n.a(this, r12);
        int r13 = this.f15027c;
        if (r13 <= 0) goto L8;
        AbstractC1544j.Z(0, r13, 6, r22, this.f15025a);
        AbstractC1544j.a0(r32, 0, this.f15026b, this.f15027c, 6);
    L8:
        if (this.f15027c != r03) goto L15;
        Iterator r82 = r8.iterator();
    L11:
        if (r82.hasNext() == false) goto L13;
        r42 = r42 | add(r82.next());
        goto L11
    L13:
        return r42;
    L15:
        throw new ConcurrentModificationException();
    }

    public final Object c(int r9) {
        int r02 = this.f15027c;
        Object[] r12 = this.f15026b;
        Object r22 = r12[r9];
        if (r02 > 1) goto L5;
        clear();
    L22:
        return r22;
    L5:
        int r32 = r02 - 1;
        int[] r42 = this.f15025a;
        int r6 = 8;
        if (r42.length > 8) goto L8;
    L16:
        if (r9 >= r32) goto L18;
        int r13 = r9 + 1;
        AbstractC1544j.V(r9, r13, r02, r42, r42);
        Object[] r43 = this.f15026b;
        AbstractC1544j.Y(r43, r9, r43, r13, r02);
    L18:
        this.f15026b[r32] = null;
    L20:
        if (r02 != this.f15027c) goto L24;
        this.f15027c = r32;
        goto L22
    L24:
        throw new ConcurrentModificationException();
    L8:
        if (r02 >= (r42.length / 3)) goto L16;
        if (r02 <= 8) goto L11;
        r6 = r02 + (r02 >> 1);
    L11:
        AbstractC1605n.a(this, r6);
        if (r9 <= 0) goto L14;
        AbstractC1544j.Z(0, r9, 6, r42, this.f15025a);
        AbstractC1544j.a0(r12, 0, this.f15026b, r9, 6);
    L14:
        if (r9 >= r32) goto L20;
        int r62 = r9 + 1;
        AbstractC1544j.V(r9, r62, r02, r42, this.f15025a);
        AbstractC1544j.Y(r12, r9, this.f15026b, r62, r02);
        goto L20
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f15027c == 0) goto L6;
        this.f15025a = AbstractC1670a.f15420a;
        this.f15026b = AbstractC1670a.f15422c;
        this.f15027c = 0;
    L6:
        if (this.f15027c != 0) goto L9;
        return;
    L9:
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object r32) {
        if (r32 != null) goto L5;
        int r33 = AbstractC1605n.b(this, null, 0);
    L6:
        if (r33 < 0) goto L9;
        return true;
    L9:
        return false;
    L5:
        r33 = AbstractC1605n.b(this, r32, r32.hashCode());
        goto L6
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection r22) {
        kotlin.jvm.internal.l.g(r22, "elements");
        Iterator r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L8;
        if (contains(r23.next()) == true) goto L4;
        return false;
    L8:
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof Set) == false) goto L16;
        if (this.f15027c != ((Set) r7).size()) goto L16;
        int r12 = this.f15027c;     // Catch: Throwable -> L17
        int r32 = 0;
    L11:
        if (r32 >= r12) goto L23;
        if (((Set) r7).contains(this.f15026b[r32]) == false) goto L16;
        r32 = r32 + 1;
        goto L11
    L23:
        return true;
    L16:
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] r02 = this.f15025a;
        int r12 = this.f15027c;
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r32 = r32 + r02[r22];
        r22 = r22 + 1;
        goto L3
    L5:
        return r32;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        if (this.f15027c > 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1592a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object r32) {
        if (r32 != null) goto L5;
        int r33 = AbstractC1605n.b(this, null, 0);
    L6:
        if (r33 < 0) goto L9;
        c(r33);
        return true;
    L9:
        return false;
    L5:
        r33 = AbstractC1605n.b(this, r32, r32.hashCode());
        goto L6
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection r32) {
        kotlin.jvm.internal.l.g(r32, "elements");
        Iterator r33 = r32.iterator();
        boolean r02 = false;
    L4:
        if (r33.hasNext() == false) goto L6;
        r02 = r02 | remove(r33.next());
        goto L4
    L6:
        return r02;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection r6) {
        kotlin.jvm.internal.l.g(r6, "elements");
        int r02 = this.f15027c - 1;
        boolean r22 = false;
    L4:
        if ((-1) >= r02) goto L9;
        if (AbstractC1545k.q0(r6, this.f15026b[r02]) == true) goto L8;
        c(r02);
        r22 = true;
    L8:
        r02 = r02 - 1;
        goto L4
    L9:
        return r22;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f15027c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC1544j.b0(this.f15026b, 0, this.f15027c);
    }

    public final String toString() {
        if (isEmpty() == false) goto L5;
        return "{}";
    L5:
        StringBuilder r12 = new StringBuilder(this.f15027c * 14);
        r12.append('{');
        int r02 = this.f15027c;
        int r22 = 0;
    L6:
        if (r22 >= r02) goto L14;
        if (r22 <= 0) goto L9;
        r12.append(", ");
    L9:
        Object r32 = this.f15026b[r22];
        if (r32 == this) goto L12;
        r12.append(r32);
    L13:
        r22 = r22 + 1;
        goto L6
    L12:
        r12.append("(this Set)");
        goto L13
    L14:
        r12.append('}');
        String r03 = r12.toString();
        kotlin.jvm.internal.l.f(r03, "StringBuilder(capacity).…builderAction).toString()");
        return r03;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] r42) {
        kotlin.jvm.internal.l.g(r42, "array");
        int r02 = this.f15027c;
        if (r42.length >= r02) goto L6;
        r42 = (Object[]) Array.newInstance(r42.getClass().getComponentType(), r02);
    L8:
        AbstractC1544j.Y(this.f15026b, 0, r42, 0, this.f15027c);
        return r42;
    L6:
        if (r42.length <= r02) goto L8;
        r42[r02] = null;
        goto L8
    }
}
