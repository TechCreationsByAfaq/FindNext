package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class h0 extends j0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9249b;

    public /* synthetic */ h0(Unsafe r12, int r22) {
        this.f9249b = r22;
        super(r12);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final boolean c(long r22, Object r42) {
        switch(this.f9249b) {
            case 0: goto L10;
            default: goto L5;
        };
    L5:
        if (k0.g == false) goto L8;
        return k0.b(r22, r42);
    L8:
        return k0.c(r22, r42);
    L10:
        if (k0.g == false) goto L13;
        return k0.b(r22, r42);
    L13:
        return k0.c(r22, r42);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final double d(long r22, Object r42) {
        switch(this.f9249b) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return Double.longBitsToDouble(g(r22, r42));
    L7:
        return Double.longBitsToDouble(g(r22, r42));
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final float e(long r22, Object r42) {
        switch(this.f9249b) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return Float.intBitsToFloat(f(r22, r42));
    L7:
        return Float.intBitsToFloat(f(r22, r42));
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void j(Object r22, long r32, boolean r52) {
        switch(this.f9249b) {
            case 0: goto L10;
            default: goto L5;
        };
    L5:
        if (k0.g == false) goto L7;
        k0.k(r22, r32, r52 ? 1 : 0);
        return;
    L7:
        k0.l(r22, r32, r52 ? 1 : 0);
        return;
    L10:
        if (k0.g == false) goto L12;
        k0.k(r22, r32, r52 ? 1 : 0);
        return;
    L12:
        k0.l(r22, r32, r52 ? 1 : 0);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void k(Object r22, long r32, byte r52) {
        switch(this.f9249b) {
            case 0: goto L10;
            default: goto L5;
        };
    L5:
        if (k0.g == false) goto L7;
        k0.k(r22, r32, r52);
        return;
    L7:
        k0.l(r22, r32, r52);
        return;
    L10:
        if (k0.g == false) goto L12;
        k0.k(r22, r32, r52);
        return;
    L12:
        k0.l(r22, r32, r52);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void l(Object r7, long r8, double r10) {
        switch(this.f9249b) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        o(r7, r8, Double.doubleToLongBits(r10));
        return;
    L6:
        o(r7, r8, Double.doubleToLongBits(r10));
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void m(Object r22, long r32, float r52) {
        switch(this.f9249b) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        n(r22, Float.floatToIntBits(r52), r32);
        return;
    L6:
        n(r22, Float.floatToIntBits(r52), r32);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final boolean r() {
        switch(this.f9249b) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        return false;
    }
}
