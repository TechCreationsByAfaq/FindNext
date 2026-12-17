package c5;

import d4.AbstractC0984a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final List f9893a;

    /* renamed from: b, reason: collision with root package name */
    public final C0814b f9894b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9895c;

    public J(List r32, C0814b r42, Object r52) {
        v0.c.t(r32, "addresses");
        this.f9893a = Collections.unmodifiableList(new ArrayList(r32));
        v0.c.t(r42, "attributes");
        this.f9894b = r42;
        this.f9895c = r52;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof J) == true) goto L5;
        return false;
    L5:
        J r43 = (J) r42;
        List r02 = r43.f9893a;
        if (AbstractC1693g.x(this.f9893a, r02) == true) goto L8;
        return false;
    L8:
        if (AbstractC1693g.x(this.f9894b, r43.f9894b) == true) goto L10;
        return false;
    L10:
        if (AbstractC1693g.x(this.f9895c, r43.f9895c) == false) goto L15;
        return true;
    L15:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9893a, this.f9894b, this.f9895c});
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f9893a, "addresses");
        r02.a(this.f9894b, "attributes");
        r02.a(this.f9895c, "loadBalancingPolicyConfig");
        return r02.toString();
    }
}
