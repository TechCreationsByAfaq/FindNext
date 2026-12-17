package r1;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* loaded from: classes.dex */
public class o0 extends n0 {
    public o0(u0 r12, WindowInsets r22) {
        super(r12, r22);
    }

    @Override // r1.r0
    public u0 a() {
        return u0.c(null, G2.d.m(this.f15338c));
    }

    @Override // r1.r0
    public C1653k e() {
        DisplayCutout r02 = G2.d.l(this.f15338c);
        if (r02 != null) goto L6;
        return null;
    L6:
        return new C1653k(r02);
    }

    @Override // r1.m0, r1.r0
    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof o0) == true) goto L8;
        return false;
    L8:
        o0 r53 = (o0) r52;
        WindowInsets r12 = r53.f15338c;
        if (Objects.equals(this.f15338c, r12) == false) goto L14;
        if (Objects.equals(this.g, r53.g) == false) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // r1.r0
    public int hashCode() {
        return this.f15338c.hashCode();
    }
}
