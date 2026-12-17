package Y0;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final long f7359a;

    public /* synthetic */ j(long r12) {
        this.f7359a = r12;
    }

    public static final boolean a(long r02, long r22) {
        if (r02 != r22) goto L5;
        return true;
    L5:
        return false;
    }

    public static final int b(long r22) {
        return (int) (r22 & 4294967295L);
    }

    public static final int c(long r12) {
        return (int) (r12 >> 32);
    }

    public static String d(long r32) {
        return ((int) (r32 >> 32)) + " x " + ((int) (r32 & 4294967295L));
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof j) == false) goto L10;
        long r22 = ((j) r7).f7359a;
        if (this.f7359a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f7359a;
        return (int) (r12 ^ (r12 >>> 32));
    }

    public final String toString() {
        return d(this.f7359a);
    }
}
