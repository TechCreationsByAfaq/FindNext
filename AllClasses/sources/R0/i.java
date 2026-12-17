package R0;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f6242a;

    public /* synthetic */ i(int r12) {
        this.f6242a = r12;
    }

    public static final boolean a(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof i) == false) goto L10;
        int r33 = ((i) r32).f6242a;
        if (this.f6242a != r33) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f6242a;
    }

    public final String toString() {
        int r12 = this.f6242a;
        if (a(r12, 0) == false) goto L6;
        return "Normal";
    L6:
        if (a(r12, 1) == false) goto L8;
        return "Italic";
    L8:
        return "Invalid";
    }
}
