package X0;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f7260a;

    public /* synthetic */ d(int r12) {
        this.f7260a = r12;
    }

    public static final boolean a(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static String b(int r12) {
        if (a(r12, 1) == false) goto L6;
        return "Hyphens.None";
    L6:
        if (a(r12, 2) == false) goto L9;
        return "Hyphens.Auto";
    L9:
        if (a(r12, Integer.MIN_VALUE) == false) goto L11;
        return "Hyphens.Unspecified";
    L11:
        return "Invalid";
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof d) == false) goto L10;
        int r33 = ((d) r32).f7260a;
        if (this.f7260a != r33) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f7260a;
    }

    public final String toString() {
        return b(this.f7260a);
    }
}
