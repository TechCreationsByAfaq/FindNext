package L3;

import S0.r;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f3522a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3523b;

    public a(String r12, String r22) {
        this.f3522a = r12;
        if (r22 == null) goto L7;
        this.f3523b = r22;
        return;
    L7:
        throw new NullPointerException("Null version");
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof a) == false) goto L14;
        a r53 = (a) r52;
        String r12 = r53.f3522a;
        if (this.f3522a.equals(r12) == false) goto L13;
        if (this.f3523b.equals(r53.f3523b) == false) goto L13;
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    public final int hashCode() {
        return ((this.f3522a.hashCode() ^ 1000003) * 1000003) ^ this.f3523b.hashCode();
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("LibraryVersion{libraryName=");
        r02.append(this.f3522a);
        r02.append(", version=");
        return r.u(r02, this.f3523b, "}");
    }
}
