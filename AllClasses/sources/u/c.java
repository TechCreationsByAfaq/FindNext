package U;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class c implements ListIterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f6952a;

    /* renamed from: b, reason: collision with root package name */
    public int f6953b;

    public c(int r12, List r22) {
        this.f6952a = r22;
        this.f6953b = r12;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void add(Object r32) {
        this.f6952a.add(this.f6953b, r32);
        this.f6953b++;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        if (this.f6953b >= this.f6952a.size()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f6953b <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int r02 = this.f6953b;
        this.f6953b = r02 + 1;
        return this.f6952a.get(r02);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6953b;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final Object previous() {
        int r02 = this.f6953b - 1;
        this.f6953b = r02;
        return this.f6952a.get(r02);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6953b - 1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int r02 = this.f6953b - 1;
        this.f6953b = r02;
        this.f6952a.remove(r02);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void set(Object r32) {
        this.f6952a.set(this.f6953b, r32);
    }
}
