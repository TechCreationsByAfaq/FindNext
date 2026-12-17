package e5;

import c5.C0814b;
import c5.C0835x;
import java.util.Arrays;
import s5.AbstractC1693g;

/* renamed from: e5.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1091x {

    /* renamed from: a, reason: collision with root package name */
    public String f11833a;

    /* renamed from: b, reason: collision with root package name */
    public C0814b f11834b;

    /* renamed from: c, reason: collision with root package name */
    public C0835x f11835c;

    public final boolean equals(Object r42) {
        if ((r42 instanceof C1091x) == true) goto L5;
        return false;
    L5:
        C1091x r43 = (C1091x) r42;
        if (this.f11833a.equals(r43.f11833a) == true) goto L8;
        return false;
    L8:
        if (this.f11834b.equals(r43.f11834b) == true) goto L10;
        return false;
    L10:
        if (AbstractC1693g.x(null, null) == true) goto L12;
        return false;
    L12:
        if (AbstractC1693g.x(this.f11835c, r43.f11835c) == false) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11833a, this.f11834b, null, this.f11835c});
    }
}
