package androidx.compose.ui.draw;

import B0.J;
import D0.AbstractC0124f;
import D0.V;
import e0.AbstractC1005p;
import e0.InterfaceC0993d;
import f5.f;
import i0.i;
import k0.C1246f;
import kotlin.jvm.internal.l;
import l0.C1284l;
import q0.AbstractC1568b;

/* loaded from: classes.dex */
final class PainterElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1568b f9048a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0993d f9049b;

    /* renamed from: c, reason: collision with root package name */
    public final J f9050c;

    /* renamed from: d, reason: collision with root package name */
    public final float f9051d;

    /* renamed from: e, reason: collision with root package name */
    public final C1284l f9052e;

    public PainterElement(AbstractC1568b r12, InterfaceC0993d r22, J r32, float r42, C1284l r52) {
        this.f9048a = r12;
        this.f9049b = r22;
        this.f9050c = r32;
        this.f9051d = r42;
        this.f9052e = r52;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof PainterElement) == true) goto L8;
        return false;
    L8:
        PainterElement r53 = (PainterElement) r52;
        AbstractC1568b r12 = r53.f9048a;
        if (l.c(this.f9048a, r12) == true) goto L12;
        return false;
    L12:
        if (l.c(this.f9049b, r53.f9049b) == true) goto L15;
        return false;
    L15:
        if (l.c(this.f9050c, r53.f9050c) == true) goto L18;
        return false;
    L18:
        if (Float.compare(this.f9051d, r53.f9051d) == 0) goto L21;
        return false;
    L21:
        if (l.c(this.f9052e, r53.f9052e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r02 = ((this.f9048a.hashCode() * 31) + 1231) * 31;
        int r22 = (this.f9049b.hashCode() + r02) * 31;
        int r03 = (this.f9050c.hashCode() + r22) * 31;
        int r04 = f.o(this.f9051d, r03, 31);
        C1284l r12 = this.f9052e;
        if (r12 != null) goto L5;
        int r13 = 0;
    L7:
        return r04 + r13;
    L5:
        r13 = r12.hashCode();
        goto L7
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        i r02 = new i();
        r02.f12485s = this.f9048a;
        r02.f12486t = true;
        r02.f12487u = this.f9049b;
        r02.f12488v = this.f9050c;
        r02.f12489w = this.f9051d;
        r02.f12490x = this.f9052e;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r8) {
        i r82 = (i) r8;
        boolean r02 = r82.f12486t;
        AbstractC1568b r22 = this.f9048a;
        if (r02 == true) goto L5;
    L8:
        boolean r03 = true;
    L9:
        r82.f12485s = r22;
        r82.f12486t = true;
        r82.f12487u = this.f9049b;
        r82.f12488v = this.f9050c;
        r82.f12489w = this.f9051d;
        r82.f12490x = this.f9052e;
        if (r03 == false) goto L12;
        AbstractC0124f.o(r82);
    L12:
        AbstractC0124f.n(r82);
        return;
    L5:
        if (C1246f.a(r82.f12485s.d(), r22.d()) == false) goto L8;
        r03 = false;
        goto L9
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f9048a + ", sizeToIntrinsics=true, alignment=" + this.f9049b + ", contentScale=" + this.f9050c + ", alpha=" + this.f9051d + ", colorFilter=" + this.f9052e + ')';
    }
}
