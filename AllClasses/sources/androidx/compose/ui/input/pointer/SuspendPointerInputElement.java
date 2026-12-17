package androidx.compose.ui.input.pointer;

import B5.e;
import D0.V;
import G.f0;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import x0.C1911A;

/* loaded from: classes.dex */
public final class SuspendPointerInputElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final Object f9083a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9084b;

    /* renamed from: c, reason: collision with root package name */
    public final e f9085c;

    public SuspendPointerInputElement(Object r12, f0 r22, e r32, int r42) {
        if ((r42 & 2) == 0) goto L5;
        r22 = null;
    L5:
        this.f9083a = r12;
        this.f9084b = r22;
        this.f9085c = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof SuspendPointerInputElement) == true) goto L8;
        return false;
    L8:
        SuspendPointerInputElement r53 = (SuspendPointerInputElement) r52;
        Object r12 = r53.f9083a;
        if (l.c(this.f9083a, r12) == true) goto L12;
        return false;
    L12:
        if (l.c(this.f9084b, r53.f9084b) == true) goto L15;
        return false;
    L15:
        if (this.f9085c != r53.f9085c) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        int r02 = 0;
        Object r12 = this.f9083a;
        if (r12 == null) goto L5;
        int r13 = r12.hashCode();
    L6:
        int r14 = r13 * 31;
        Object r22 = this.f9084b;
        if (r22 == null) goto L10;
        r02 = r22.hashCode();
    L10:
        return this.f9085c.hashCode() + ((r14 + r02) * 961);
    L5:
        r13 = 0;
        goto L6
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        Object r12 = this.f9084b;
        e r22 = this.f9085c;
        return new C1911A(this.f9083a, r12, r22);
    }

    @Override // D0.V
    public final void k(AbstractC1005p r52) {
        C1911A r53 = (C1911A) r52;
        Object r02 = r53.f16706s;
        Object r12 = this.f9083a;
        boolean r22 = true;
        boolean r03 = !l.c(r02, r12);
        r53.f16706s = r12;
        Object r13 = r53.f16707t;
        Object r32 = this.f9084b;
        if (l.c(r13, r32) == false) goto L6;
        r22 = r03;
    L6:
        r53.f16707t = r32;
        if (r22 == false) goto L9;
        r53.w0();
    L9:
        r53.f16708u = this.f9085c;
    }
}
