package A;

import e0.C0997h;

/* renamed from: A.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0031z extends AbstractC0005b {

    /* renamed from: h, reason: collision with root package name */
    public final C0997h f242h;

    public C0031z(C0997h r12) {
        this.f242h = r12;
    }

    @Override // A.AbstractC0005b
    public final int c(int r22, Y0.k r32) {
        return this.f242h.a(0, r22);
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C0031z) == true) goto L9;
        return false;
    L9:
        if (kotlin.jvm.internal.l.c(this.f242h, ((C0031z) r42).f242h) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f242h.f11159a);
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.f242h + ')';
    }
}
