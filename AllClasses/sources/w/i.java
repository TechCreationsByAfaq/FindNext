package W;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.l;
import p5.AbstractC1544j;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class i extends c {

    /* renamed from: b, reason: collision with root package name */
    public static final i f7163b = null;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f7164a;

    static {
        f7163b = new i(new Object[0]);
    }

    public i(Object[] r12) {
        this.f7164a = r12;
    }

    @Override // p5.AbstractC1535a
    public final int c() {
        return this.f7164a.length;
    }

    @Override // W.c
    public final c e(int r7, Object r8) {
        Object[] r02 = this.f7164a;
        AbstractC1693g.o(r7, r02.length);
        if (r7 != r02.length) goto L7;
        return k(r8);
    L7:
        if (r02.length >= 32) goto L10;
        Object[] r12 = new Object[r02.length + 1];
        AbstractC1544j.a0(r02, 0, r12, r7, 6);
        AbstractC1544j.Y(r02, r7 + 1, r12, r7, r02.length);
        r12[r7] = r8;
        return new i(r12);
    L10:
        Object[] r13 = Arrays.copyOf(r02, r02.length);
        l.f(r13, "copyOf(this, size)");
        AbstractC1544j.Y(r02, r7 + 1, r13, r7, r02.length - 1);
        r13[r7] = r8;
        Object[] r82 = new Object[32];
        r82[0] = r02[31];
        return new e(r13, r82, r02.length + 1, 0);
    }

    @Override // java.util.List
    public final Object get(int r22) {
        AbstractC1693g.n(r22, c());
        return this.f7164a[r22];
    }

    @Override // p5.AbstractC1538d, java.util.List
    public final int indexOf(Object r22) {
        return AbstractC1544j.g0(this.f7164a, r22);
    }

    @Override // W.c
    public final c k(Object r52) {
        Object[] r02 = this.f7164a;
        if (r02.length >= 32) goto L6;
        Object[] r12 = Arrays.copyOf(r02, r02.length + 1);
        l.f(r12, "copyOf(this, newSize)");
        r12[r02.length] = r52;
        return new i(r12);
    L6:
        Object[] r13 = new Object[32];
        r13[0] = r52;
        return new e(r02, r13, r02.length + 1, 0);
    }

    @Override // W.c
    public final c l(Collection r52) {
        Object[] r02 = this.f7164a;
        int r12 = r02.length;
        if ((r52.size() + r12) > 32) goto L10;
        int r13 = r02.length;
        Object[] r14 = Arrays.copyOf(r02, r52.size() + r13);
        l.f(r14, "copyOf(this, newSize)");
        int r03 = r02.length;
        Iterator r53 = r52.iterator();
    L6:
        if (r53.hasNext() == false) goto L9;
        r14[r03] = r53.next();
        r03 = r03 + 1;
        goto L6
    L9:
        return new i(r14);
    L10:
        f r04 = m();
        r04.addAll(r52);
        return r04.k();
    }

    @Override // p5.AbstractC1538d, java.util.List
    public final int lastIndexOf(Object r6) {
        Object[] r12 = this.f7164a;
        l.g(r12, "<this>");
        if (r6 != null) goto L12;
        int r62 = r12.length - 1;
        if (r62 < 0) goto L20;
    L6:
        int r22 = r62 - 1;
        if (r12[r62] == null) goto L25;
        if (r22 < 0) goto L28;
        r62 = r22;
        goto L6
    L28:
        return -1;
    L25:
        return r62;
    L20:
        return -1;
    L12:
        int r23 = r12.length - 1;
        if (r23 < 0) goto L26;
    L14:
        int r32 = r23 - 1;
        if (r6.equals(r12[r23]) == true) goto L27;
        if (r32 < 0) goto L29;
        r23 = r32;
        goto L14
    L29:
        return -1;
    L27:
        return r23;
    L26:
        return -1;
    }

    @Override // p5.AbstractC1538d, java.util.List
    public final ListIterator listIterator(int r42) {
        Object[] r02 = this.f7164a;
        AbstractC1693g.o(r42, r02.length);
        return new d(r02, r42, r02.length);
    }

    @Override // W.c
    public final f m() {
        return new f(this, null, this.f7164a, 0);
    }

    @Override // W.c
    public final c n(b r10) {
        Object[] r02 = this.f7164a;
        int r12 = r02.length;
        int r22 = r02.length;
        Object[] r6 = r02;
        int r42 = 0;
        boolean r52 = false;
    L3:
        if (r42 >= r22) goto L12;
        Object r7 = r02[r42];
        if (((Boolean) r10.invoke(r7)).booleanValue() == false) goto L8;
        if (r52 == true) goto L10;
        r6 = Arrays.copyOf(r02, r02.length);
        l.f(r6, "copyOf(this, size)");
        r52 = true;
        r12 = r42;
    L10:
        r42 = r42 + 1;
        goto L3
    L8:
        if (r52 == false) goto L10;
        r6[r12] = r7;
        r12 = r12 + 1;
        goto L10
    L12:
        if (r12 == r02.length) goto L23;
        if (r12 != 0) goto L17;
        return f7163b;
    L17:
        return new i(AbstractC1544j.b0(r6, 0, r12));
    L23:
        return this;
    }

    @Override // W.c
    public final c o(int r52) {
        Object[] r02 = this.f7164a;
        AbstractC1693g.n(r52, r02.length);
        if (r02.length == 1) goto L5;
        Object[] r12 = Arrays.copyOf(r02, r02.length - 1);
        l.f(r12, "copyOf(this, newSize)");
        AbstractC1544j.Y(r02, r52, r12, r52 + 1, r02.length);
        return new i(r12);
    L5:
        return f7163b;
    }

    @Override // W.c
    public final c p(int r32, Object r42) {
        Object[] r02 = this.f7164a;
        AbstractC1693g.n(r32, r02.length);
        Object[] r03 = Arrays.copyOf(r02, r02.length);
        l.f(r03, "copyOf(this, size)");
        r03[r32] = r42;
        return new i(r03);
    }
}
