package kotlin.jvm.internal;

/* loaded from: classes.dex */
public final class p implements d {

    /* renamed from: a, reason: collision with root package name */
    public final Class f12975a;

    public p(Class r22) {
        l.g(r22, "jClass");
        this.f12975a = r22;
    }

    @Override // kotlin.jvm.internal.d
    public final Class a() {
        return this.f12975a;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof p) == false) goto L7;
        Class r23 = ((p) r22).f12975a;
        if (l.c(this.f12975a, r23) == false) goto L7;
        return true;
    L7:
        return false;
    }

    public final int hashCode() {
        return this.f12975a.hashCode();
    }

    public final String toString() {
        return this.f12975a + " (Kotlin reflection is not available)";
    }
}
