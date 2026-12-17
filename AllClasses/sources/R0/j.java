package R0;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f6243a;

    public /* synthetic */ j(int r12) {
        this.f6243a = r12;
    }

    public static final boolean a(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static String b(int r12) {
        if (a(r12, 0) == false) goto L6;
        return "None";
    L6:
        if (a(r12, 1) == false) goto L9;
        return "All";
    L9:
        if (a(r12, 2) == false) goto L12;
        return "Weight";
    L12:
        if (a(r12, 3) == false) goto L14;
        return "Style";
    L14:
        return "Invalid";
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof j) == false) goto L10;
        int r33 = ((j) r32).f6243a;
        if (this.f6243a != r33) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f6243a;
    }

    public final String toString() {
        return b(this.f6243a);
    }
}
