package e5;

import c5.C0815c;
import java.util.Arrays;
import s5.AbstractC1693g;

/* renamed from: e5.q1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1073q1 {

    /* renamed from: a, reason: collision with root package name */
    public final C0815c f11761a;

    /* renamed from: b, reason: collision with root package name */
    public final c5.Z f11762b;

    /* renamed from: c, reason: collision with root package name */
    public final C.G f11763c;

    public C1073q1(C.G r22, c5.Z r32, C0815c r42) {
        v0.c.t(r22, "method");
        this.f11763c = r22;
        v0.c.t(r32, "headers");
        this.f11762b = r32;
        v0.c.t(r42, "callOptions");
        this.f11761a = r42;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L19:
        return false;
    L8:
        if (C1073q1.class != r52.getClass()) goto L19;
        C1073q1 r53 = (C1073q1) r52;
        if (AbstractC1693g.x(this.f11761a, r53.f11761a) == false) goto L18;
        if (AbstractC1693g.x(this.f11762b, r53.f11762b) == false) goto L18;
        if (AbstractC1693g.x(this.f11763c, r53.f11763c) == false) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11761a, this.f11762b, this.f11763c});
    }

    public final String toString() {
        return "[method=" + this.f11763c + " headers=" + this.f11762b + " callOptions=" + this.f11761a + "]";
    }
}
