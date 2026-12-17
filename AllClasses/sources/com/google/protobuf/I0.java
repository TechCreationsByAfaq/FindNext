package com.google.protobuf;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class I0 extends K0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10722b;

    public /* synthetic */ I0(Unsafe r12, int r22) {
        this.f10722b = r22;
        super(r12);
    }

    @Override // com.google.protobuf.K0
    public final void c(long r12, byte[] r32, long r42, long r6) {
        switch(this.f10722b) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        throw new UnsupportedOperationException();
    L7:
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.K0
    public final boolean d(long r42, Object r6) {
        switch(this.f10722b) {
            case 0: goto L14;
            default: goto L5;
        };
    L5:
        if (L0.f10733h == false) goto L10;
        if (L0.h(r42, r6) != 0) goto L22;
        return false;
    L22:
        return true;
    L10:
        if (L0.i(r42, r6) != 0) goto L22;
        return false;
    L14:
        if (L0.f10733h == false) goto L19;
        if (L0.h(r42, r6) != 0) goto L24;
        return false;
    L24:
        return true;
    L19:
        if (L0.i(r42, r6) != 0) goto L24;
        return false;
    }

    @Override // com.google.protobuf.K0
    public final byte e(long r12) {
        switch(this.f10722b) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        throw new UnsupportedOperationException();
    L7:
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.K0
    public final byte f(long r22, Object r42) {
        switch(this.f10722b) {
            case 0: goto L10;
            default: goto L5;
        };
    L5:
        if (L0.f10733h == false) goto L8;
        return L0.h(r22, r42);
    L8:
        return L0.i(r22, r42);
    L10:
        if (L0.f10733h == false) goto L13;
        return L0.h(r22, r42);
    L13:
        return L0.i(r22, r42);
    }

    @Override // com.google.protobuf.K0
    public final double g(long r22, Object r42) {
        switch(this.f10722b) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return Double.longBitsToDouble(j(r22, r42));
    L7:
        return Double.longBitsToDouble(j(r22, r42));
    }

    @Override // com.google.protobuf.K0
    public final float h(long r22, Object r42) {
        switch(this.f10722b) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return Float.intBitsToFloat(i(r22, r42));
    L7:
        return Float.intBitsToFloat(i(r22, r42));
    }

    @Override // com.google.protobuf.K0
    public final void m(Object r22, long r32, boolean r52) {
        switch(this.f10722b) {
            case 0: goto L10;
            default: goto L5;
        };
    L5:
        if (L0.f10733h == false) goto L7;
        L0.m(r22, r32, r52 ? 1 : 0);
        return;
    L7:
        L0.n(r22, r32, r52 ? 1 : 0);
        return;
    L10:
        if (L0.f10733h == false) goto L12;
        L0.m(r22, r32, r52 ? 1 : 0);
        return;
    L12:
        L0.n(r22, r32, r52 ? 1 : 0);
    }

    @Override // com.google.protobuf.K0
    public final void n(Object r22, long r32, byte r52) {
        switch(this.f10722b) {
            case 0: goto L10;
            default: goto L5;
        };
    L5:
        if (L0.f10733h == false) goto L7;
        L0.m(r22, r32, r52);
        return;
    L7:
        L0.n(r22, r32, r52);
        return;
    L10:
        if (L0.f10733h == false) goto L12;
        L0.m(r22, r32, r52);
        return;
    L12:
        L0.n(r22, r32, r52);
    }

    @Override // com.google.protobuf.K0
    public final void o(Object r7, long r8, double r10) {
        switch(this.f10722b) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        r(r7, r8, Double.doubleToLongBits(r10));
        return;
    L6:
        r(r7, r8, Double.doubleToLongBits(r10));
    }

    @Override // com.google.protobuf.K0
    public final void p(Object r22, long r32, float r52) {
        switch(this.f10722b) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        q(r22, Float.floatToIntBits(r52), r32);
        return;
    L6:
        q(r22, Float.floatToIntBits(r52), r32);
    }

    @Override // com.google.protobuf.K0
    public final boolean u() {
        switch(this.f10722b) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        return false;
    }
}
