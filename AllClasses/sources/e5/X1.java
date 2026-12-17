package e5;

import d4.AbstractC0984a;
import java.util.Arrays;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class X1 {

    /* renamed from: a, reason: collision with root package name */
    public final c5.N f11557a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11558b;

    public X1(c5.N r12, Object r22) {
        this.f11557a = r12;
        this.f11558b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (X1.class != r52.getClass()) goto L17;
        X1 r53 = (X1) r52;
        if (AbstractC1693g.x(this.f11557a, r53.f11557a) == false) goto L16;
        if (AbstractC1693g.x(this.f11558b, r53.f11558b) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11557a, this.f11558b});
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f11557a, "provider");
        r02.a(this.f11558b, "config");
        return r02.toString();
    }
}
