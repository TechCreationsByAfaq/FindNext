package Y0;

import S0.r;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final long f7353a;

    public /* synthetic */ h(long r12) {
        this.f7353a = r12;
    }

    public static final boolean a(long r02, long r22) {
        if (r02 != r22) goto L5;
        return true;
    L5:
        return false;
    }

    public static final long b(long r42, long r6) {
        return ((((int) (r42 >> 32)) - ((int) (r6 >> 32))) << 32) | ((((int) (r42 & 4294967295L)) - ((int) (r6 & 4294967295L))) & 4294967295L);
    }

    public static final long c(long r42, long r6) {
        return ((((int) (r42 >> 32)) + ((int) (r6 >> 32))) << 32) | ((((int) (r42 & 4294967295L)) + ((int) (r6 & 4294967295L))) & 4294967295L);
    }

    public static String d(long r32) {
        StringBuilder r02 = new StringBuilder("(");
        r02.append((int) (r32 >> 32));
        r02.append(", ");
        return r.t(r02, (int) (r32 & 4294967295L), ')');
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof h) == false) goto L10;
        long r22 = ((h) r7).f7353a;
        if (this.f7353a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f7353a;
        return (int) (r12 ^ (r12 >>> 32));
    }

    public final String toString() {
        return d(this.f7353a);
    }
}
