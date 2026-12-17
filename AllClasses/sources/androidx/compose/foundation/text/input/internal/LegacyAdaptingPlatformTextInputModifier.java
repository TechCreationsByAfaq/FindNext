package androidx.compose.foundation.text.input.internal;

import D0.V;
import G.W;
import I.C0259f;
import I.x;
import K.O;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
final class LegacyAdaptingPlatformTextInputModifier extends V {

    /* renamed from: a, reason: collision with root package name */
    public final C0259f f9027a;

    /* renamed from: b, reason: collision with root package name */
    public final W f9028b;

    /* renamed from: c, reason: collision with root package name */
    public final O f9029c;

    public LegacyAdaptingPlatformTextInputModifier(C0259f r12, W r22, O r32) {
        this.f9027a = r12;
        this.f9028b = r22;
        this.f9029c = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof LegacyAdaptingPlatformTextInputModifier) == true) goto L8;
        return false;
    L8:
        LegacyAdaptingPlatformTextInputModifier r53 = (LegacyAdaptingPlatformTextInputModifier) r52;
        C0259f r12 = r53.f9027a;
        if (l.c(this.f9027a, r12) == true) goto L12;
        return false;
    L12:
        if (l.c(this.f9028b, r53.f9028b) == true) goto L15;
        return false;
    L15:
        if (l.c(this.f9029c, r53.f9029c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f9027a.hashCode() * 31;
        int r12 = (this.f9028b.hashCode() + r02) * 31;
        return this.f9029c.hashCode() + r12;
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        O r12 = this.f9029c;
        W r22 = this.f9028b;
        return new x(this.f9027a, r22, r12);
    }

    @Override // D0.V
    public final void k(AbstractC1005p r32) {
        x r33 = (x) r32;
        if (r33.f11180r == false) goto L5;
        r33.f2907s.h();
        r33.f2907s.k(r33);
    L5:
        C0259f r02 = this.f9027a;
        r33.f2907s = r02;
        if (r33.f11180r == true) goto L8;
    L12:
        r33.f2908t = this.f9028b;
        r33.f2909u = this.f9029c;
        return;
    L8:
        if (r02.f2880a != null) goto L11;
        r02.f2880a = r33;
        goto L12
    L11:
        throw new IllegalStateException("Expected textInputModifierNode to be null");
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.f9027a + ", legacyTextFieldState=" + this.f9028b + ", textFieldSelectionManager=" + this.f9029c + ')';
    }
}
