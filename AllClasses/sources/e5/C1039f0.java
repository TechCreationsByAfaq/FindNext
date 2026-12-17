package e5;

import d4.AbstractC0984a;
import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
import s5.AbstractC1693g;

/* renamed from: e5.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1039f0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f11663a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11664b;

    /* renamed from: c, reason: collision with root package name */
    public final Y2.g f11665c;

    public C1039f0(int r12, long r22, Set r42) {
        this.f11663a = r12;
        this.f11664b = r22;
        Set r43 = r42;
        int r13 = Y2.g.f7461c;
        if ((r43 instanceof Y2.g) == true) goto L5;
    L9:
        Object[] r14 = r43.toArray();
        Y2.g r15 = Y2.g.m(r14.length, r14);
    L10:
        this.f11665c = r15;
        return;
    L5:
        if ((r43 instanceof SortedSet) == true) goto L9;
        r15 = (Y2.g) r43;
        if (r15.k() == true) goto L9;
        goto L9
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L19:
        return false;
    L8:
        if (C1039f0.class != r7.getClass()) goto L19;
        C1039f0 r72 = (C1039f0) r7;
        if (this.f11663a != r72.f11663a) goto L18;
        if (this.f11664b != r72.f11664b) goto L18;
        if (AbstractC1693g.x(this.f11665c, r72.f11665c) == false) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f11663a), Long.valueOf(this.f11664b), this.f11665c});
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.d("maxAttempts", String.valueOf(this.f11663a));
        r02.b("hedgingDelayNanos", this.f11664b);
        r02.a(this.f11665c, "nonFatalStatusCodes");
        return r02.toString();
    }
}
