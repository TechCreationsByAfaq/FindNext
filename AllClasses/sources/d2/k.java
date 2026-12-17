package d2;

/* loaded from: classes.dex */
public final class k extends r {

    /* renamed from: a, reason: collision with root package name */
    public final i f11091a;

    public k(i r12) {
        this.f11091a = r12;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof r) == false) goto L14;
        r r53 = (r) r52;
        Object r12 = q.f11107a;
        ((k) r53).getClass();
        if (r12.equals(r12) == false) goto L13;
        if (this.f11091a.equals(((k) r53).f11091a) == false) goto L13;
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    public final int hashCode() {
        return ((q.f11107a.hashCode() ^ 1000003) * 1000003) ^ this.f11091a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + q.f11107a + ", androidClientInfo=" + this.f11091a + "}";
    }
}
