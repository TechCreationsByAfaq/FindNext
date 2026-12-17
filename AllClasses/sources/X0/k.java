package X0;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f7277a;

    public /* synthetic */ k(int r12) {
        this.f7277a = r12;
    }

    public static final boolean a(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static String b(int r12) {
        if (a(r12, 1) == false) goto L6;
        return "Ltr";
    L6:
        if (a(r12, 2) == false) goto L9;
        return "Rtl";
    L9:
        if (a(r12, 3) == false) goto L12;
        return "Content";
    L12:
        if (a(r12, 4) == false) goto L15;
        return "ContentOrLtr";
    L15:
        if (a(r12, 5) == false) goto L18;
        return "ContentOrRtl";
    L18:
        if (a(r12, Integer.MIN_VALUE) == false) goto L20;
        return "Unspecified";
    L20:
        return "Invalid";
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof k) == false) goto L10;
        int r33 = ((k) r32).f7277a;
        if (this.f7277a != r33) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f7277a;
    }

    public final String toString() {
        return b(this.f7277a);
    }
}
