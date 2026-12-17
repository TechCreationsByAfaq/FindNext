package Q3;

import java.util.HashSet;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f5863a;

    public d(HashSet r12) {
        this.f5863a = r12;
    }

    public final boolean equals(Object r22) {
        if (r22 != this) goto L6;
        return true;
    L6:
        if ((r22 instanceof d) == false) goto L9;
        HashSet r23 = ((d) r22).f5863a;
        return this.f5863a.equals(r23);
    L9:
        return false;
    }

    public final int hashCode() {
        return this.f5863a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f5863a + "}";
    }
}
