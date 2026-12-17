package x0;

/* renamed from: x0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1926o {

    /* renamed from: a, reason: collision with root package name */
    public final long f16747a;

    public /* synthetic */ C1926o(long r12) {
        this.f16747a = r12;
    }

    public static final boolean a(long r02, long r22) {
        if (r02 != r22) goto L5;
        return true;
    L5:
        return false;
    }

    public static String b(long r22) {
        return "PointerId(value=" + r22 + ')';
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof C1926o) == false) goto L10;
        long r22 = ((C1926o) r7).f16747a;
        if (this.f16747a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f16747a;
        return (int) (r12 ^ (r12 >>> 32));
    }

    public final String toString() {
        return b(this.f16747a);
    }
}
