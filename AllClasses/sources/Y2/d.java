package Y2;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class d extends e {

    /* renamed from: c, reason: collision with root package name */
    public final transient int f7454c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f7455d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f7456e;

    public d(e r12, int r22, int r32) {
        this.f7456e = r12;
        this.f7454c = r22;
        this.f7455d = r32;
    }

    @Override // Y2.a
    public final Object[] d() {
        return this.f7456e.d();
    }

    @Override // Y2.a
    public final int e() {
        return (this.f7456e.i() + this.f7454c) + this.f7455d;
    }

    @Override // java.util.List
    public final Object get(int r22) {
        v0.c.s(r22, this.f7455d);
        int r23 = r22 + this.f7454c;
        return this.f7456e.get(r23);
    }

    @Override // Y2.a
    public final int i() {
        return this.f7456e.i() + this.f7454c;
    }

    @Override // Y2.e, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return m(0);
    }

    @Override // Y2.a
    public final boolean k() {
        return true;
    }

    @Override // Y2.e, java.util.List
    public final ListIterator listIterator() {
        return m(0);
    }

    @Override // Y2.e
    public final e n(int r22, int r32) {
        v0.c.w(r22, r32, this.f7455d);
        int r02 = this.f7454c;
        int r23 = r22 + r02;
        int r33 = r32 + r02;
        return this.f7456e.n(r23, r33);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7455d;
    }

    @Override // Y2.e, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r12, int r22) {
        return n(r12, r22);
    }

    @Override // Y2.e, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int r12) {
        return m(r12);
    }
}
