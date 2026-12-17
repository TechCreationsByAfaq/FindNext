package H5;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class c extends a {
    static {
        new c(1, 0);
    }

    public final boolean equals(Object r52) {
        if ((r52 instanceof c) == false) goto L14;
        char r02 = this.f2822a;
        char r12 = this.f2823b;
        if (l.h(r02, r12) <= 0) goto L9;
        c r22 = (c) r52;
        if (l.h(r22.f2822a, r22.f2823b) <= 0) goto L9;
    L13:
        return true;
    L9:
        c r53 = (c) r52;
        if (r02 != r53.f2822a) goto L14;
        if (r12 == r53.f2823b) goto L13;
    L14:
        return false;
    }

    public final int hashCode() {
        char r02 = this.f2822a;
        char r12 = this.f2823b;
        if (l.h(r02, r12) <= 0) goto L6;
        return -1;
    L6:
        return (r02 * 31) + r12;
    }

    public final String toString() {
        return this.f2822a + ".." + this.f2823b;
    }
}
