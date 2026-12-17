package Y2;

import java.util.Objects;

/* loaded from: classes.dex */
public final class i extends e {

    /* renamed from: e, reason: collision with root package name */
    public static final i f7465e = null;

    /* renamed from: c, reason: collision with root package name */
    public final transient Object[] f7466c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f7467d;

    static {
        f7465e = new i(new Object[0], 0);
    }

    public i(Object[] r12, int r22) {
        this.f7466c = r12;
        this.f7467d = r22;
    }

    @Override // Y2.e, Y2.a
    public final int c(int r42, Object[] r52) {
        Object[] r02 = this.f7466c;
        int r22 = this.f7467d;
        System.arraycopy(r02, 0, r52, r42, r22);
        return r42 + r22;
    }

    @Override // Y2.a
    public final Object[] d() {
        return this.f7466c;
    }

    @Override // Y2.a
    public final int e() {
        return this.f7467d;
    }

    @Override // java.util.List
    public final Object get(int r22) {
        v0.c.s(r22, this.f7467d);
        Object r23 = this.f7466c[r22];
        Objects.requireNonNull(r23);
        return r23;
    }

    @Override // Y2.a
    public final int i() {
        return 0;
    }

    @Override // Y2.a
    public final boolean k() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7467d;
    }
}
