package X0;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f7272a;

    public /* synthetic */ i(int r12) {
        this.f7272a = r12;
    }

    public static final boolean a(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static String b(int r12) {
        if (a(r12, 1) == false) goto L6;
        return "Left";
    L6:
        if (a(r12, 2) == false) goto L9;
        return "Right";
    L9:
        if (a(r12, 3) == false) goto L12;
        return "Center";
    L12:
        if (a(r12, 4) == false) goto L15;
        return "Justify";
    L15:
        if (a(r12, 5) == false) goto L18;
        return "Start";
    L18:
        if (a(r12, 6) == false) goto L21;
        return "End";
    L21:
        if (a(r12, Integer.MIN_VALUE) == false) goto L23;
        return "Unspecified";
    L23:
        return "Invalid";
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof i) == false) goto L10;
        int r33 = ((i) r32).f7272a;
        if (this.f7272a != r33) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f7272a;
    }

    public final String toString() {
        return b(this.f7272a);
    }
}
