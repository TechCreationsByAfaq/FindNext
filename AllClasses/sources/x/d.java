package X;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class d implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final o[] f7225a;

    /* renamed from: b, reason: collision with root package name */
    public int f7226b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7227c;

    public d(n r32, o[] r42) {
        this.f7225a = r42;
        this.f7227c = true;
        r42[0].b(r32.f7250d, Integer.bitCount(r32.f7247a) * 2, 0);
        this.f7226b = 0;
        b();
    }

    public final void b() {
        int r02 = this.f7226b;
        o[] r12 = this.f7225a;
        o r22 = r12[r02];
        if (r22.f7253c >= r22.f7252b) goto L6;
        return;
    L6:
        if ((-1) >= r02) goto L18;
        int r42 = c(r02);
        if (r42 != (-1)) goto L12;
        o r52 = r12[r02];
        int r6 = r52.f7253c;
        Object[] r7 = r52.f7251a;
        if (r6 >= r7.length) goto L12;
        int r43 = r7.length;
        r52.f7253c = r6 + 1;
        r42 = c(r02);
    L12:
        if (r42 != (-1)) goto L13;
        if (r02 <= 0) goto L17;
        o r23 = r12[r02 - 1];
        int r44 = r23.f7253c;
        int r53 = r23.f7251a.length;
        r23.f7253c = r44 + 1;
    L17:
        r12[r02].b(n.f7246e.f7250d, 0, 0);
        r02 = r02 - 1;
        goto L6
    L13:
        this.f7226b = r42;
        return;
    L18:
        this.f7227c = false;
    }

    public final int c(int r52) {
        o[] r02 = this.f7225a;
        o r12 = r02[r52];
        int r22 = r12.f7253c;
        if (r22 >= r12.f7252b) goto L5;
        return r52;
    L5:
        Object[] r13 = r12.f7251a;
        if (r22 >= r13.length) goto L13;
        int r32 = r13.length;
        Object r14 = r13[r22];
        kotlin.jvm.internal.l.e(r14, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        n r15 = (n) r14;
        if (r52 != 6) goto L10;
        o r03 = r02[r52 + 1];
        Object[] r16 = r15.f7250d;
        r03.b(r16, r16.length, 0);
    L12:
        return c(r52 + 1);
    L10:
        r02[r52 + 1].b(r15.f7250d, Integer.bitCount(r15.f7247a) * 2, 0);
        goto L12
    L13:
        return -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7227c;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.f7227c == false) goto L7;
        Object r02 = this.f7225a[this.f7226b].next();
        b();
        return r02;
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
