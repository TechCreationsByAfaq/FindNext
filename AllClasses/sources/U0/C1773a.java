package u0;

/* renamed from: u0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1773a {

    /* renamed from: a, reason: collision with root package name */
    public final int f15864a;

    public /* synthetic */ C1773a(int r12) {
        this.f15864a = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof C1773a) == false) goto L10;
        int r33 = ((C1773a) r32).f15864a;
        if (this.f15864a != r33) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f15864a;
    }

    public final String toString() {
        int r12 = this.f15864a;
        if (r12 != 1) goto L6;
        return "Touch";
    L6:
        if (r12 != 2) goto L8;
        return "Keyboard";
    L8:
        return "Error";
    }
}
