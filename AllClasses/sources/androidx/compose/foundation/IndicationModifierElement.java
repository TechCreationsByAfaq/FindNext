package androidx.compose.foundation;

import D0.InterfaceC0131m;
import D0.V;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import v.Z;
import v.a0;
import z.j;

/* loaded from: classes.dex */
final class IndicationModifierElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final j f8937a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f8938b;

    public IndicationModifierElement(j r12, a0 r22) {
        this.f8937a = r12;
        this.f8938b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof IndicationModifierElement) == true) goto L8;
        return false;
    L8:
        IndicationModifierElement r53 = (IndicationModifierElement) r52;
        j r12 = r53.f8937a;
        if (l.c(this.f8937a, r12) == true) goto L12;
        return false;
    L12:
        if (l.c(this.f8938b, r53.f8938b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f8937a.hashCode() * 31;
        return this.f8938b.hashCode() + r02;
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        InterfaceC0131m r12 = this.f8938b.a(this.f8937a);
        Z r02 = new Z();
        r02.f15959u = r12;
        r02.u0(r12);
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r32) {
        Z r33 = (Z) r32;
        InterfaceC0131m r02 = this.f8938b.a(this.f8937a);
        r33.v0(r33.f15959u);
        r33.f15959u = r02;
        r33.u0(r02);
    }
}
