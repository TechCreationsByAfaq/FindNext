package c5;

import d4.AbstractC0984a;
import java.util.Arrays;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final j0 f9942a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9943b;

    public c0(Object r12) {
        this.f9943b = r12;
        this.f9942a = null;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (c0.class != r52.getClass()) goto L17;
        c0 r53 = (c0) r52;
        if (AbstractC1693g.x(this.f9942a, r53.f9942a) == false) goto L16;
        if (AbstractC1693g.x(this.f9943b, r53.f9943b) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9942a, this.f9943b});
    }

    public final String toString() {
        Object r02 = this.f9943b;
        if (r02 == null) goto L6;
        S.N r12 = AbstractC0984a.W(this);
        r12.a(r02, "config");
        return r12.toString();
    L6:
        S.N r03 = AbstractC0984a.W(this);
        r03.a(this.f9942a, "error");
        return r03.toString();
    }

    public c0(j0 r32) {
        this.f9943b = null;
        v0.c.t(r32, "status");
        this.f9942a = r32;
        v0.c.n(r32, "cannot use OK status: %s", !r32.e());
    }
}
