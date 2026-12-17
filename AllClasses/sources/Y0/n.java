package Y0;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final long f7367a;

    public /* synthetic */ n(long r12) {
        this.f7367a = r12;
    }

    public static final boolean a(long r02, long r22) {
        if (r02 != r22) goto L5;
        return true;
    L5:
        return false;
    }

    public static String b(long r22) {
        if (a(r22, 0) == false) goto L6;
        return "Unspecified";
    L6:
        if (a(r22, 4294967296L) == false) goto L9;
        return "Sp";
    L9:
        if (a(r22, 8589934592L) == false) goto L11;
        return "Em";
    L11:
        return "Invalid";
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof n) == false) goto L10;
        long r22 = ((n) r7).f7367a;
        if (this.f7367a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f7367a;
        return (int) (r12 ^ (r12 >>> 32));
    }

    public final String toString() {
        return b(this.f7367a);
    }
}
