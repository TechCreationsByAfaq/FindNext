package Y0;

import A.AbstractC0028w;
import a.AbstractC0552a;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f7344a;

    public /* synthetic */ a(long r12) {
        this.f7344a = r12;
    }

    public static long a(long r12, int r32, int r42, int r52, int r6, int r7) {
        if ((r7 & 1) == 0) goto L6;
        r32 = j(r12);
    L6:
        if ((r7 & 2) == 0) goto L9;
        r42 = h(r12);
    L9:
        if ((r7 & 4) == 0) goto L12;
        r52 = i(r12);
    L12:
        if ((r7 & 8) == 0) goto L14;
        r6 = g(r12);
    L14:
        boolean r13 = true;
        if (r52 < 0) goto L18;
        if (r32 < 0) goto L18;
        boolean r72 = true;
    L20:
        if (r72 == false) goto L33;
        if (r42 >= r32) goto L25;
        r13 = false;
    L25:
        if (r13 == false) goto L31;
        if (r6 >= r52) goto L28;
        v0.c.Y("maxHeight(" + r6 + ") must be >= minHeight(" + r52 + ')');
        throw null;
    L28:
        return AbstractC0552a.E(r32, r42, r52, r6);
    L31:
        v0.c.Y("maxWidth(" + r42 + ") must be >= minWidth(" + r32 + ')');
        throw null;
    L33:
        v0.c.Y("minHeight(" + r52 + ") and minWidth(" + r32 + ") must be >= 0");
        throw null;
    L18:
        r72 = false;
        goto L20
    }

    public static final boolean b(long r02, long r22) {
        if (r02 != r22) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean c(long r32) {
        int r02 = (int) (3 & r32);
        int r12 = (r02 & 1) << 1;
        int r03 = (((r02 & 2) >> 1) * 3) + r12;
        int r13 = (1 << (18 - r03)) - 1;
        if ((((int) (r32 >> (r03 + 46))) & r13) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    public static final boolean d(long r32) {
        int r02 = (int) (3 & r32);
        int r12 = (r02 & 1) << 1;
        int r33 = (int) (r32 >> 33);
        if ((r33 & ((1 << (((((r02 & 2) >> 1) * 3) + r12) + 13)) - 1)) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    public static final boolean e(long r52) {
        int r02 = (int) (3 & r52);
        int r12 = (r02 & 1) << 1;
        int r03 = (((r02 & 2) >> 1) * 3) + r12;
        int r13 = (1 << (18 - r03)) - 1;
        int r32 = ((int) (r52 >> (r03 + 15))) & r13;
        int r53 = ((int) (r52 >> (r03 + 46))) & r13;
        if (r53 != 0) goto L5;
        int r54 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L6:
        if (r32 == r54) goto L10;
        return false;
    L10:
        return true;
    L5:
        r54 = r53 - 1;
        goto L6
    }

    public static final boolean f(long r52) {
        int r02 = (int) (3 & r52);
        int r12 = (r02 & 1) << 1;
        int r03 = (1 << (((((r02 & 2) >> 1) * 3) + r12) + 13)) - 1;
        int r13 = ((int) (r52 >> 2)) & r03;
        int r53 = ((int) (r52 >> 33)) & r03;
        if (r53 != 0) goto L5;
        int r54 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L6:
        if (r13 == r54) goto L10;
        return false;
    L10:
        return true;
    L5:
        r54 = r53 - 1;
        goto L6
    }

    public static final int g(long r32) {
        int r02 = (int) (3 & r32);
        int r12 = (r02 & 1) << 1;
        int r03 = (((r02 & 2) >> 1) * 3) + r12;
        int r13 = (1 << (18 - r03)) - 1;
        int r33 = ((int) (r32 >> (r03 + 46))) & r13;
        if (r33 != 0) goto L6;
        return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L6:
        return r33 - 1;
    }

    public static final int h(long r32) {
        int r02 = (int) (3 & r32);
        int r12 = (r02 & 1) << 1;
        int r33 = (int) (r32 >> 33);
        int r34 = r33 & ((1 << (((((r02 & 2) >> 1) * 3) + r12) + 13)) - 1);
        if (r34 != 0) goto L6;
        return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L6:
        return r34 - 1;
    }

    public static final int i(long r32) {
        int r02 = (int) (3 & r32);
        int r12 = (r02 & 1) << 1;
        int r03 = (((r02 & 2) >> 1) * 3) + r12;
        int r13 = (1 << (18 - r03)) - 1;
        return ((int) (r32 >> (r03 + 15))) & r13;
    }

    public static final int j(long r42) {
        int r02 = (int) (3 & r42);
        int r12 = (r02 & 1) << 1;
        int r43 = (int) (r42 >> 2);
        return r43 & ((1 << (((((r02 & 2) >> 1) * 3) + r12) + 13)) - 1);
    }

    public static String k(long r42) {
        int r02 = h(r42);
        String r12 = "Infinity";
        if (r02 != Integer.MAX_VALUE) goto L5;
        String r03 = "Infinity";
    L6:
        int r32 = g(r42);
        if (r32 == Integer.MAX_VALUE) goto L10;
        r12 = String.valueOf(r32);
    L10:
        StringBuilder r22 = new StringBuilder("Constraints(minWidth = ");
        r22.append(j(r42));
        r22.append(", maxWidth = ");
        r22.append(r03);
        r22.append(", minHeight = ");
        r22.append(i(r42));
        r22.append(", maxHeight = ");
        return AbstractC0028w.q(r22, r12, ')');
    L5:
        r03 = String.valueOf(r02);
        goto L6
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof a) == false) goto L10;
        long r22 = ((a) r7).f7344a;
        if (this.f7344a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f7344a;
        return (int) (r12 ^ (r12 >>> 32));
    }

    public final String toString() {
        return k(this.f7344a);
    }
}
