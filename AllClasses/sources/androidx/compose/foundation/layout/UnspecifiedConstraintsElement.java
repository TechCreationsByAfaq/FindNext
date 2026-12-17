package androidx.compose.foundation.layout;

import A.s0;
import D0.V;
import Y0.e;
import e0.AbstractC1005p;

/* loaded from: classes.dex */
final class UnspecifiedConstraintsElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final float f8984a;

    /* renamed from: b, reason: collision with root package name */
    public final float f8985b;

    public UnspecifiedConstraintsElement(float r12, float r22) {
        this.f8984a = r12;
        this.f8985b = r22;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof UnspecifiedConstraintsElement) == true) goto L5;
        return false;
    L5:
        UnspecifiedConstraintsElement r43 = (UnspecifiedConstraintsElement) r42;
        float r02 = r43.f8984a;
        if (e.a(this.f8984a, r02) == true) goto L8;
        return false;
    L8:
        if (e.a(this.f8985b, r43.f8985b) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f8984a) * 31;
        return Float.floatToIntBits(this.f8985b) + r02;
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        s0 r02 = new s0();
        r02.f201s = this.f8984a;
        r02.f202t = this.f8985b;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        s0 r23 = (s0) r22;
        r23.f201s = this.f8984a;
        r23.f202t = this.f8985b;
    }
}
