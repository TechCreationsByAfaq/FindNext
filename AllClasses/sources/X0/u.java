package x0;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final int f16777a;

    public /* synthetic */ u(int r12) {
        this.f16777a = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof u) == false) goto L10;
        int r33 = ((u) r32).f16777a;
        if (this.f16777a != r33) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f16777a;
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.f16777a + ')';
    }
}
