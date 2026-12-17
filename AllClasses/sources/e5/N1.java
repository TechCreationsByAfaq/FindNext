package e5;

import d4.AbstractC0984a;
import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class N1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f11362a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11363b;

    /* renamed from: c, reason: collision with root package name */
    public final long f11364c;

    /* renamed from: d, reason: collision with root package name */
    public final double f11365d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f11366e;

    /* renamed from: f, reason: collision with root package name */
    public final Y2.g f11367f;

    public N1(int r12, long r22, long r42, double r6, Long r8, Set r9) {
        this.f11362a = r12;
        this.f11363b = r22;
        this.f11364c = r42;
        this.f11365d = r6;
        this.f11366e = r8;
        Set r92 = r9;
        int r13 = Y2.g.f7461c;
        if ((r92 instanceof Y2.g) == true) goto L5;
    L9:
        Object[] r14 = r92.toArray();
        Y2.g r15 = Y2.g.m(r14.length, r14);
    L10:
        this.f11367f = r15;
        return;
    L5:
        if ((r92 instanceof SortedSet) == true) goto L9;
        r15 = (Y2.g) r92;
        if (r15.k() == true) goto L9;
        goto L9
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof N1) == true) goto L5;
        return false;
    L5:
        N1 r72 = (N1) r7;
        int r02 = r72.f11362a;
        if (this.f11362a == r02) goto L8;
        return false;
    L8:
        if (this.f11363b == r72.f11363b) goto L10;
        return false;
    L10:
        if (this.f11364c == r72.f11364c) goto L12;
        return false;
    L12:
        if (Double.compare(this.f11365d, r72.f11365d) == 0) goto L14;
        return false;
    L14:
        if (AbstractC1693g.x(this.f11366e, r72.f11366e) == true) goto L16;
        return false;
    L16:
        if (AbstractC1693g.x(this.f11367f, r72.f11367f) == false) goto L24;
        return true;
    L24:
        return false;
    }

    public final int hashCode() {
        Integer r02 = Integer.valueOf(this.f11362a);
        Long r12 = Long.valueOf(this.f11363b);
        Long r22 = Long.valueOf(this.f11364c);
        Double r32 = Double.valueOf(this.f11365d);
        Y2.g r42 = this.f11367f;
        return Arrays.hashCode(new Object[]{r02, r12, r22, r32, this.f11366e, r42});
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.d("maxAttempts", String.valueOf(this.f11362a));
        r02.b("initialBackoffNanos", this.f11363b);
        r02.b("maxBackoffNanos", this.f11364c);
        r02.d("backoffMultiplier", String.valueOf(this.f11365d));
        r02.a(this.f11366e, "perAttemptRecvTimeoutNanos");
        r02.a(this.f11367f, "retryableStatusCodes");
        return r02.toString();
    }
}
