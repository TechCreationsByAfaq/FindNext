package d2;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j extends p {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f11090a;

    public j(ArrayList r12) {
        this.f11090a = r12;
    }

    public final boolean equals(Object r22) {
        if (r22 != this) goto L6;
        return true;
    L6:
        if ((r22 instanceof p) == false) goto L9;
        ArrayList r23 = ((j) ((p) r22)).f11090a;
        return this.f11090a.equals(r23);
    L9:
        return false;
    }

    public final int hashCode() {
        return this.f11090a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f11090a + "}";
    }
}
