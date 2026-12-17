package Q3;

/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: b, reason: collision with root package name */
    public final String f5858b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5859c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5860d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5861e;

    /* renamed from: f, reason: collision with root package name */
    public final long f5862f;

    public c(String r12, String r22, String r32, String r42, long r52) {
        this.f5858b = r12;
        this.f5859c = r22;
        this.f5860d = r32;
        this.f5861e = r42;
        this.f5862f = r52;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof e) == false) goto L20;
        e r82 = (e) r8;
        String r12 = ((c) r82).f5858b;
        if (this.f5858b.equals(r12) == false) goto L19;
        c r83 = (c) r82;
        if (this.f5859c.equals(r83.f5859c) == false) goto L19;
        if (this.f5860d.equals(r83.f5860d) == false) goto L19;
        if (this.f5861e.equals(r83.f5861e) == false) goto L19;
        if (this.f5862f != r83.f5862f) goto L19;
        return true;
    L19:
        return false;
    L20:
        return false;
    }

    public final int hashCode() {
        int r02 = (((((((this.f5858b.hashCode() ^ 1000003) * 1000003) ^ this.f5859c.hashCode()) * 1000003) ^ this.f5860d.hashCode()) * 1000003) ^ this.f5861e.hashCode()) * 1000003;
        long r22 = this.f5862f;
        return r02 ^ ((int) ((r22 >>> 32) ^ r22));
    }

    public final String toString() {
        return "RolloutAssignment{rolloutId=" + this.f5858b + ", variantId=" + this.f5859c + ", parameterKey=" + this.f5860d + ", parameterValue=" + this.f5861e + ", templateVersion=" + this.f5862f + "}";
    }
}
