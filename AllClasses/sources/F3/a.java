package F3;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f2252a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2253b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2254c;

    public a(String r12, long r22, long r42) {
        this.f2252a = r12;
        this.f2253b = r22;
        this.f2254c = r42;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == false) goto L16;
        a r82 = (a) r8;
        String r12 = r82.f2252a;
        if (this.f2252a.equals(r12) == false) goto L15;
        if (this.f2253b != r82.f2253b) goto L15;
        if (this.f2254c != r82.f2254c) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    }

    public final int hashCode() {
        int r02 = (this.f2252a.hashCode() ^ 1000003) * 1000003;
        long r22 = this.f2253b;
        long r12 = this.f2254c;
        return ((r02 ^ ((int) (r22 ^ (r22 >>> 32)))) * 1000003) ^ ((int) (r12 ^ (r12 >>> 32)));
    }

    public final String toString() {
        return "InstallationTokenResult{token=" + this.f2252a + ", tokenExpirationTimestamp=" + this.f2253b + ", tokenCreationTimestamp=" + this.f2254c + "}";
    }
}
