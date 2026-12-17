package u3;

import S0.r;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public static final e f15873b = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f15874a;

    static {
        f15873b = new e(null);
    }

    public e(String r12) {
        this.f15874a = r12;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (e.class != r52.getClass()) goto L17;
        String r53 = ((e) r52).f15874a;
        String r22 = this.f15874a;
        if (r22 != null) goto L18;
        if (r53 != null) goto L16;
        return true;
    L16:
        return false;
    L18:
        return r22.equals(r53);
    }

    public final int hashCode() {
        String r02 = this.f15874a;
        if (r02 != null) goto L7;
        return 0;
    L7:
        return r02.hashCode();
    }

    public final String toString() {
        return r.u(new StringBuilder("User(uid:"), this.f15874a, ")");
    }
}
