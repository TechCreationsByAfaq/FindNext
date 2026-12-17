package androidx.compose.ui.draw;

import D0.AbstractC0124f;
import D0.V;
import D0.d0;
import Y0.e;
import e0.AbstractC1005p;
import f5.f;
import i0.C1180c;
import kotlin.jvm.internal.l;
import l0.C1287o;
import l0.C1292u;
import l0.S;
import w.AbstractC1840h;

/* loaded from: classes.dex */
public final class ShadowGraphicsLayerElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final S f9053a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9054b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9055c;

    /* renamed from: d, reason: collision with root package name */
    public final long f9056d;

    public ShadowGraphicsLayerElement(S r22, boolean r32, long r42, long r6) {
        float r02 = AbstractC1840h.f16294a;
        this.f9053a = r22;
        this.f9054b = r32;
        this.f9055c = r42;
        this.f9056d = r6;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ShadowGraphicsLayerElement) == true) goto L8;
        return false;
    L8:
        ShadowGraphicsLayerElement r82 = (ShadowGraphicsLayerElement) r8;
        r82.getClass();
        float r12 = AbstractC1840h.f16297d;
        if (e.a(r12, r12) == true) goto L12;
        return false;
    L12:
        if (l.c(this.f9053a, r82.f9053a) == true) goto L15;
        return false;
    L15:
        if (this.f9054b == r82.f9054b) goto L18;
        return false;
    L18:
        if (C1292u.c(this.f9055c, r82.f9055c) == true) goto L21;
        return false;
    L21:
        if (C1292u.c(this.f9056d, r82.f9056d) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(AbstractC1840h.f16297d) * 31;
        int r22 = (this.f9053a.hashCode() + r02) * 31;
        if (this.f9054b == false) goto L5;
        int r03 = 1231;
    L6:
        int r04 = f.p((r22 + r03) * 31, this.f9055c, 31);
        return C1292u.i(this.f9056d) + r04;
    L5:
        r03 = 1237;
        goto L6
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        return new C1287o(new C1180c(this, 1));
    }

    @Override // D0.V
    public final void k(AbstractC1005p r32) {
        C1287o r33 = (C1287o) r32;
        r33.f13062s = new C1180c(this, 1);
        d0 r02 = AbstractC0124f.t(r33, 2).f1243r;
        if (r02 == null) goto L6;
        r02.Y0(r33.f13062s, true);
        return;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        r02.append(e.b(AbstractC1840h.f16297d));
        r02.append(", shape=");
        r02.append(this.f9053a);
        r02.append(", clip=");
        r02.append(this.f9054b);
        r02.append(", ambientColor=");
        f.y(this.f9055c, r02, ", spotColor=");
        r02.append(C1292u.j(this.f9056d));
        r02.append(')');
        return r02.toString();
    }
}
