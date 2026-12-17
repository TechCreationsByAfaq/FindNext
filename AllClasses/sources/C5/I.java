package c5;

import d4.AbstractC0984a;
import java.util.Arrays;
import l5.C1326r;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class I {

    /* renamed from: e, reason: collision with root package name */
    public static final I f9888e = null;

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0834w f9889a;

    /* renamed from: b, reason: collision with root package name */
    public final C1326r f9890b;

    /* renamed from: c, reason: collision with root package name */
    public final j0 f9891c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9892d;

    static {
        f9888e = new I(null, null, j0.f9985e, false);
    }

    public I(AbstractC0834w r12, C1326r r22, j0 r32, boolean r42) {
        this.f9889a = r12;
        this.f9890b = r22;
        v0.c.t(r32, "status");
        this.f9891c = r32;
        this.f9892d = r42;
    }

    public static I a(j0 r32) {
        v0.c.p("error status shouldn't be OK", !r32.e());
        return new I(null, null, r32, false);
    }

    public static I b(AbstractC0834w r32, C1326r r42) {
        v0.c.t(r32, "subchannel");
        return new I(r32, r42, j0.f9985e, false);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof I) == true) goto L5;
        return false;
    L5:
        I r43 = (I) r42;
        AbstractC0834w r02 = r43.f9889a;
        if (AbstractC1693g.x(this.f9889a, r02) == true) goto L8;
        return false;
    L8:
        if (AbstractC1693g.x(this.f9891c, r43.f9891c) == true) goto L10;
        return false;
    L10:
        if (AbstractC1693g.x(this.f9890b, r43.f9890b) == true) goto L12;
        return false;
    L12:
        if (this.f9892d != r43.f9892d) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        Boolean r02 = Boolean.valueOf(this.f9892d);
        return Arrays.hashCode(new Object[]{this.f9889a, this.f9891c, this.f9890b, r02});
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f9889a, "subchannel");
        r02.a(this.f9890b, "streamTracerFactory");
        r02.a(this.f9891c, "status");
        r02.c("drop", this.f9892d);
        return r02.toString();
    }
}
