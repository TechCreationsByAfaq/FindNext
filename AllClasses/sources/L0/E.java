package l0;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final int f12988a;

    public /* synthetic */ E(int r12) {
        this.f12988a = r12;
    }

    public static final boolean a(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof E) == false) goto L10;
        int r33 = ((E) r32).f12988a;
        if (this.f12988a != r33) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f12988a;
    }

    public final String toString() {
        int r02 = this.f12988a;
        if (a(r02, 0) == false) goto L6;
        return "Argb8888";
    L6:
        if (a(r02, 1) == false) goto L9;
        return "Alpha8";
    L9:
        if (a(r02, 2) == false) goto L12;
        return "Rgb565";
    L12:
        if (a(r02, 3) == false) goto L15;
        return "F16";
    L15:
        if (a(r02, 4) == false) goto L17;
        return "Gpu";
    L17:
        return "Unknown";
    }
}
