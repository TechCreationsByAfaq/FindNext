package t3;

/* renamed from: t3.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1736x {

    /* renamed from: b, reason: collision with root package name */
    public static final C1736x f15583b = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15584a;

    static {
        f15583b = new C1736x(false);
    }

    public C1736x(boolean r12) {
        this.f15584a = r12;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L14:
        return false;
    L8:
        if (C1736x.class != r52.getClass()) goto L14;
        if (this.f15584a == ((C1736x) r52).f15584a) goto L13;
        return false;
    L13:
        return true;
    }

    public final int hashCode() {
        return (this.f15584a ? 1 : 0) * 31;
    }
}
