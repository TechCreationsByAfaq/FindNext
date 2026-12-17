package androidx.compose.ui.graphics;

import B5.c;
import D0.AbstractC0124f;
import D0.V;
import D0.d0;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import l0.C1287o;

/* loaded from: classes.dex */
final class BlockGraphicsLayerElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final c f9070a;

    public BlockGraphicsLayerElement(c r12) {
        this.f9070a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof BlockGraphicsLayerElement) == true) goto L9;
        return false;
    L9:
        if (l.c(this.f9070a, ((BlockGraphicsLayerElement) r42).f9070a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f9070a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        return new C1287o(this.f9070a);
    }

    @Override // D0.V
    public final void k(AbstractC1005p r32) {
        C1287o r33 = (C1287o) r32;
        r33.f13062s = this.f9070a;
        d0 r02 = AbstractC0124f.t(r33, 2).f1243r;
        if (r02 == null) goto L6;
        r02.Y0(r33.f13062s, true);
        return;
    }

    public final String toString() {
        return "BlockGraphicsLayerElement(block=" + this.f9070a + ')';
    }
}
