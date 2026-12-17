package j0;

/* renamed from: j0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1213b {

    /* renamed from: a, reason: collision with root package name */
    public final int f12625a;

    public /* synthetic */ C1213b(int r12) {
        this.f12625a = r12;
    }

    public static final boolean a(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static String b(int r12) {
        if (a(r12, 1) == false) goto L6;
        return "Next";
    L6:
        if (a(r12, 2) == false) goto L9;
        return "Previous";
    L9:
        if (a(r12, 3) == false) goto L12;
        return "Left";
    L12:
        if (a(r12, 4) == false) goto L15;
        return "Right";
    L15:
        if (a(r12, 5) == false) goto L18;
        return "Up";
    L18:
        if (a(r12, 6) == false) goto L21;
        return "Down";
    L21:
        if (a(r12, 7) == false) goto L24;
        return "Enter";
    L24:
        if (a(r12, 8) == false) goto L26;
        return "Exit";
    L26:
        return "Invalid FocusDirection";
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof C1213b) == false) goto L10;
        int r33 = ((C1213b) r32).f12625a;
        if (this.f12625a != r33) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f12625a;
    }

    public final String toString() {
        return b(this.f12625a);
    }
}
