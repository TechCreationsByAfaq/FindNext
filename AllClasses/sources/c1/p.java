package c1;

import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class p {
    public final boolean equals(Object r32) {
        if (this != r32) goto L6;
        return true;
    L6:
        if ((r32 instanceof p) == true) goto L9;
        return false;
    L9:
        ((p) r32).getClass();
        return true;
    }

    public final int hashCode() {
        return ((((AbstractC1756i.e(1) + 1221152) * 31) + 1231) * 31) + 1231;
    }
}
