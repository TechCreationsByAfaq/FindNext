package S0;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f6691a;

    public /* synthetic */ l(int r12) {
        this.f6691a = r12;
    }

    public static final boolean a(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static String b(int r12) {
        if (a(r12, -1) == false) goto L6;
        return "Unspecified";
    L6:
        if (a(r12, 0) == false) goto L9;
        return "None";
    L9:
        if (a(r12, 1) == false) goto L12;
        return "Default";
    L12:
        if (a(r12, 2) == false) goto L15;
        return "Go";
    L15:
        if (a(r12, 3) == false) goto L18;
        return "Search";
    L18:
        if (a(r12, 4) == false) goto L21;
        return "Send";
    L21:
        if (a(r12, 5) == false) goto L24;
        return "Previous";
    L24:
        if (a(r12, 6) == false) goto L27;
        return "Next";
    L27:
        if (a(r12, 7) == false) goto L29;
        return "Done";
    L29:
        return "Invalid";
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof l) == false) goto L10;
        int r33 = ((l) r32).f6691a;
        if (this.f6691a != r33) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f6691a;
    }

    public final String toString() {
        return b(this.f6691a);
    }
}
