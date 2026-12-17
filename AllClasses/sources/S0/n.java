package S0;

/* loaded from: classes.dex */
public final class n {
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
        return "Characters";
    L12:
        if (a(r12, 2) == false) goto L15;
        return "Words";
    L15:
        if (a(r12, 3) == false) goto L17;
        return "Sentences";
    L17:
        return "Invalid";
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof n) == true) goto L5;
        return false;
    L5:
        ((n) r22).getClass();
        return true;
    }

    public final int hashCode() {
        return -1;
    }

    public final String toString() {
        return b(-1);
    }
}
