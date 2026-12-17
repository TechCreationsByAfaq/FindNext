package P;

import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class U0 {
    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L14:
        return false;
    L8:
        if (U0.class != r52.getClass()) goto L14;
        U0 r53 = (U0) r52;
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public final int hashCode() {
        int r12 = AbstractC1756i.e(1);
        return r12 + ((((-1942453759) * 31) + 1237) * 31);
    }
}
