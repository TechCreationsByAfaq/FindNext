package e5;

import java.util.Random;

/* loaded from: classes.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public Random f11525a;

    /* renamed from: b, reason: collision with root package name */
    public long f11526b;

    /* renamed from: c, reason: collision with root package name */
    public double f11527c;

    /* renamed from: d, reason: collision with root package name */
    public double f11528d;

    /* renamed from: e, reason: collision with root package name */
    public long f11529e;

    public final long a() {
        long r02 = this.f11529e;
        double r22 = r02;
        this.f11529e = Math.min((long) (this.f11527c * r22), this.f11526b);
        double r42 = this.f11528d;
        double r6 = (-r42) * r22;
        double r43 = r42 * r22;
        if (r43 < r6) goto L5;
        boolean r23 = true;
    L6:
        v0.c.q(r23);
        return r02 + ((long) ((this.f11525a.nextDouble() * (r43 - r6)) + r6));
    L5:
        r23 = false;
        goto L6
    }
}
