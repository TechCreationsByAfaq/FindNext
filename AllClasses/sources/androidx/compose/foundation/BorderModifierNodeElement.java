package androidx.compose.foundation;

import D0.V;
import e0.AbstractC1005p;
import i0.C1179b;
import kotlin.jvm.internal.l;
import l0.S;
import l0.U;
import v.C1814u;

/* loaded from: classes.dex */
public final class BorderModifierNodeElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final float f8927a;

    /* renamed from: b, reason: collision with root package name */
    public final U f8928b;

    /* renamed from: c, reason: collision with root package name */
    public final S f8929c;

    public BorderModifierNodeElement(float r12, U r22, S r32) {
        this.f8927a = r12;
        this.f8928b = r22;
        this.f8929c = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof BorderModifierNodeElement) == true) goto L8;
        return false;
    L8:
        BorderModifierNodeElement r53 = (BorderModifierNodeElement) r52;
        float r12 = r53.f8927a;
        if (Y0.e.a(this.f8927a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f8928b.equals(r53.f8928b) == true) goto L15;
        return false;
    L15:
        if (l.c(this.f8929c, r53.f8929c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = f5.f.p(Float.floatToIntBits(this.f8927a) * 31, this.f8928b.f13033a, 31);
        return this.f8929c.hashCode() + r02;
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        U r12 = this.f8928b;
        S r22 = this.f8929c;
        return new C1814u(this.f8927a, r12, r22);
    }

    @Override // D0.V
    public final void k(AbstractC1005p r42) {
        C1814u r43 = (C1814u) r42;
        float r02 = r43.f16087v;
        float r12 = this.f8927a;
        boolean r03 = Y0.e.a(r02, r12);
        C1179b r22 = r43.f16090y;
        if (r03 == true) goto L5;
        r43.f16087v = r12;
        r22.u0();
    L5:
        U r04 = r43.f16088w;
        U r13 = this.f8928b;
        if (l.c(r04, r13) == true) goto L8;
        r43.f16088w = r13;
        r22.u0();
    L8:
        S r05 = r43.f16089x;
        S r14 = this.f8929c;
        if (l.c(r05, r14) == true) goto L12;
        r43.f16089x = r14;
        r22.u0();
        return;
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + Y0.e.b(this.f8927a) + ", brush=" + this.f8928b + ", shape=" + this.f8929c + ')';
    }
}
