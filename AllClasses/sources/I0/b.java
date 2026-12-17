package I0;

import S0.r;
import kotlin.jvm.internal.l;
import r0.C1628f;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final C1628f f2928a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2929b;

    public b(C1628f r12, int r22) {
        this.f2928a = r12;
        this.f2929b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof b) == true) goto L8;
        return false;
    L8:
        b r53 = (b) r52;
        C1628f r12 = r53.f2928a;
        if (l.c(this.f2928a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f2929b == r53.f2929b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (this.f2928a.hashCode() * 31) + this.f2929b;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("ImageVectorEntry(imageVector=");
        r02.append(this.f2928a);
        r02.append(", configFlags=");
        return r.t(r02, this.f2929b, ')');
    }
}
