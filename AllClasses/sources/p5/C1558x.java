package p5;

import c0.C0772B;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: p5.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1558x extends AbstractC1540f {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f14917a;

    public C1558x(ArrayList r12) {
        this.f14917a = r12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r22, Object r32) {
        this.f14917a.add(AbstractC1545k.p0(r22, this), r32);
    }

    @Override // p5.AbstractC1540f
    public final int c() {
        return this.f14917a.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f14917a.clear();
    }

    @Override // p5.AbstractC1540f
    public final Object e(int r22) {
        return this.f14917a.remove(AbstractC1545k.o0(r22, this));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r22) {
        return this.f14917a.get(AbstractC1545k.o0(r22, this));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new C0772B(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new C0772B(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int r22, Object r32) {
        return this.f14917a.set(AbstractC1545k.o0(r22, this), r32);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int r22) {
        return new C0772B(this, r22);
    }
}
