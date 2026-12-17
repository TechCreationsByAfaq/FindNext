package W;

import d4.AbstractC0984a;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class j extends a {

    /* renamed from: c, reason: collision with root package name */
    public int f7165c;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f7166d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7167e;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public j(Object[] r32, int r42, int r52, int r6) {
        super(r42, r52);
        this.f7165c = r6;
        Object[] r62 = new Object[r6];
        this.f7166d = r62;
        if (r42 != r52) goto L5;
        ?? r53 = 1;
    L6:
        this.f7167e = r53;
        r62[0] = r32;
        c(r42 - r53, 1);
        return;
    L5:
        r53 = 0;
        goto L6
    }

    public final Object b() {
        int r02 = this.f7139a & 31;
        Object r12 = this.f7166d[this.f7165c - 1];
        l.e(r12, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) r12)[r02];
    }

    public final void c(int r52, int r6) {
        int r02 = (this.f7165c - r6) * 5;
    L4:
        if (r6 >= this.f7165c) goto L6;
        Object[] r12 = this.f7166d;
        Object r22 = r12[r6 - 1];
        l.e(r22, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r12[r6] = ((Object[]) r22)[AbstractC0984a.G(r52, r02)];
        r02 = r02 - 5;
        r6 = r6 + 1;
        goto L4
    }

    public final void e(int r32) {
        int r02 = 0;
    L4:
        if (AbstractC0984a.G(this.f7139a, r02) != r32) goto L6;
        r02 = r02 + 5;
        goto L4
    L6:
        if (r02 <= 0) goto L10;
        c(this.f7139a, ((this.f7165c - 1) - (r02 / 5)) + 1);
        return;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (hasNext() == false) goto L11;
        Object r02 = b();
        int r12 = this.f7139a + 1;
        this.f7139a = r12;
        if (r12 != this.f7140b) goto L8;
        this.f7167e = true;
        return r02;
    L8:
        e(0);
        return r02;
    L11:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious() == false) goto L11;
        this.f7139a--;
        if (this.f7167e == false) goto L8;
        this.f7167e = false;
        return b();
    L8:
        e(31);
        return b();
    L11:
        throw new NoSuchElementException();
    }
}
