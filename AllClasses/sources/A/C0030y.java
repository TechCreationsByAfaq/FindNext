package A;

import e0.C0996g;

/* renamed from: A.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0030y extends AbstractC0005b {

    /* renamed from: h, reason: collision with root package name */
    public final C0996g f221h;

    public C0030y(C0996g r12) {
        this.f221h = r12;
    }

    @Override // A.AbstractC0005b
    public final int c(int r32, Y0.k r42) {
        return this.f221h.a(0, r32, r42);
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C0030y) == true) goto L9;
        return false;
    L9:
        if (kotlin.jvm.internal.l.c(this.f221h, ((C0030y) r42).f221h) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f221h.f11158a);
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.f221h + ')';
    }
}
