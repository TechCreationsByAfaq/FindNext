package a2;

/* renamed from: a2.x1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0647x1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f8664a;

    /* renamed from: b, reason: collision with root package name */
    public final long f8665b;

    public C0647x1(String r22, long r32) {
        kotlin.jvm.internal.l.g(r22, "message");
        this.f8664a = r22;
        this.f8665b = r32;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C0647x1) == true) goto L8;
        return false;
    L8:
        C0647x1 r82 = (C0647x1) r8;
        String r12 = r82.f8664a;
        if (kotlin.jvm.internal.l.c(this.f8664a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f8665b == r82.f8665b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f8664a.hashCode() * 31;
        long r22 = this.f8665b;
        return r02 + ((int) (r22 ^ (r22 >>> 32)));
    }

    public final String toString() {
        return "PlaceActivity(message=" + this.f8664a + ", time=" + this.f8665b + ")";
    }
}
