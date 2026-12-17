package K0;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f3338a;

    public /* synthetic */ g(int r12) {
        this.f3338a = r12;
    }

    public static final boolean a(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof g) == false) goto L10;
        int r33 = ((g) r32).f3338a;
        if (this.f3338a != r33) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f3338a;
    }

    public final String toString() {
        int r02 = this.f3338a;
        if (a(r02, 0) == false) goto L6;
        return "Button";
    L6:
        if (a(r02, 1) == false) goto L9;
        return "Checkbox";
    L9:
        if (a(r02, 2) == false) goto L12;
        return "Switch";
    L12:
        if (a(r02, 3) == false) goto L15;
        return "RadioButton";
    L15:
        if (a(r02, 4) == false) goto L18;
        return "Tab";
    L18:
        if (a(r02, 5) == false) goto L21;
        return "Image";
    L21:
        if (a(r02, 6) == false) goto L23;
        return "DropdownList";
    L23:
        return "Unknown";
    }
}
