package O;

import k0.C1243c;
import k0.C1246f;

/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4425a = 0.0f;

    static {
        f4425a = 10;
    }

    public static final float a(Y0.b r12, boolean r22, long r32) {
        float r33 = C1243c.c(I2.b.j(C1246f.d(r32), C1246f.b(r32))) / 2.0f;
        if (r22 == true) goto L5;
        return r33;
    L5:
        return r33 + r12.t(f4425a);
    }
}
