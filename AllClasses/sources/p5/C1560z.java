package p5;

import A.AbstractC0028w;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* renamed from: p5.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1560z extends AbstractC1538d implements RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f14919a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14920b;

    /* renamed from: c, reason: collision with root package name */
    public int f14921c;

    /* renamed from: d, reason: collision with root package name */
    public int f14922d;

    public C1560z(Object[] r32, int r42) {
        this.f14919a = r32;
        if (r42 < 0) goto L11;
        if (r42 > r32.length) goto L8;
        this.f14920b = r32.length;
        this.f14922d = r42;
        return;
    L8:
        StringBuilder r43 = f5.f.u("ring buffer filled size: ", r42, " cannot be larger than the buffer size: ");
        r43.append(r32.length);
        throw new IllegalArgumentException(r43.toString().toString());
    L11:
        throw new IllegalArgumentException(f5.f.q(r42, "ring buffer filled size should not be negative but it is ").toString());
    }

    @Override // p5.AbstractC1535a
    public final int c() {
        return this.f14922d;
    }

    public final void e(int r52) {
        if (r52 < 0) goto L15;
        if (r52 > this.f14922d) goto L12;
        if (r52 <= 0) goto L16;
        int r02 = this.f14921c;
        int r22 = this.f14920b;
        int r12 = (r02 + r52) % r22;
        Object[] r32 = this.f14919a;
        if (r02 <= r12) goto L9;
        AbstractC1544j.c0(r32, r02, r22);
        AbstractC1544j.c0(r32, 0, r12);
    L10:
        this.f14921c = r12;
        this.f14922d -= r52;
        return;
    L9:
        AbstractC1544j.c0(r32, r02, r12);
        goto L10
    L16:
        return;
    L12:
        StringBuilder r53 = f5.f.u("n shouldn't be greater than the buffer size: n = ", r52, ", size = ");
        r53.append(this.f14922d);
        throw new IllegalArgumentException(r53.toString().toString());
    L15:
        throw new IllegalArgumentException(f5.f.q(r52, "n shouldn't be negative but it is ").toString());
    }

    @Override // java.util.List
    public final Object get(int r52) {
        int r02 = c();
        if (r52 < 0) goto L8;
        if (r52 >= r02) goto L8;
        int r03 = (this.f14921c + r52) % this.f14920b;
        return this.f14919a[r03];
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r52, r02, ", size: "));
    }

    @Override // p5.AbstractC1538d, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new K5.b(this);
    }

    @Override // p5.AbstractC1535a, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[c()]);
    }

    @Override // p5.AbstractC1535a, java.util.Collection
    public final Object[] toArray(Object[] r7) {
        kotlin.jvm.internal.l.g(r7, "array");
        int r02 = r7.length;
        int r12 = this.f14922d;
        if (r02 >= r12) goto L5;
        r7 = Arrays.copyOf(r7, r12);
        kotlin.jvm.internal.l.f(r7, "copyOf(...)");
    L5:
        int r03 = this.f14922d;
        int r13 = this.f14921c;
        int r22 = 0;
        int r32 = 0;
    L6:
        Object[] r42 = this.f14919a;
        if (r32 >= r03) goto L11;
        if (r13 >= this.f14920b) goto L11;
        r7[r32] = r42[r13];
        r32 = r32 + 1;
        r13 = r13 + 1;
    L11:
        if (r32 >= r03) goto L14;
        r7[r32] = r42[r22];
        r32 = r32 + 1;
        r22 = r22 + 1;
        goto L11
    L14:
        if (r03 >= r7.length) goto L16;
        r7[r03] = null;
    L16:
        return r7;
    }
}
