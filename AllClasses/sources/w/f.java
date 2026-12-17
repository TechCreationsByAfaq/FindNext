package W;

import S.C0464d;
import d4.AbstractC0984a;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.l;
import p5.AbstractC1540f;
import p5.AbstractC1544j;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class f extends AbstractC1540f implements Collection, C5.b {

    /* renamed from: a, reason: collision with root package name */
    public c f7149a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f7150b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f7151c;

    /* renamed from: d, reason: collision with root package name */
    public int f7152d;

    /* renamed from: e, reason: collision with root package name */
    public Z.b f7153e;

    /* renamed from: f, reason: collision with root package name */
    public Object[] f7154f;

    /* renamed from: l, reason: collision with root package name */
    public Object[] f7155l;

    /* renamed from: m, reason: collision with root package name */
    public int f7156m;

    public f(c r12, Object[] r22, Object[] r32, int r42) {
        this.f7149a = r12;
        this.f7150b = r22;
        this.f7151c = r32;
        this.f7152d = r42;
        this.f7153e = new Z.b();
        this.f7154f = r22;
        this.f7155l = r32;
        this.f7156m = r12.c();
    }

    public static void l(Object[] r22, int r32, Iterator r42) {
    L3:
        if (r32 >= 32) goto L7;
        if (r42.hasNext() == false) goto L10;
        r22[r32] = r42.next();
        r32 = r32 + 1;
        goto L3
    L10:
        return;
    }

    public final Object[] A(Object[] r52, int r6, Object[][] r7) {
        J5.b r72 = l.i(r7);
        int r02 = r6 >> 5;
        int r12 = this.f7152d;
        if (r02 >= (1 << r12)) goto L5;
        Object[] r53 = z(r52, r6, r12, r72);
    L7:
        if (r72.hasNext() == false) goto L9;
        this.f7152d += 5;
        r53 = v(r53);
        int r62 = this.f7152d;
        z(r53, 1 << r62, r62, r72);
        goto L7
    L9:
        return r53;
    L5:
        r53 = s(r52);
        goto L7
    }

    public final void B(Object[] r6, Object[] r7, Object[] r8) {
        int r02 = this.f7156m;
        int r12 = r02 >> 5;
        int r22 = this.f7152d;
        if (r12 <= (1 << r22)) goto L5;
        this.f7154f = C(this.f7152d + 5, v(r6), r7);
        this.f7155l = r8;
        this.f7152d += 5;
        this.f7156m++;
        return;
    L5:
        if (r6 != null) goto L7;
        this.f7154f = r7;
        this.f7155l = r8;
        this.f7156m = r02 + 1;
        return;
    L7:
        this.f7154f = C(r22, r6, r7);
        this.f7155l = r8;
        this.f7156m++;
    }

    public final Object[] C(int r42, Object[] r52, Object[] r6) {
        int r02 = AbstractC0984a.G(c() - 1, r42);
        Object[] r53 = s(r52);
        if (r42 != 5) goto L5;
        r53[r02] = r6;
    L6:
        return r53;
    L5:
        r53[r02] = C(r42 - 5, (Object[]) r53[r02], r6);
        goto L6
    }

    public final int D(B5.c r7, Object[] r8, int r9, int r10, H0.a r11, ArrayList r12, ArrayList r13) {
        if (q(r8) == false) goto L5;
        r12.add(r8);
    L5:
        Object r02 = r11.f2760a;
        l.e(r02, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] r03 = (Object[]) r02;
        Object[] r32 = r03;
        int r22 = 0;
    L6:
        if (r22 >= r9) goto L19;
        Object r42 = r8[r22];
        if (((Boolean) r7.invoke(r42)).booleanValue() == true) goto L18;
        if (r10 == 32) goto L12;
    L17:
        r32[r10] = r42;
        r10 = r10 + 1;
        goto L18
    L12:
        if (r12.isEmpty() == true) goto L15;
        Object[] r102 = (Object[]) r12.remove(r12.size() - 1);
    L14:
        r32 = r102;
        r10 = 0;
        goto L17
    L15:
        r102 = u();
    L18:
        r22 = r22 + 1;
        goto L6
    L19:
        r11.f2760a = r32;
        if (r03 == r32) goto L22;
        r13.add(r03);
    L22:
        return r10;
    }

    public final int E(B5.c r7, Object[] r8, int r9, H0.a r10) {
        int r02 = 0;
        Object[] r22 = r8;
        int r32 = r9;
        boolean r12 = false;
    L3:
        if (r02 >= r9) goto L11;
        Object r42 = r8[r02];
        if (((Boolean) r7.invoke(r42)).booleanValue() == false) goto L8;
        if (r12 == true) goto L10;
        r22 = s(r8);
        r12 = true;
        r32 = r02;
    L10:
        r02 = r02 + 1;
        goto L3
    L8:
        if (r12 == false) goto L10;
        r22[r32] = r42;
        r32 = r32 + 1;
        goto L10
    L11:
        r10.f2760a = r22;
        return r32;
    }

    public final int F(B5.c r22, int r32, H0.a r42) {
        int r23 = E(r22, this.f7155l, r32, r42);
        if (r23 != r32) goto L5;
        return r32;
    L5:
        Object r43 = r42.f2760a;
        l.e(r43, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] r44 = (Object[]) r43;
        Arrays.fill(r44, r23, r32, null);
        this.f7155l = r44;
        this.f7156m -= r32 - r23;
        return r23;
    }

    public final boolean G(B5.c r19) {
        int r10 = M();
        Object[] r12 = null;
        H0.a r11 = new H0.a(null);
        boolean r14 = false;
        if (this.f7154f == null) goto L5;
        a r15 = r(0);
        int r7 = 32;
        int r02 = 32;
    L8:
        if (r02 != 32) goto L12;
        if (r15.hasNext() == false) goto L12;
        r02 = E(r19, (Object[]) r15.next(), 32, r11);
    L12:
        if (r02 != 32) goto L18;
        int r03 = F(r19, r10, r11);
        if (r03 != 0) goto L16;
        y(this.f7154f, this.f7156m, this.f7152d);
    L16:
        if (r03 != r10) goto L6;
    L36:
        if (r14 == false) goto L38;
        ((AbstractList) this).modCount++;
    L38:
        return r14;
    L6:
        r14 = true;
        goto L36
    L18:
        int r6 = (r15.f7139a - 1) << 5;
        ArrayList r16 = new ArrayList();
        ArrayList r17 = new ArrayList();
        int r42 = r02;
    L20:
        if (r15.hasNext() == false) goto L22;
        r42 = D(r19, (Object[]) r15.next(), 32, r42, r11, r17, r16);
        r6 = r6;
        r7 = r7;
        goto L20
    L22:
        int r13 = r6;
        int r04 = D(r19, this.f7155l, r10, r42, r11, r17, r16);
        Object r18 = r11.f2760a;
        l.e(r18, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] r110 = (Object[]) r18;
        Arrays.fill(r110, r04, r7, null);
        if (r16.isEmpty() == false) goto L25;
        Object[] r32 = this.f7154f;
        l.d(r32);
    L26:
        int r62 = r13 + (r16.size() << 5);
        if ((r62 & 31) != 0) goto L39;
        if (r62 != 0) goto L30;
        this.f7152d = 0;
    L35:
        this.f7154f = r12;
        this.f7155l = r110;
        this.f7156m = r62 + r04;
        r14 = true;
        goto L36
    L30:
        int r52 = r62 - 1;
    L31:
        int r72 = this.f7152d;
        if ((r52 >> r72) != 0) goto L34;
        this.f7152d = r72 - 5;
        Object[] r33 = r32[0];
        l.e(r33, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r32 = r33;
        goto L31
    L34:
        r12 = w(r32, r52, r72);
        goto L35
    L39:
        C0464d.U("invalid size");
        throw null;
    L25:
        r32 = z(this.f7154f, r13, this.f7152d, r16.iterator());
        goto L26
    L5:
        if (F(r19, r10, r11) == r10) goto L36;
        goto L6
    }

    public final Object[] H(Object[] r7, int r8, int r9, H0.a r10) {
        int r02 = AbstractC0984a.G(r9, r8);
        int r12 = 31;
        if (r8 != 0) goto L7;
        Object r82 = r7[r02];
        Object[] r92 = s(r7);
        AbstractC1544j.Y(r7, r02, r92, r02 + 1, 32);
        r92[31] = r10.f2760a;
        r10.f2760a = r82;
        return r92;
    L7:
        if (r7[31] != null) goto L9;
        r12 = AbstractC0984a.G(J() - 1, r8);
    L9:
        Object[] r72 = s(r7);
        int r83 = r8 - 5;
        int r22 = r02 + 1;
        if (r22 > r12) goto L14;
    L11:
        Object r42 = r72[r12];
        l.e(r42, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r72[r12] = H((Object[]) r42, r83, 0, r10);
        if (r12 == r22) goto L14;
        r12 = r12 - 1;
    L14:
        Object r13 = r72[r02];
        l.e(r13, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r72[r02] = H((Object[]) r13, r83, r9, r10);
        return r72;
    }

    public final Object I(Object[] r7, int r8, int r9, int r10) {
        int r02 = this.f7156m - r8;
        if (r02 != 1) goto L5;
        Object r102 = this.f7155l[0];
        y(r7, r8, r9);
        return r102;
    L5:
        Object[] r22 = this.f7155l;
        Object r32 = r22[r10];
        Object[] r42 = s(r22);
        AbstractC1544j.Y(r22, r10, r42, r10 + 1, r02);
        r42[r02 - 1] = null;
        this.f7154f = r7;
        this.f7155l = r42;
        this.f7156m = (r8 + r02) - 1;
        this.f7152d = r9;
        return r32;
    }

    public final int J() {
        int r02 = this.f7156m;
        if (r02 > 32) goto L7;
        return 0;
    L7:
        return (r02 - 1) & (-32);
    }

    public final Object[] K(Object[] r10, int r11, int r12, Object r13, H0.a r14) {
        int r02 = AbstractC0984a.G(r12, r11);
        Object[] r15 = s(r10);
        if (r11 != 0) goto L8;
        if (r15 == r10) goto L6;
        ((AbstractList) this).modCount++;
    L6:
        r14.f2760a = r15[r02];
        r15[r02] = r13;
        return r15;
    L8:
        Object r102 = r15[r02];
        l.e(r102, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r15[r02] = K((Object[]) r102, r11 - 5, r12, r13, r14);
        return r15;
    }

    public final void L(Collection r6, int r7, Object[] r8, int r9, Object[][] r10, int r11, Object[] r12) {
        int r02 = 1;
        if (r11 < 1) goto L17;
        Object[] r82 = s(r8);
        r10[0] = r82;
        int r22 = r7 & 31;
        int r72 = ((r6.size() + r7) - 1) & 31;
        int r32 = (r9 - r22) + r72;
        if (r32 >= 32) goto L7;
        AbstractC1544j.Y(r82, r72 + 1, r12, r22, r9);
    L12:
        Iterator r62 = r6.iterator();
        l(r82, r22, r62);
    L13:
        if (r02 >= r11) goto L15;
        Object[] r73 = u();
        l(r73, 0, r62);
        r10[r02] = r73;
        r02 = r02 + 1;
        goto L13
    L15:
        l(r12, 0, r62);
        return;
    L7:
        int r33 = r32 - 31;
        if (r11 != 1) goto L10;
        Object[] r42 = r82;
    L11:
        int r34 = r9 - r33;
        AbstractC1544j.Y(r82, 0, r12, r34, r9);
        AbstractC1544j.Y(r82, r72 + 1, r42, r22, r34);
        r12 = r42;
        goto L12
    L10:
        r42 = u();
        r11 = r11 - 1;
        r10[r11] = r42;
        goto L11
    L17:
        C0464d.U("requires at least one nullBuffer");
        throw null;
    }

    public final int M() {
        int r02 = this.f7156m;
        if (r02 > 32) goto L6;
        return r02;
    L6:
        return r02 - ((r02 - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r9, Object r10) {
        AbstractC1693g.o(r9, c());
        if (r9 != c()) goto L6;
        add(r10);
        return;
    L6:
        ((AbstractList) this).modCount++;
        int r02 = J();
        if (r9 < r02) goto L10;
        p(r10, this.f7154f, r9 - r02);
        return;
    L10:
        H0.a r03 = new H0.a(null);
        Object[] r32 = this.f7154f;
        l.d(r32);
        p(r03.f2760a, o(r32, this.f7152d, r9, r10, r03), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r15, Collection r16) {
        AbstractC1693g.o(r15, this.f7156m);
        if (r15 != this.f7156m) goto L7;
        return addAll(r16);
    L7:
        if (r16.isEmpty() == false) goto L9;
        return false;
    L9:
        ((AbstractList) this).modCount++;
        int r11 = (r15 >> 5) << 5;
        int r6 = ((r16.size() + (this.f7156m - r11)) - 1) / 32;
        if (r6 != 0) goto L13;
        int r02 = r15 & 31;
        int r12 = ((r16.size() + r15) - 1) & 31;
        Object[] r22 = this.f7155l;
        Object[] r32 = s(r22);
        AbstractC1544j.Y(r22, r12 + 1, r32, r02, M());
        l(r32, r02, r16.iterator());
        this.f7155l = r32;
        this.f7156m = r16.size() + this.f7156m;
        return true;
    L13:
        Object[][] r122 = new Object[r6][];
        int r42 = M();
        int r52 = r16.size() + this.f7156m;
        if (r52 <= 32) goto L18;
        r52 = r52 - ((r52 - 1) & (-32));
    L18:
        if (r15 < J()) goto L20;
        Object[] r13 = u();
        L(r16, r15, this.f7155l, r42, r122, r6, r13);
    L23:
        this.f7154f = A(this.f7154f, r11, r122);
        this.f7155l = r13;
        this.f7156m = r16.size() + this.f7156m;
        return true;
    L20:
        if (r52 <= r42) goto L22;
        int r33 = r52 - r42;
        r13 = t(r33, this.f7155l);
        n(r16, r15, r33, r122, r6, r13);
        goto L23
    L22:
        Object[] r34 = this.f7155l;
        r13 = u();
        int r53 = r42 - r52;
        AbstractC1544j.Y(r34, 0, r13, r53, r42);
        int r35 = 32 - r53;
        Object[] r7 = t(r35, this.f7155l);
        int r54 = r6 - 1;
        r122[r54] = r7;
        n(r16, r15, r35, r122, r54, r7);
        goto L23
    }

    @Override // p5.AbstractC1540f
    public final int c() {
        return this.f7156m;
    }

    @Override // p5.AbstractC1540f
    public final Object e(int r6) {
        AbstractC1693g.n(r6, c());
        ((AbstractList) this).modCount++;
        int r02 = J();
        if (r6 >= r02) goto L5;
        H0.a r12 = new H0.a(this.f7155l[0]);
        Object[] r22 = this.f7154f;
        l.d(r22);
        I(H(r22, this.f7152d, r6, r12), r02, this.f7152d, 0);
        return r12.f2760a;
    L5:
        return I(this.f7154f, r02, this.f7152d, r6 - r02);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r42) {
        AbstractC1693g.n(r42, c());
        if (J() > r42) goto L5;
        Object[] r02 = this.f7155l;
    L9:
        return r02[r42 & 31];
    L5:
        r02 = this.f7154f;
        l.d(r02);
        int r12 = this.f7152d;
    L6:
        if (r12 <= 0) goto L9;
        Object r03 = r02[AbstractC0984a.G(r42, r12)];
        l.e(r03, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r02 = (Object[]) r03;
        r12 = r12 - 5;
        goto L6
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final c k() {
        Object[] r02 = this.f7154f;
        if (r02 == this.f7150b) goto L5;
    L7:
        this.f7153e = new Z.b();
        this.f7150b = r02;
        Object[] r12 = this.f7155l;
        this.f7151c = r12;
        if (r02 == null) goto L10;
        c r03 = new e(r02, r12, this.f7156m, this.f7152d);
    L14:
        this.f7149a = r03;
        return r03;
    L10:
        if (r12.length != 0) goto L12;
        r03 = i.f7163b;
        goto L14
    L12:
        Object[] r13 = Arrays.copyOf(this.f7155l, this.f7156m);
        l.f(r13, "copyOf(this, newSize)");
        r03 = new i(r13);
        goto L14
    L5:
        if (this.f7155l != this.f7151c) goto L7;
        r03 = this.f7149a;
        goto L14
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int r22) {
        AbstractC1693g.o(r22, this.f7156m);
        return new h(this, r22);
    }

    public final int m() {
        return ((AbstractList) this).modCount;
    }

    public final void n(Collection r10, int r11, int r12, Object[][] r13, int r14, Object[] r15) {
        if (this.f7154f == null) goto L14;
        int r02 = r11 >> 5;
        a r16 = r(J() >> 5);
        int r32 = r14;
        Object[] r22 = r15;
    L6:
        if ((r16.f7139a - 1) == r02) goto L8;
        Object[] r42 = (Object[]) r16.previous();
        AbstractC1544j.Y(r42, 0, r22, 32 - r12, 32);
        r22 = t(r12, r42);
        r32 = r32 - 1;
        r13[r32] = r22;
        goto L6
    L8:
        Object[] r43 = (Object[]) r16.previous();
        int r7 = r14 - (((J() >> 5) - 1) - r02);
        if (r7 >= r14) goto L11;
        r15 = r13[r7];
        l.d(r15);
    L11:
        L(r10, r11, r43, 32, r13, r7, r15);
        return;
    L14:
        throw new IllegalStateException("root is null");
    }

    public final Object[] o(Object[] r8, int r9, int r10, Object r11, H0.a r12) {
        int r02 = AbstractC0984a.G(r10, r9);
        if (r9 != 0) goto L6;
        r12.f2760a = r8[31];
        Object[] r102 = s(r8);
        AbstractC1544j.Y(r8, r02 + 1, r102, r02, 31);
        r102[r02] = r11;
        return r102;
    L6:
        Object[] r82 = s(r8);
        int r92 = r9 - 5;
        Object r13 = r82[r02];
        l.e(r13, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r82[r02] = o((Object[]) r13, r92, r10, r11, r12);
    L7:
        r02 = r02 + 1;
        if (r02 >= 32) goto L12;
        Object r103 = r82[r02];
        if (r103 == null) goto L12;
        r82[r02] = o((Object[]) r103, r92, 0, r12.f2760a, r12);
    L12:
        return r82;
    }

    public final void p(Object r6, Object[] r7, int r8) {
        int r02 = M();
        Object[] r12 = s(this.f7155l);
        if (r02 >= 32) goto L5;
        AbstractC1544j.Y(this.f7155l, r8 + 1, r12, r8, r02);
        r12[r8] = r6;
        this.f7154f = r7;
        this.f7155l = r12;
        this.f7156m++;
        return;
    L5:
        Object[] r03 = this.f7155l;
        Object r32 = r03[31];
        AbstractC1544j.Y(r03, r8 + 1, r12, r8, 31);
        r12[r8] = r6;
        B(r7, r12, v(r32));
    }

    public final boolean q(Object[] r32) {
        if (r32.length == 33) goto L5;
    L7:
        return false;
    L5:
        if (r32[32] != this.f7153e) goto L7;
        return true;
    }

    public final a r(int r52) {
        Object[] r02 = this.f7154f;
        if (r02 == null) goto L11;
        int r12 = J() >> 5;
        AbstractC1693g.o(r52, r12);
        int r22 = this.f7152d;
        if (r22 != 0) goto L9;
        return new d(r02, r52);
    L9:
        return new j(r02, r52, r12, r22 / 5);
    L11:
        throw new IllegalStateException("Invalid root");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection r32) {
        return G(new b(1, r32));
    }

    public final Object[] s(Object[] r52) {
        if (r52 != null) goto L6;
        return u();
    L6:
        if (q(r52) == false) goto L8;
        return r52;
    L8:
        Object[] r02 = u();
        int r12 = r52.length;
        if (r12 <= 32) goto L11;
        r12 = 32;
    L11:
        AbstractC1544j.a0(r52, 0, r02, r12, 6);
        return r02;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int r9, Object r10) {
        AbstractC1693g.n(r9, c());
        if (J() > r9) goto L9;
        Object[] r02 = s(this.f7155l);
        if (r02 == this.f7155l) goto L7;
        ((AbstractList) this).modCount++;
    L7:
        int r92 = r9 & 31;
        Object r12 = r02[r92];
        r02[r92] = r10;
        this.f7155l = r02;
        return r12;
    L9:
        H0.a r03 = new H0.a(null);
        Object[] r32 = this.f7154f;
        l.d(r32);
        this.f7154f = K(r32, this.f7152d, r9, r10, r03);
        return r03.f2760a;
    }

    public final Object[] t(int r42, Object[] r52) {
        if (q(r52) == false) goto L6;
        AbstractC1544j.Y(r52, r42, r52, 0, 32 - r42);
        return r52;
    L6:
        Object[] r02 = u();
        AbstractC1544j.Y(r52, r42, r02, 0, 32 - r42);
        return r02;
    }

    public final Object[] u() {
        Object[] r02 = new Object[33];
        r02[32] = this.f7153e;
        return r02;
    }

    public final Object[] v(Object r32) {
        Object[] r02 = new Object[33];
        r02[0] = r32;
        r02[32] = this.f7153e;
        return r02;
    }

    public final Object[] w(Object[] r6, int r7, int r8) {
        if (r8 < 0) goto L5;
        boolean r12 = true;
    L7:
        if (r12 == false) goto L22;
        if (r8 != 0) goto L10;
        return r6;
    L10:
        int r13 = AbstractC0984a.G(r7, r8);
        Object r32 = r6[r13];
        l.e(r32, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object r72 = w((Object[]) r32, r7, r8 - 5);
        if (r13 >= 31) goto L19;
        int r82 = r13 + 1;
        if (r6[r82] == null) goto L19;
        if (q(r6) == false) goto L17;
        Arrays.fill(r6, r82, 32, null);
    L17:
        Object[] r22 = u();
        AbstractC1544j.Y(r6, 0, r22, 0, r82);
        r6 = r22;
    L19:
        if (r72 == r6[r13]) goto L24;
        Object[] r62 = s(r6);
        r62[r13] = r72;
        return r62;
    L24:
        return r6;
    L22:
        C0464d.U("shift should be positive");
        throw null;
    L5:
        r12 = false;
        goto L7
    }

    public final Object[] x(Object[] r6, int r7, int r8, H0.a r9) {
        int r02 = AbstractC0984a.G(r8 - 1, r7);
        if (r7 != 5) goto L5;
        r9.f2760a = r6[r02];
        Object[] r72 = null;
    L6:
        if (r72 != null) goto L9;
        if (r02 != 0) goto L9;
        return null;
    L9:
        Object[] r62 = s(r6);
        r62[r02] = r72;
        return r62;
    L5:
        Object r32 = r6[r02];
        l.e(r32, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r72 = x((Object[]) r32, r7 - 5, r8, r9);
        goto L6
    }

    public final void y(Object[] r42, int r52, int r6) {
        if (r6 != 0) goto L9;
        this.f7154f = null;
        if (r42 != null) goto L7;
        r42 = new Object[0];
    L7:
        this.f7155l = r42;
        this.f7156m = r52;
        this.f7152d = r6;
        return;
    L9:
        H0.a r22 = new H0.a(null);
        l.d(r42);
        Object[] r43 = x(r42, r6, r52, r22);
        l.d(r43);
        Object r12 = r22.f2760a;
        l.e(r12, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f7155l = (Object[]) r12;
        this.f7156m = r52;
        if (r43[1] != null) goto L12;
        this.f7154f = (Object[]) r43[0];
        this.f7152d = r6 - 5;
        return;
    L12:
        this.f7154f = r43;
        this.f7152d = r6;
    }

    public final Object[] z(Object[] r52, int r6, int r7, Iterator r8) {
        if (r8.hasNext() == true) goto L5;
        C0464d.U("invalid buffersIterator");
        throw null;
    L5:
        if (r7 < 0) goto L7;
        boolean r32 = true;
    L8:
        if (r32 == false) goto L19;
        if (r7 == 0) goto L11;
        Object[] r53 = s(r52);
        int r12 = AbstractC0984a.G(r6, r7);
        int r72 = r7 - 5;
        r53[r12] = z((Object[]) r53[r12], r6, r72, r8);
    L13:
        r12 = r12 + 1;
        if (r12 >= 32) goto L18;
        if (r8.hasNext() == false) goto L18;
        r53[r12] = z((Object[]) r53[r12], 0, r72, r8);
    L18:
        return r53;
    L11:
        return (Object[]) r8.next();
    L19:
        C0464d.U("negative shift");
        throw null;
    L7:
        r32 = false;
        goto L8
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r42) {
        ((AbstractList) this).modCount++;
        int r02 = M();
        if (r02 >= 32) goto L5;
        Object[] r22 = s(this.f7155l);
        r22[r02] = r42;
        this.f7155l = r22;
        this.f7156m = c() + 1;
    L6:
        return true;
    L5:
        B(this.f7154f, this.f7155l, v(r42));
        goto L6
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r8) {
        if (r8.isEmpty() == false) goto L5;
        return false;
    L5:
        ((AbstractList) this).modCount++;
        int r02 = M();
        Iterator r32 = r8.iterator();
        if ((32 - r02) < r8.size()) goto L8;
        Object[] r12 = s(this.f7155l);
        l(r12, r02, r32);
        this.f7155l = r12;
        this.f7156m = r8.size() + this.f7156m;
    L12:
        return true;
    L8:
        int r42 = ((r8.size() + r02) - 1) / 32;
        Object[][] r52 = new Object[r42][];
        Object[] r6 = s(this.f7155l);
        l(r6, r02, r32);
        r52[0] = r6;
        int r03 = 1;
    L9:
        if (r03 >= r42) goto L11;
        Object[] r62 = u();
        l(r62, 0, r32);
        r52[r03] = r62;
        r03 = r03 + 1;
        goto L9
    L11:
        this.f7154f = A(this.f7154f, J(), r52);
        Object[] r04 = u();
        l(r04, 0, r32);
        this.f7155l = r04;
        this.f7156m = r8.size() + this.f7156m;
        goto L12
    }
}
