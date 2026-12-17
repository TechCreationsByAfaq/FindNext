package a2;

import A.AbstractC0028w;
import java.util.List;
import java.util.Locale;
import l0.C1292u;

/* loaded from: classes.dex */
public final class N1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f7916a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7917b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7918c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7919d;

    public N1(int r22, String r32, String r42, String r52) {
        kotlin.jvm.internal.l.g(r32, "name");
        kotlin.jvm.internal.l.g(r42, "role");
        this.f7916a = r32;
        this.f7917b = r42;
        this.f7918c = r22;
        this.f7919d = r52;
    }

    public final long a() {
        List r02 = X0.f8104f;
        int r12 = this.f7918c;
        if (r12 >= 0) goto L5;
    L7:
        Object r03 = new C1292u(X0.f8099a);
    L9:
        return ((C1292u) r03).f13072a;
    L5:
        if (r12 >= r02.size()) goto L7;
        r03 = r02.get(r12);
        goto L9
    }

    public final String b() {
        String r12 = this.f7916a;
        kotlin.jvm.internal.l.g(r12, "<this>");
        if (r12.length() != 0) goto L5;
        Character r02 = null;
    L6:
        if (r02 == null) goto L8;
        String r03 = String.valueOf(r02.charValue());
        kotlin.jvm.internal.l.e(r03, "null cannot be cast to non-null type java.lang.String");
        String r04 = r03.toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(r04, "toUpperCase(...)");
        return r04;
    L8:
        return "?";
    L5:
        r02 = Character.valueOf(r12.charAt(0));
        goto L6
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof N1) == true) goto L8;
        return false;
    L8:
        N1 r53 = (N1) r52;
        String r12 = r53.f7916a;
        if (kotlin.jvm.internal.l.c(this.f7916a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f7917b, r53.f7917b) == true) goto L15;
        return false;
    L15:
        if (this.f7918c == r53.f7918c) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f7919d, r53.f7919d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r02 = (AbstractC0028w.m(this.f7916a.hashCode() * 31, 31, this.f7917b) + this.f7918c) * 31;
        String r12 = this.f7919d;
        if (r12 != null) goto L5;
        int r13 = 0;
    L7:
        return r02 + r13;
    L5:
        r13 = r12.hashCode();
        goto L7
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Profile(name=");
        r02.append(this.f7916a);
        r02.append(", role=");
        r02.append(this.f7917b);
        r02.append(", colorIndex=");
        r02.append(this.f7918c);
        r02.append(", photo=");
        return S0.r.u(r02, this.f7919d, ")");
    }
}
