package E0;

import S.C0488p;
import android.graphics.Matrix;
import android.view.View;
import o5.C1514n;

/* loaded from: classes.dex */
public final class N extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public static final N f1873b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final N f1874c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final N f1875d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final N f1876e = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1877a;

    static {
        f1873b = new N(2, 0);
        f1874c = new N(2, 1);
        f1875d = new N(2, 2);
        f1876e = new N(2, 3);
    }

    public /* synthetic */ N(int r12, int r22) {
        this.f1877a = r22;
        super(r12);
    }

    @Override // B5.e
    public final Object invoke(Object r32, Object r42) {
        switch(this.f1877a) {
            case 0: goto L16;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        ((Matrix) r42).set(((View) r32).getMatrix());
        return C1514n.f14137a;
    L6:
        ((C0) r32).K((Matrix) r42);
        return C1514n.f14137a;
    L8:
        C0488p r33 = (C0488p) r32;
        if ((((Number) r42).intValue() & 3) != 2) goto L15;
        if (r33.z() == false) goto L15;
        r33.N();
    L15:
        return C1514n.f14137a;
    L16:
        K0.o r43 = (K0.o) r42;
        K0.j r34 = ((K0.o) r32).f3377d;
        K0.u r02 = K0.r.f3413n;
        Object r35 = r34.f3366a.get(r02);
        if (r35 != null) goto L19;
        r35 = Float.valueOf(0.0f);
    L19:
        float r36 = ((Number) r35).floatValue();
        Object r44 = r43.f3377d.f3366a.get(r02);
        if (r44 != null) goto L23;
        r44 = Float.valueOf(0.0f);
    L23:
        return Integer.valueOf(Float.compare(r36, ((Number) r44).floatValue()));
    }
}
