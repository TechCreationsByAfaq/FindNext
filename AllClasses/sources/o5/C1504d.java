package o5;

/* renamed from: o5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1504d implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public static final C1504d f14123b = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f14124a;

    static {
        f14123b = new C1504d();
    }

    public C1504d() {
        this.f14124a = 131338;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r22) {
        C1504d r23 = (C1504d) r22;
        kotlin.jvm.internal.l.g(r23, "other");
        return this.f14124a - r23.f14124a;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C1504d) == false) goto L8;
        C1504d r43 = (C1504d) r42;
    L10:
        if (r43 != null) goto L13;
        return false;
    L13:
        if (this.f14124a != r43.f14124a) goto L16;
        return true;
    L16:
        return false;
    L8:
        r43 = null;
        goto L10
    }

    public final int hashCode() {
        return this.f14124a;
    }

    public final String toString() {
        return "2.1.10";
    }
}
