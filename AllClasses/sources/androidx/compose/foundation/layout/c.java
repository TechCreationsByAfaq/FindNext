package androidx.compose.foundation.layout;

import A.C0016j;
import R.n;
import e0.C0991b;
import e0.C0997h;
import e0.C0998i;
import e0.C1003n;
import e0.InterfaceC1006q;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final FillElement f8990a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final FillElement f8991b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final FillElement f8992c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final WrapContentElement f8993d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final WrapContentElement f8994e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final WrapContentElement f8995f = null;
    public static final WrapContentElement g = null;

    static {
        f8990a = new FillElement(2);
        f8991b = new FillElement(1);
        f8992c = new FillElement(3);
        C0997h r02 = C0991b.f11150p;
        f8993d = new WrapContentElement(1, new C0016j(r02, 1), r02);
        C0997h r03 = C0991b.f11149o;
        f8994e = new WrapContentElement(1, new C0016j(r03, 1), r03);
        C0998i r04 = C0991b.f11144e;
        f8995f = new WrapContentElement(3, new C0016j(r04, 2), r04);
        C0998i r05 = C0991b.f11140a;
        g = new WrapContentElement(3, new C0016j(r05, 2), r05);
    }

    public static final InterfaceC1006q a(InterfaceC1006q r12, float r22, float r32) {
        return r12.e(new UnspecifiedConstraintsElement(r22, r32));
    }

    public static /* synthetic */ InterfaceC1006q b(float r32, float r42, int r52) {
        C1003n r02 = C1003n.f11167a;
        if ((r52 & 1) == 0) goto L6;
        r32 = Float.NaN;
    L6:
        if ((r52 & 2) == 0) goto L9;
        r42 = Float.NaN;
    L9:
        return a(r02, r32, r42);
    }

    public static InterfaceC1006q c(InterfaceC1006q r12) {
        return r12.e(f8992c);
    }

    public static final InterfaceC1006q d(InterfaceC1006q r7, float r8) {
        return r7.e(new SizeElement(0.0f, r8, 0.0f, r8, 5));
    }

    public static final InterfaceC1006q e(InterfaceC1006q r7, float r8, float r9) {
        return r7.e(new SizeElement(0.0f, r8, 0.0f, r9, 5));
    }

    public static final InterfaceC1006q f(InterfaceC1006q r7) {
        float r42 = n.f6130a;
        return r7.e(new SizeElement(r42, r42, r42, r42, false));
    }

    public static final InterfaceC1006q g(InterfaceC1006q r7, float r8, float r9) {
        return r7.e(new SizeElement(r8, r9, r8, r9, false));
    }

    public static InterfaceC1006q h(InterfaceC1006q r8, float r9, float r10, float r11, float r12, int r13) {
        if ((r13 & 2) == 0) goto L5;
        float r42 = Float.NaN;
    L7:
        if ((r13 & 4) == 0) goto L9;
        float r52 = Float.NaN;
    L11:
        if ((r13 & 8) == 0) goto L13;
        float r6 = Float.NaN;
    L15:
        return r8.e(new SizeElement(r9, r42, r52, r6, false));
    L13:
        r6 = r12;
        goto L15
    L9:
        r52 = r11;
        goto L11
    L5:
        r42 = r10;
        goto L7
    }

    public static final InterfaceC1006q i(InterfaceC1006q r7, float r8) {
        return r7.e(new SizeElement(r8, r8, r8, r8, true));
    }

    public static final InterfaceC1006q j(InterfaceC1006q r7, float r8, float r9) {
        return r7.e(new SizeElement(r8, r9, r8, r9, true));
    }

    public static final InterfaceC1006q k(InterfaceC1006q r7, float r8, float r9, float r10, float r11) {
        return r7.e(new SizeElement(r8, r9, r10, r11, true));
    }

    public static /* synthetic */ InterfaceC1006q l(InterfaceC1006q r22, float r32, float r42, float r52, int r6) {
        if ((r6 & 2) == 0) goto L6;
        r42 = Float.NaN;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r52 = Float.NaN;
    L9:
        return k(r22, r32, r42, r52, Float.NaN);
    }

    public static final InterfaceC1006q m(InterfaceC1006q r7, float r8) {
        return r7.e(new SizeElement(r8, 0.0f, r8, 0.0f, 10));
    }

    public static final InterfaceC1006q n(InterfaceC1006q r7, float r8, float r9) {
        return r7.e(new SizeElement(r8, 0.0f, r9, 0.0f, 10));
    }

    public static /* synthetic */ InterfaceC1006q o(InterfaceC1006q r22, float r32, float r42, int r52) {
        if ((r52 & 1) == 0) goto L6;
        r32 = Float.NaN;
    L6:
        if ((r52 & 2) == 0) goto L9;
        r42 = Float.NaN;
    L9:
        return n(r22, r32, r42);
    }

    public static InterfaceC1006q p(InterfaceC1006q r42) {
        C0997h r02 = C0991b.f11150p;
        if (l.c(r02, r02) == false) goto L6;
        WrapContentElement r03 = f8993d;
    L10:
        return r42.e(r03);
    L6:
        if (l.c(r02, C0991b.f11149o) == false) goto L8;
        r03 = f8994e;
        goto L10
    L8:
        r03 = new WrapContentElement(1, new C0016j(r02, 1), r02);
        goto L10
    }

    public static InterfaceC1006q q(InterfaceC1006q r42) {
        C0998i r02 = C0991b.f11144e;
        if (r02.equals(r02) == false) goto L6;
        WrapContentElement r03 = f8995f;
    L10:
        return r42.e(r03);
    L6:
        if (r02.equals(C0991b.f11140a) == false) goto L8;
        r03 = g;
        goto L10
    L8:
        r03 = new WrapContentElement(3, new C0016j(r02, 2), r02);
        goto L10
    }
}
