package O5;

import A.AbstractC0028w;
import p5.AbstractC1545k;
import q5.C1582b;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final long f4668a;

    public O(long r32) {
        this.f4668a = r32;
        if (r32 < 0) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(("replayExpiration(" + r32 + " ms) cannot be negative").toString());
    }

    public final boolean equals(Object r52) {
        if ((r52 instanceof O) == false) goto L7;
        O r53 = (O) r52;
        r53.getClass();
        if (this.f4668a != r53.f4668a) goto L7;
        return true;
    L7:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f4668a;
        return (((int) 0) * 31) + ((int) (r12 ^ (r12 >>> 32)));
    }

    public final String toString() {
        C1582b r02 = new C1582b(2);
        long r12 = this.f4668a;
        if (r12 >= Long.MAX_VALUE) goto L6;
        r02.add("replayExpiration=" + r12 + "ms");
    L6:
        return AbstractC0028w.q(new StringBuilder("SharingStarted.WhileSubscribed("), AbstractC1545k.z0(v0.c.l(r02), null, null, null, null, 63), ')');
    }
}
