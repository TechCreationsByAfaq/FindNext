package c5;

import d4.AbstractC0984a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f9947a;

    /* renamed from: b, reason: collision with root package name */
    public final C0814b f9948b;

    /* renamed from: c, reason: collision with root package name */
    public final c0 f9949c;

    public d0(List r22, C0814b r32, c0 r42) {
        this.f9947a = Collections.unmodifiableList(new ArrayList(r22));
        v0.c.t(r32, "attributes");
        this.f9948b = r32;
        this.f9949c = r42;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof d0) == true) goto L5;
        return false;
    L5:
        d0 r43 = (d0) r42;
        List r02 = r43.f9947a;
        if (AbstractC1693g.x(this.f9947a, r02) == true) goto L8;
        return false;
    L8:
        if (AbstractC1693g.x(this.f9948b, r43.f9948b) == true) goto L10;
        return false;
    L10:
        if (AbstractC1693g.x(this.f9949c, r43.f9949c) == false) goto L15;
        return true;
    L15:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9947a, this.f9948b, this.f9949c});
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f9947a, "addresses");
        r02.a(this.f9948b, "attributes");
        r02.a(this.f9949c, "serviceConfig");
        return r02.toString();
    }
}
