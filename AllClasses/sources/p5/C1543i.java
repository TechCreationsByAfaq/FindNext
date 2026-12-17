package p5;

import A.AbstractC0028w;
import d4.AbstractC0984a;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: p5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1543i extends AbstractC1540f {

    /* renamed from: d, reason: collision with root package name */
    public static final Object[] f14909d = null;

    /* renamed from: a, reason: collision with root package name */
    public int f14910a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f14911b;

    /* renamed from: c, reason: collision with root package name */
    public int f14912c;

    static {
        f14909d = new Object[0];
    }

    public C1543i() {
        this.f14911b = f14909d;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r8, Object r9) {
        int r02 = this.f14912c;
        if (r8 < 0) goto L33;
        if (r8 > r02) goto L33;
        if (r8 != r02) goto L8;
        addLast(r9);
        return;
    L8:
        if (r8 != 0) goto L11;
        addFirst(r9);
        return;
    L11:
        q();
        l(this.f14912c + 1);
        int r03 = p(this.f14910a + r8);
        int r22 = this.f14912c;
        if (r8 < ((r22 + 1) >> 1)) goto L14;
        int r82 = p(r22 + this.f14910a);
        if (r03 >= r82) goto L28;
        Object[] r23 = this.f14911b;
        AbstractC1544j.Y(r23, r03 + 1, r23, r03, r82);
    L29:
        this.f14911b[r03] = r9;
    L30:
        this.f14912c++;
        return;
    L28:
        Object[] r24 = this.f14911b;
        AbstractC1544j.Y(r24, 1, r24, 0, r82);
        Object[] r83 = this.f14911b;
        r83[0] = r83[r83.length - 1];
        AbstractC1544j.Y(r83, r03 + 1, r83, r03, r83.length - 1);
        goto L29
    L14:
        if (r03 != 0) goto L16;
        Object[] r04 = this.f14911b;
        kotlin.jvm.internal.l.g(r04, "<this>");
        r03 = r04.length;
    L16:
        int r05 = r03 - 1;
        int r25 = this.f14910a;
        if (r25 != 0) goto L19;
        Object[] r26 = this.f14911b;
        kotlin.jvm.internal.l.g(r26, "<this>");
        int r84 = r26.length - 1;
    L20:
        int r27 = this.f14910a;
        if (r05 < r27) goto L23;
        Object[] r32 = this.f14911b;
        r32[r84] = r32[r27];
        AbstractC1544j.Y(r32, r27, r32, r27 + 1, r05 + 1);
    L24:
        this.f14911b[r05] = r9;
        this.f14910a = r84;
        goto L30
    L23:
        Object[] r33 = this.f14911b;
        AbstractC1544j.Y(r33, r27 - 1, r33, r27, r33.length);
        Object[] r28 = this.f14911b;
        r28[r28.length - 1] = r28[0];
        AbstractC1544j.Y(r28, 0, r28, 1, r05 + 1);
        goto L24
    L19:
        r84 = r25 - 1;
    L33:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r8, r02, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r9, Collection r10) {
        kotlin.jvm.internal.l.g(r10, "elements");
        int r02 = this.f14912c;
        if (r9 < 0) goto L43;
        if (r9 > r02) goto L43;
        if (r10.isEmpty() == false) goto L9;
        return false;
    L9:
        if (r9 == this.f14912c) goto L11;
        q();
        int r03 = this.f14912c;
        l(r10.size() + r03);
        int r04 = this.f14910a;
        int r05 = p(this.f14912c + r04);
        int r22 = p(this.f14910a + r9);
        int r32 = r10.size();
        if (r9 >= ((this.f14912c + 1) >> 1)) goto L27;
        int r92 = this.f14910a;
        int r06 = r92 - r32;
        if (r22 < r92) goto L22;
        if (r06 < 0) goto L18;
        Object[] r12 = this.f14911b;
        AbstractC1544j.Y(r12, r06, r12, r92, r22);
    L26:
        this.f14910a = r06;
        k(n(r22 - r32), r10);
    L41:
        return true;
    L18:
        Object[] r42 = this.f14911b;
        r06 = r06 + r42.length;
        int r6 = r22 - r92;
        int r7 = r42.length - r06;
        if (r7 < r6) goto L21;
        AbstractC1544j.Y(r42, r06, r42, r92, r22);
        goto L26
    L21:
        AbstractC1544j.Y(r42, r06, r42, r92, r92 + r7);
        Object[] r93 = this.f14911b;
        AbstractC1544j.Y(r93, 0, r93, this.f14910a + r7, r22);
        goto L26
    L22:
        Object[] r43 = this.f14911b;
        AbstractC1544j.Y(r43, r06, r43, r92, r43.length);
        if (r32 < r22) goto L25;
        Object[] r94 = this.f14911b;
        AbstractC1544j.Y(r94, r94.length - r32, r94, 0, r22);
        goto L26
    L25:
        Object[] r95 = this.f14911b;
        AbstractC1544j.Y(r95, r95.length - r32, r95, 0, r32);
        Object[] r96 = this.f14911b;
        AbstractC1544j.Y(r96, 0, r96, r32, r22);
        goto L26
    L27:
        int r97 = r22 + r32;
        if (r22 >= r05) goto L36;
        int r33 = r32 + r05;
        Object[] r44 = this.f14911b;
        if (r33 > r44.length) goto L33;
        AbstractC1544j.Y(r44, r97, r44, r22, r05);
    L40:
        k(r22, r10);
        goto L41
    L33:
        if (r97 < r44.length) goto L35;
        AbstractC1544j.Y(r44, r97 - r44.length, r44, r22, r05);
        goto L40
    L35:
        int r34 = r05 - (r33 - r44.length);
        AbstractC1544j.Y(r44, 0, r44, r34, r05);
        Object[] r07 = this.f14911b;
        AbstractC1544j.Y(r07, r97, r07, r22, r34);
        goto L40
    L36:
        Object[] r45 = this.f14911b;
        AbstractC1544j.Y(r45, r32, r45, 0, r05);
        Object[] r08 = this.f14911b;
        if (r97 < r08.length) goto L39;
        AbstractC1544j.Y(r08, r97 - r08.length, r08, r22, r08.length);
        goto L40
    L39:
        AbstractC1544j.Y(r08, 0, r08, r08.length - r32, r08.length);
        Object[] r09 = this.f14911b;
        AbstractC1544j.Y(r09, r97, r09, r22, r09.length - r32);
        goto L40
    L11:
        return addAll(r10);
    L43:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r9, r02, ", size: "));
    }

    public final void addFirst(Object r32) {
        q();
        l(this.f14912c + 1);
        int r02 = this.f14910a;
        if (r02 != 0) goto L5;
        Object[] r03 = this.f14911b;
        kotlin.jvm.internal.l.g(r03, "<this>");
        r02 = r03.length;
    L5:
        int r04 = r02 - 1;
        this.f14910a = r04;
        this.f14911b[r04] = r32;
        this.f14912c++;
    }

    public final void addLast(Object r42) {
        q();
        l(c() + 1);
        Object[] r02 = this.f14911b;
        int r12 = this.f14910a;
        r02[p(c() + r12)] = r42;
        this.f14912c = c() + 1;
    }

    @Override // p5.AbstractC1540f
    public final int c() {
        return this.f14912c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (isEmpty() == true) goto L5;
        q();
        int r02 = this.f14910a;
        int r03 = p(c() + r02);
        o(this.f14910a, r03);
    L5:
        this.f14910a = 0;
        this.f14912c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object r22) {
        if (indexOf(r22) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // p5.AbstractC1540f
    public final Object e(int r9) {
        int r02 = this.f14912c;
        if (r9 < 0) goto L27;
        if (r9 >= r02) goto L27;
        if (r9 == AbstractC1546l.d0(this)) goto L8;
        if (r9 == 0) goto L11;
        q();
        int r03 = p(this.f14910a + r9);
        Object[] r12 = this.f14911b;
        Object r22 = r12[r03];
        if (r9 >= (this.f14912c >> 1)) goto L19;
        int r92 = this.f14910a;
        if (r03 < r92) goto L17;
        AbstractC1544j.Y(r12, r92 + 1, r12, r92, r03);
    L18:
        Object[] r93 = this.f14911b;
        int r04 = this.f14910a;
        r93[r04] = null;
        this.f14910a = m(r04);
    L24:
        this.f14912c--;
        return r22;
    L17:
        AbstractC1544j.Y(r12, 1, r12, 0, r03);
        Object[] r94 = this.f14911b;
        r94[0] = r94[r94.length - 1];
        int r05 = this.f14910a;
        AbstractC1544j.Y(r94, r05 + 1, r94, r05, r94.length - 1);
        goto L18
    L19:
        int r95 = p(AbstractC1546l.d0(this) + this.f14910a);
        if (r03 > r95) goto L22;
        Object[] r13 = this.f14911b;
        AbstractC1544j.Y(r13, r03, r13, r03 + 1, r95 + 1);
    L23:
        this.f14911b[r95] = null;
        goto L24
    L22:
        Object[] r14 = this.f14911b;
        AbstractC1544j.Y(r14, r03, r14, r03 + 1, r14.length);
        Object[] r06 = this.f14911b;
        r06[r06.length - 1] = r06[0];
        AbstractC1544j.Y(r06, 0, r06, 1, r95 + 1);
        goto L23
    L11:
        return removeFirst();
    L8:
        return removeLast();
    L27:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r9, r02, ", size: "));
    }

    public final Object first() {
        if (isEmpty() == true) goto L7;
        return this.f14911b[this.f14910a];
    L7:
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r52) {
        int r02 = c();
        if (r52 < 0) goto L8;
        if (r52 >= r02) goto L8;
        return this.f14911b[p(this.f14910a + r52)];
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r52, r02, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r52) {
        int r02 = this.f14910a;
        int r03 = p(c() + r02);
        int r12 = this.f14910a;
        if (r12 >= r03) goto L11;
    L4:
        if (r12 >= r03) goto L32;
        if (kotlin.jvm.internal.l.c(r52, this.f14911b[r12]) == true) goto L7;
        r12 = r12 + 1;
        goto L4
    L7:
        int r53 = this.f14910a;
    L9:
        return r12 - r53;
    L32:
        return -1;
    L11:
        if (r12 < r03) goto L24;
        int r22 = this.f14911b.length;
    L13:
        if (r12 >= r22) goto L18;
        if (kotlin.jvm.internal.l.c(r52, this.f14911b[r12]) == true) goto L16;
        r12 = r12 + 1;
        goto L13
    L16:
        r53 = this.f14910a;
        goto L9
    L18:
        int r13 = 0;
    L19:
        if (r13 >= r03) goto L33;
        if (kotlin.jvm.internal.l.c(r52, this.f14911b[r13]) == true) goto L22;
        r13 = r13 + 1;
        goto L19
    L22:
        r12 = r13 + this.f14911b.length;
        r53 = this.f14910a;
        goto L9
    L33:
        return -1;
    L24:
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        if (c() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void k(int r52, Collection r6) {
        Iterator r02 = r6.iterator();
        int r12 = this.f14911b.length;
    L3:
        if (r52 >= r12) goto L7;
        if (r02.hasNext() == false) goto L7;
        this.f14911b[r52] = r02.next();
        r52 = r52 + 1;
    L7:
        int r53 = this.f14910a;
        int r13 = 0;
    L8:
        if (r13 >= r53) goto L12;
        if (r02.hasNext() == false) goto L12;
        this.f14911b[r13] = r02.next();
        r13 = r13 + 1;
    L12:
        int r54 = this.f14912c;
        this.f14912c = r6.size() + r54;
    }

    public final void l(int r52) {
        if (r52 < 0) goto L24;
        Object[] r02 = this.f14911b;
        if (r52 > r02.length) goto L7;
        return;
    L7:
        if (r02 == f14909d) goto L9;
        int r12 = r02.length;
        int r13 = r12 + (r12 >> 1);
        if ((r13 - r52) >= 0) goto L17;
        r13 = r52;
    L17:
        if ((r13 - 2147483639) <= 0) goto L21;
        if (r52 <= 2147483639) goto L20;
        r13 = Integer.MAX_VALUE;
        goto L21
    L20:
        r13 = 2147483639;
    L21:
        Object[] r53 = new Object[r13];
        AbstractC1544j.Y(r02, 0, r53, this.f14910a, r02.length);
        Object[] r03 = this.f14911b;
        int r14 = r03.length;
        int r22 = this.f14910a;
        AbstractC1544j.Y(r03, r14 - r22, r53, 0, r22);
        this.f14910a = 0;
        this.f14911b = r53;
        return;
    L9:
        if (r52 >= 10) goto L11;
        r52 = 10;
    L11:
        this.f14911b = new Object[r52];
        return;
    L24:
        throw new IllegalStateException("Deque is too big.");
    }

    public final Object last() {
        if (isEmpty() == true) goto L7;
        Object[] r02 = this.f14911b;
        int r12 = this.f14910a;
        return r02[p(AbstractC1546l.d0(this) + r12)];
    L7:
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object r52) {
        int r02 = p(this.f14912c + this.f14910a);
        int r12 = this.f14910a;
        if (r12 >= r02) goto L13;
        int r03 = r02 - 1;
        if (r12 <= r03) goto L7;
    L27:
        return -1;
    L7:
        if (kotlin.jvm.internal.l.c(r52, this.f14911b[r03]) == true) goto L8;
        if (r03 == r12) goto L27;
        r03 = r03 - 1;
        goto L7
    L8:
        int r53 = this.f14910a;
    L10:
        return r03 - r53;
    L13:
        if (r12 <= r02) goto L27;
        int r04 = r02 - 1;
    L15:
        if ((-1) >= r04) goto L20;
        if (kotlin.jvm.internal.l.c(r52, this.f14911b[r04]) == true) goto L18;
        r04 = r04 - 1;
        goto L15
    L18:
        r03 = r04 + this.f14911b.length;
        r53 = this.f14910a;
        goto L10
    L20:
        Object[] r05 = this.f14911b;
        kotlin.jvm.internal.l.g(r05, "<this>");
        r03 = r05.length - 1;
        int r13 = this.f14910a;
        if (r13 > r03) goto L27;
    L23:
        if (kotlin.jvm.internal.l.c(r52, this.f14911b[r03]) == true) goto L24;
        if (r03 == r13) goto L27;
        r03 = r03 - 1;
        goto L23
    L24:
        r53 = this.f14910a;
        goto L10
    }

    public final int m(int r32) {
        kotlin.jvm.internal.l.g(this.f14911b, "<this>");
        if (r32 != (r0.length - 1)) goto L6;
        return 0;
    L6:
        return r32 + 1;
    }

    public final int n(int r22) {
        if (r22 < 0) goto L4;
        return r22;
    L4:
        return r22 + this.f14911b.length;
    }

    public final void o(int r32, int r42) {
        if (r32 >= r42) goto L4;
        AbstractC1544j.c0(this.f14911b, r32, r42);
        return;
    L4:
        Object[] r02 = this.f14911b;
        AbstractC1544j.c0(r02, r32, r02.length);
        AbstractC1544j.c0(this.f14911b, 0, r42);
    }

    public final int p(int r32) {
        Object[] r02 = this.f14911b;
        if (r32 >= r02.length) goto L5;
        return r32;
    L5:
        return r32 - r02.length;
    }

    public final void q() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object r22) {
        int r23 = indexOf(r22);
        if (r23 != (-1)) goto L6;
        return false;
    L6:
        e(r23);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection r11) {
        kotlin.jvm.internal.l.g(r11, "elements");
        boolean r12 = false;
        r12 = false;
        int r13 = 0;
        r12 = false;
        if (isEmpty() == false) goto L5;
    L35:
        return r12;
    L5:
        if (this.f14911b.length == 0) goto L35;
        int r02 = p(this.f14912c + this.f14910a);
        int r22 = this.f14910a;
        if (r22 >= r02) goto L17;
        int r42 = r22;
    L10:
        if (r22 >= r02) goto L16;
        Object r52 = this.f14911b[r22];
        if (r11.contains(r52) == true) goto L14;
        this.f14911b[r42] = r52;
        r42 = r42 + 1;
    L15:
        r22 = r22 + 1;
        goto L10
    L14:
        r12 = true;
        goto L15
    L16:
        AbstractC1544j.c0(this.f14911b, r42, r02);
    L33:
        if (r12 == false) goto L35;
        q();
        this.f14912c = n(r42 - this.f14910a);
        goto L35
    L17:
        int r43 = this.f14911b.length;
        boolean r6 = false;
        int r53 = r22;
    L19:
        if (r22 >= r43) goto L25;
        Object[] r8 = this.f14911b;
        Object r9 = r8[r22];
        r8[r22] = null;
        if (r11.contains(r9) == true) goto L23;
        this.f14911b[r53] = r9;
        r53 = r53 + 1;
    L24:
        r22 = r22 + 1;
        goto L19
    L23:
        r6 = true;
        goto L24
    L25:
        r42 = p(r53);
    L26:
        if (r13 >= r02) goto L32;
        Object[] r23 = this.f14911b;
        Object r54 = r23[r13];
        r23[r13] = null;
        if (r11.contains(r54) == true) goto L30;
        this.f14911b[r42] = r54;
        r42 = m(r42);
    L31:
        r13 = r13 + 1;
        goto L26
    L30:
        r6 = true;
        goto L31
    L32:
        r12 = r6;
        goto L33
    }

    public final Object removeFirst() {
        if (isEmpty() == true) goto L7;
        q();
        Object[] r02 = this.f14911b;
        int r12 = this.f14910a;
        Object r22 = r02[r12];
        r02[r12] = null;
        this.f14910a = m(r12);
        this.f14912c = c() - 1;
        return r22;
    L7:
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (isEmpty() == true) goto L7;
        q();
        int r02 = p(AbstractC1546l.d0(this) + this.f14910a);
        Object[] r12 = this.f14911b;
        Object r22 = r12[r02];
        r12[r02] = null;
        this.f14912c = c() - 1;
        return r22;
    L7:
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r8, int r9) {
        AbstractC0984a.m(r8, r9, this.f14912c);
        int r02 = r9 - r8;
        if (r02 != 0) goto L6;
        return;
    L6:
        if (r02 != this.f14912c) goto L10;
        clear();
        return;
    L10:
        if (r02 != 1) goto L13;
        e(r8);
        return;
    L13:
        q();
        if (r8 >= (this.f14912c - r9)) goto L19;
        int r22 = p((r8 - 1) + this.f14910a);
        int r92 = p((r9 - 1) + this.f14910a);
    L16:
        if (r8 <= 0) goto L18;
        int r12 = r22 + 1;
        int r32 = Math.min(r8, Math.min(r12, r92 + 1));
        Object[] r42 = this.f14911b;
        int r93 = r92 - r32;
        int r23 = r22 - r32;
        AbstractC1544j.Y(r42, r93 + 1, r42, r23 + 1, r12);
        r22 = n(r23);
        r92 = n(r93);
        r8 = r8 - r32;
        goto L16
    L18:
        int r82 = p(this.f14910a + r02);
        o(this.f14910a, r82);
        this.f14910a = r82;
    L24:
        this.f14912c -= r02;
        return;
    L19:
        int r13 = p(this.f14910a + r9);
        int r83 = p(this.f14910a + r8);
        int r24 = this.f14912c;
    L20:
        r24 = r24 - r9;
        if (r24 <= 0) goto L23;
        Object[] r94 = this.f14911b;
        r9 = Math.min(r24, Math.min(r94.length - r13, r94.length - r83));
        Object[] r33 = this.f14911b;
        int r43 = r13 + r9;
        AbstractC1544j.Y(r33, r83, r33, r13, r43);
        r13 = p(r43);
        r83 = p(r83 + r9);
        goto L20
    L23:
        int r84 = p(this.f14912c + this.f14910a);
        o(n(r84 - r02), r84);
        goto L24
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection r11) {
        kotlin.jvm.internal.l.g(r11, "elements");
        boolean r12 = false;
        r12 = false;
        int r13 = 0;
        r12 = false;
        if (isEmpty() == false) goto L5;
    L35:
        return r12;
    L5:
        if (this.f14911b.length == 0) goto L35;
        int r02 = p(this.f14912c + this.f14910a);
        int r22 = this.f14910a;
        if (r22 >= r02) goto L17;
        int r42 = r22;
    L10:
        if (r22 >= r02) goto L16;
        Object r52 = this.f14911b[r22];
        if (r11.contains(r52) == false) goto L14;
        this.f14911b[r42] = r52;
        r42 = r42 + 1;
    L15:
        r22 = r22 + 1;
        goto L10
    L14:
        r12 = true;
        goto L15
    L16:
        AbstractC1544j.c0(this.f14911b, r42, r02);
    L33:
        if (r12 == false) goto L35;
        q();
        this.f14912c = n(r42 - this.f14910a);
        goto L35
    L17:
        int r43 = this.f14911b.length;
        boolean r6 = false;
        int r53 = r22;
    L19:
        if (r22 >= r43) goto L25;
        Object[] r8 = this.f14911b;
        Object r9 = r8[r22];
        r8[r22] = null;
        if (r11.contains(r9) == false) goto L23;
        this.f14911b[r53] = r9;
        r53 = r53 + 1;
    L24:
        r22 = r22 + 1;
        goto L19
    L23:
        r6 = true;
        goto L24
    L25:
        r42 = p(r53);
    L26:
        if (r13 >= r02) goto L32;
        Object[] r23 = this.f14911b;
        Object r54 = r23[r13];
        r23[r13] = null;
        if (r11.contains(r54) == false) goto L30;
        this.f14911b[r42] = r54;
        r42 = m(r42);
    L31:
        r13 = r13 + 1;
        goto L26
    L30:
        r6 = true;
        goto L31
    L32:
        r12 = r6;
        goto L33
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int r42, Object r52) {
        int r02 = c();
        if (r42 < 0) goto L8;
        if (r42 >= r02) goto L8;
        int r43 = p(this.f14910a + r42);
        Object[] r03 = this.f14911b;
        Object r12 = r03[r43];
        r03[r43] = r52;
        return r12;
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r42, r02, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[c()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] r6) {
        kotlin.jvm.internal.l.g(r6, "array");
        int r02 = r6.length;
        int r12 = this.f14912c;
        if (r02 >= r12) goto L6;
        Object r62 = Array.newInstance(r6.getClass().getComponentType(), r12);
        kotlin.jvm.internal.l.e(r62, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        r6 = (Object[]) r62;
    L6:
        int r03 = this.f14910a;
        int r04 = p(this.f14912c + r03);
        int r13 = this.f14910a;
        if (r13 >= r04) goto L10;
        AbstractC1544j.a0(this.f14911b, r13, r6, r04, 2);
    L12:
        int r05 = this.f14912c;
        if (r05 >= r6.length) goto L15;
        r6[r05] = null;
    L15:
        return r6;
    L10:
        if (isEmpty() == true) goto L12;
        Object[] r14 = this.f14911b;
        AbstractC1544j.Y(r14, 0, r6, this.f14910a, r14.length);
        Object[] r15 = this.f14911b;
        AbstractC1544j.Y(r15, r15.length - this.f14910a, r6, 0, r04);
        goto L12
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r12) {
        addLast(r12);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r32) {
        kotlin.jvm.internal.l.g(r32, "elements");
        if (r32.isEmpty() == false) goto L6;
        return false;
    L6:
        q();
        int r02 = c();
        l(r32.size() + r02);
        int r03 = this.f14910a;
        k(p(c() + r03), r32);
        return true;
    }
}
