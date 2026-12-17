package S0;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f6698a;

    public /* synthetic */ o(int r12) {
        this.f6698a = r12;
    }

    public static final boolean a(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static String b(int r12) {
        if (a(r12, 0) == false) goto L6;
        return "Unspecified";
    L6:
        if (a(r12, 1) == false) goto L9;
        return "Text";
    L9:
        if (a(r12, 2) == false) goto L12;
        return "Ascii";
    L12:
        if (a(r12, 3) == false) goto L15;
        return "Number";
    L15:
        if (a(r12, 4) == false) goto L18;
        return "Phone";
    L18:
        if (a(r12, 5) == false) goto L21;
        return "Uri";
    L21:
        if (a(r12, 6) == false) goto L24;
        return "Email";
    L24:
        if (a(r12, 7) == false) goto L27;
        return "Password";
    L27:
        if (a(r12, 8) == false) goto L30;
        return "NumberPassword";
    L30:
        if (a(r12, 9) == false) goto L32;
        return "Decimal";
    L32:
        return "Invalid";
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof o) == false) goto L10;
        int r33 = ((o) r32).f6698a;
        if (this.f6698a != r33) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f6698a;
    }

    public final String toString() {
        return b(this.f6698a);
    }
}
