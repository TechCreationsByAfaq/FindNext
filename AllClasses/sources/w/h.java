package W;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class h extends a {

    /* renamed from: c, reason: collision with root package name */
    public final f f7159c;

    /* renamed from: d, reason: collision with root package name */
    public int f7160d;

    /* renamed from: e, reason: collision with root package name */
    public j f7161e;

    /* renamed from: f, reason: collision with root package name */
    public int f7162f;

    public h(f r22, int r32) {
        super(r32, r22.f7156m);
        this.f7159c = r22;
        this.f7160d = r22.m();
        this.f7162f = -1;
        c();
    }

    @Override // W.a, java.util.ListIterator
    public final void add(Object r32) {
        b();
        int r02 = this.f7139a;
        f r12 = this.f7159c;
        r12.add(r02, r32);
        this.f7139a++;
        this.f7140b = r12.c();
        this.f7160d = r12.m();
        this.f7162f = -1;
        c();
    }

    public final void b() {
        if (this.f7160d != this.f7159c.m()) goto L6;
        return;
    L6:
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void c() {
        f r02 = this.f7159c;
        Object[] r12 = r02.f7154f;
        if (r12 != null) goto L6;
        this.f7161e = null;
        return;
    L6:
        int r22 = (r02.f7156m - 1) & (-32);
        int r42 = this.f7139a;
        if (r42 <= r22) goto L9;
        r42 = r22;
    L9:
        int r03 = (r02.f7152d / 5) + 1;
        j r52 = this.f7161e;
        if (r52 != null) goto L12;
        this.f7161e = new j(r12, r42, r22, r03);
        return;
    L12:
        r52.f7139a = r42;
        r52.f7140b = r22;
        r52.f7165c = r03;
        if (r52.f7166d.length >= r03) goto L15;
        r52.f7166d = new Object[r03];
    L15:
        ?? r6 = 0;
        r52.f7166d[0] = r12;
        if (r42 != r22) goto L18;
        r6 = 1;
    L18:
        r52.f7167e = r6;
        r52.c(r42 - r6, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        b();
        if (hasNext() == false) goto L15;
        int r02 = this.f7139a;
        this.f7162f = r02;
        j r12 = this.f7161e;
        f r22 = this.f7159c;
        if (r12 != null) goto L9;
        Object[] r13 = r22.f7155l;
        this.f7139a = r02 + 1;
        return r13[r02];
    L9:
        if (r12.hasNext() == false) goto L12;
        this.f7139a++;
        return r12.next();
    L12:
        Object[] r03 = r22.f7155l;
        int r23 = this.f7139a;
        this.f7139a = r23 + 1;
        return r03[r23 - r12.f7140b];
    L15:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        b();
        if (hasPrevious() == false) goto L15;
        int r02 = this.f7139a;
        this.f7162f = r02 - 1;
        j r12 = this.f7161e;
        f r22 = this.f7159c;
        if (r12 != null) goto L8;
        Object[] r13 = r22.f7155l;
        int r03 = r02 - 1;
        this.f7139a = r03;
        return r13[r03];
    L8:
        int r32 = r12.f7140b;
        if (r02 <= r32) goto L12;
        Object[] r14 = r22.f7155l;
        int r04 = r02 - 1;
        this.f7139a = r04;
        return r14[r04 - r32];
    L12:
        this.f7139a = r02 - 1;
        return r12.previous();
    L15:
        throw new NoSuchElementException();
    }

    @Override // W.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        b();
        int r02 = this.f7162f;
        if (r02 == (-1)) goto L10;
        f r22 = this.f7159c;
        r22.e(r02);
        int r03 = this.f7162f;
        if (r03 >= this.f7139a) goto L7;
        this.f7139a = r03;
    L7:
        this.f7140b = r22.c();
        this.f7160d = r22.m();
        this.f7162f = -1;
        c();
        return;
    L10:
        throw new IllegalStateException();
    }

    @Override // W.a, java.util.ListIterator
    public final void set(Object r32) {
        b();
        int r02 = this.f7162f;
        if (r02 == (-1)) goto L7;
        f r12 = this.f7159c;
        r12.set(r02, r32);
        this.f7160d = r12.m();
        c();
        return;
    L7:
        throw new IllegalStateException();
    }
}
