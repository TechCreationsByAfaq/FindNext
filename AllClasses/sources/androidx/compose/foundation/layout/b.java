package androidx.compose.foundation.layout;

import A.h0;
import Y0.k;
import e0.InterfaceC1006q;

/* loaded from: classes.dex */
public abstract class b {
    public static h0 a(int r12, float r22) {
        if ((r12 & 1) == 0) goto L5;
        r22 = 0;
    L5:
        float r13 = 0;
        return new h0(r22, r13, r22, r13);
    }

    public static final h0 b(float r12, float r22, float r32, float r42) {
        return new h0(r12, r22, r32, r42);
    }

    public static h0 c(float r42) {
        return new h0(0, 0, 0, r42);
    }

    public static final InterfaceC1006q d(float r22, float r32) {
        return new OffsetElement(r22, r32, false);
    }

    public static final float e(h0 r12, k r22) {
        if (r22 != k.f7360a) goto L6;
        return r12.a(r22);
    L6:
        return r12.b(r22);
    }

    public static InterfaceC1006q f(float r32) {
        return new OffsetElement(0, r32, true);
    }

    public static final InterfaceC1006q g(InterfaceC1006q r12, h0 r22) {
        return r12.e(new PaddingValuesElement(r22));
    }

    public static final InterfaceC1006q h(InterfaceC1006q r12, float r22) {
        return r12.e(new PaddingElement(r22, r22, r22, r22));
    }

    public static final InterfaceC1006q i(InterfaceC1006q r12, float r22, float r32) {
        return r12.e(new PaddingElement(r22, r32, r22, r32));
    }

    public static InterfaceC1006q j(InterfaceC1006q r22, float r32, float r42, int r52) {
        if ((r52 & 1) == 0) goto L6;
        r32 = 0;
    L6:
        if ((r52 & 2) == 0) goto L9;
        r42 = 0;
    L9:
        return i(r22, r32, r42);
    }

    public static InterfaceC1006q k(InterfaceC1006q r22, float r32, float r42, float r52, float r6, int r7) {
        if ((r7 & 1) == 0) goto L6;
        r32 = 0;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r42 = 0;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r52 = 0;
    L12:
        if ((r7 & 8) == 0) goto L15;
        r6 = 0;
    L15:
        return r22.e(new PaddingElement(r32, r42, r52, r6));
    }

    public static final InterfaceC1006q l(InterfaceC1006q r12) {
        return r12.e(new IntrinsicWidthElement());
    }
}
