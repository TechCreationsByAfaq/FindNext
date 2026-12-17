package r;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: r.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1584B implements C5.f, Set, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1585C f14994a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1585C f14995b;

    public C1584B(C1585C r12) {
        this.f14995b = r12;
        this.f14994a = r12;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object r22) {
        return this.f14995b.a(r22);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection r6) {
        kotlin.jvm.internal.l.g(r6, "elements");
        C1585C r02 = this.f14995b;
        int r12 = r02.f14999d;
        Iterator r62 = r6.iterator();
    L4:
        if (r62.hasNext() == false) goto L7;
        Object r22 = r62.next();
        int r32 = r02.d(r22);
        r02.f14997b[r32] = r22;
        goto L4
    L7:
        if (r12 == r02.f14999d) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f14995b.b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object r22) {
        return this.f14994a.c(r22);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection r32) {
        kotlin.jvm.internal.l.g(r32, "elements");
        Iterator r33 = r32.iterator();
    L4:
        if (r33.hasNext() == false) goto L9;
        Object r02 = r33.next();
        if (this.f14994a.c(r02) == true) goto L4;
        return false;
    L9:
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f14994a.g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new J5.h(this.f14995b);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object r22) {
        return this.f14995b.j(r22);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection r19) {
        kotlin.jvm.internal.l.g(r19, "elements");
        C1585C r22 = this.f14995b;
        int r32 = r22.f14999d;
        Iterator r12 = r19.iterator();
    L3:
        int r52 = 1;
        int r6 = 0;
        if (r12.hasNext() == false) goto L24;
        Object r42 = r12.next();
        if (r42 == null) goto L8;
        r22.getClass();
        int r7 = r42.hashCode();
    L9:
        int r72 = r7 * (-862048943);
        int r73 = r72 ^ (r72 << 16);
        int r8 = r73 & 127;
        int r9 = r22.f14998c;
        int r74 = (r73 >>> 7) & r9;
    L10:
        long[] r10 = r22.f14996a;
        int r11 = r74 >> 3;
        int r122 = (r74 & 7) << 3;
        int r15 = r6;
        long r53 = (((-r122) >> 63) & (r10[r11 + r52] << (64 - r122))) | (r10[r11] >>> r122);
        long r102 = (r8 * 72340172838076673L) ^ r53;
        long r103 = ((~r102) & (r102 - 72340172838076673L)) & (-9187201950435737472L);
    L12:
        if (r103 == 0) goto L18;
        int r14 = ((Long.numberOfTrailingZeros(r103) >> 3) + r74) & r9;
        if (kotlin.jvm.internal.l.c(r22.f14997b[r14], r42) == true) goto L20;
        r103 = r103 & (r103 - 1);
    L20:
        if (r14 < 0) goto L3;
        r22.k(r14);
        goto L3
    L18:
        if (((r53 & ((~r53) << 6)) & (-9187201950435737472L)) != 0) goto L19;
        r6 = r15 + 8;
        r74 = (r74 + r6) & r9;
        r52 = 1;
        goto L10
    L19:
        r14 = -1;
        goto L20
    L8:
        r7 = 0;
        goto L9
    L24:
        if (r32 == r22.f14999d) goto L27;
        return true;
    L27:
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection r18) {
        kotlin.jvm.internal.l.g(r18, "elements");
        C1585C r22 = this.f14995b;
        long[] r32 = r22.f14996a;
        int r42 = r32.length - 2;
        boolean r52 = false;
        if (r42 < 0) goto L20;
        int r6 = 0;
        boolean r7 = false;
    L5:
        long r8 = r32[r6];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r10 = 8 - ((~(r6 - r42)) >>> 31);
        int r12 = 0;
    L8:
        if (r12 >= r10) goto L15;
        if ((255 & r8) >= 128) goto L14;
        int r13 = (r6 << 3) + r12;
        if (r18.contains(r22.f14997b[r13]) == true) goto L14;
        r22.k(r13);
        r7 = true;
    L14:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L8
    L15:
        if (r10 == 8) goto L16;
        return r7;
    L16:
        if (r6 == r42) goto L18;
        r6 = r6 + 1;
        goto L5
    L18:
        r52 = r7;
    L20:
        return r52;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f14994a.f14999d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.k.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] r22) {
        kotlin.jvm.internal.l.g(r22, "array");
        return kotlin.jvm.internal.k.b(this, r22);
    }
}
