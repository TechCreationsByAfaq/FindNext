package androidx.compose.ui.input.key;

import B5.c;
import D0.V;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import v0.e;

/* loaded from: classes.dex */
final class KeyInputElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final c f9079a;

    /* renamed from: b, reason: collision with root package name */
    public final m f9080b;

    /* JADX WARN: Multi-variable type inference failed */
    public KeyInputElement(c r12, c r22) {
        this.f9079a = r12;
        this.f9080b = (m) r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof KeyInputElement) == true) goto L8;
        return false;
    L8:
        KeyInputElement r53 = (KeyInputElement) r52;
        c r12 = r53.f9079a;
        if (l.c(this.f9079a, r12) == true) goto L12;
        return false;
    L12:
        if (l.c(this.f9080b, r53.f9080b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = 0;
        c r12 = this.f9079a;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r14 = r13 * 31;
        m r22 = this.f9080b;
        if (r22 == null) goto L11;
        r02 = r22.hashCode();
    L11:
        return r14 + r02;
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        e r02 = new e();
        r02.f16127s = this.f9079a;
        r02.f16128t = this.f9080b;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        e r23 = (e) r22;
        r23.f16127s = this.f9079a;
        r23.f16128t = this.f9080b;
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.f9079a + ", onPreKeyEvent=" + this.f9080b + ')';
    }
}
