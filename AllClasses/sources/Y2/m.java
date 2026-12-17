package Y2;

import java.util.Objects;

/* loaded from: classes.dex */
public final class m extends e {

    /* renamed from: c, reason: collision with root package name */
    public final transient Object[] f7474c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f7475d;

    /* renamed from: e, reason: collision with root package name */
    public final transient int f7476e;

    public m(Object[] r12, int r22, int r32) {
        this.f7474c = r12;
        this.f7475d = r22;
        this.f7476e = r32;
    }

    @Override // java.util.List
    public final Object get(int r22) {
        v0.c.s(r22, this.f7476e);
        int r23 = (r22 * 2) + this.f7475d;
        Object r24 = this.f7474c[r23];
        Objects.requireNonNull(r24);
        return r24;
    }

    @Override // Y2.a
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7476e;
    }
}
