package Y2;

import d4.AbstractC0984a;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class o extends g {

    /* renamed from: n, reason: collision with root package name */
    public static final Object[] f7484n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final o f7485o = null;

    /* renamed from: d, reason: collision with root package name */
    public final transient Object[] f7486d;

    /* renamed from: e, reason: collision with root package name */
    public final transient int f7487e;

    /* renamed from: f, reason: collision with root package name */
    public final transient Object[] f7488f;

    /* renamed from: l, reason: collision with root package name */
    public final transient int f7489l;

    /* renamed from: m, reason: collision with root package name */
    public final transient int f7490m;

    static {
        Object[] r42 = new Object[0];
        f7484n = r42;
        f7485o = new o(r42, 0, r42, 0, 0);
    }

    public o(Object[] r12, int r22, Object[] r32, int r42, int r52) {
        this.f7486d = r12;
        this.f7487e = r22;
        this.f7488f = r32;
        this.f7489l = r42;
        this.f7490m = r52;
    }

    @Override // Y2.a
    public final int c(int r42, Object[] r52) {
        Object[] r02 = this.f7486d;
        int r22 = this.f7490m;
        System.arraycopy(r02, 0, r52, r42, r22);
        return r42 + r22;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object r52) {
        if (r52 == null) goto L16;
        Object[] r12 = this.f7488f;
        if (r12.length == 0) goto L16;
        int r22 = AbstractC0984a.U(r52.hashCode());
    L8:
        int r23 = r22 & this.f7489l;
        Object r32 = r12[r23];
        if (r32 == null) goto L10;
        if (r32.equals(r52) == true) goto L13;
        r22 = r23 + 1;
        goto L8
    L13:
        return true;
    L10:
        return false;
    L16:
        return false;
    }

    @Override // Y2.a
    public final Object[] d() {
        return this.f7486d;
    }

    @Override // Y2.a
    public final int e() {
        return this.f7490m;
    }

    @Override // Y2.g, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f7487e;
    }

    @Override // Y2.a
    public final int i() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return a().m(0);
    }

    @Override // Y2.a
    public final boolean k() {
        return false;
    }

    @Override // Y2.g
    public final e n() {
        Object[] r02 = this.f7486d;
        return e.l(this.f7490m, r02);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f7490m;
    }
}
