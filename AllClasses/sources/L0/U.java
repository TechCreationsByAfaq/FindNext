package l0;

import android.graphics.Shader;

/* loaded from: classes.dex */
public final class U extends AbstractC1288p {

    /* renamed from: a, reason: collision with root package name */
    public final long f13033a;

    public U(long r12) {
        this.f13033a = r12;
    }

    @Override // l0.AbstractC1288p
    public final void a(float r32, long r42, O5.K r6) {
        r6.f(1.0f);
        long r02 = this.f13033a;
        if (r32 == 1.0f) goto L6;
        r02 = C1292u.b(C1292u.d(r02) * r32, r02);
    L6:
        r6.h(r02);
        if (((Shader) r6.f4659c) == null) goto L10;
        r6.k(null);
        return;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof U) == true) goto L8;
        return false;
    L8:
        long r32 = ((U) r8).f13033a;
        if (C1292u.c(this.f13033a, r32) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return C1292u.i(this.f13033a);
    }

    public final String toString() {
        return "SolidColor(value=" + C1292u.j(this.f13033a) + ')';
    }
}
