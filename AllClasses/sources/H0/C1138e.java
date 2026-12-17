package h0;

import A.e0;
import D0.AbstractC0124f;
import D0.InterfaceC0131m;
import D0.t0;
import android.view.DragEvent;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import x2.i;

/* renamed from: h0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1138e extends AbstractC1005p implements t0, InterfaceC0131m {

    /* renamed from: s, reason: collision with root package name */
    public C1138e f12235s;

    @Override // e0.AbstractC1005p
    public final void n0() {
        this.f12235s = null;
    }

    @Override // D0.t0
    public final Object o() {
        return C1136c.f12232a;
    }

    public final boolean u0(i r22) {
        C1138e r02 = this.f12235s;
        if (r02 != null) goto L6;
        return false;
    L6:
        return r02.u0(r22);
    }

    public final void v0(i r22) {
        C1138e r02 = this.f12235s;
        if (r02 == null) goto L6;
        r02.v0(r22);
        return;
    }

    public final void w0(i r22) {
        C1138e r02 = this.f12235s;
        if (r02 == null) goto L5;
        r02.w0(r22);
    L5:
        this.f12235s = null;
    }

    public final void x0(i r52) {
        C1138e r02 = this.f12235s;
        if (r02 == null) goto L8;
        DragEvent r12 = (DragEvent) r52.f16851b;
        if (D5.b.f(r02, I2.b.j(r12.getX(), r12.getY())) != true) goto L8;
        C1138e r13 = r02;
    L12:
        if (r13 == null) goto L15;
        if (r02 != null) goto L15;
        r13.v0(r52);
        r13.x0(r52);
    L26:
        this.f12235s = r13;
        return;
    L15:
        if (r13 != null) goto L19;
        if (r02 == null) goto L19;
        r02.w0(r52);
    L19:
        if (l.c(r13, r02) == true) goto L24;
        if (r13 == null) goto L22;
        r13.v0(r52);
        r13.x0(r52);
    L22:
        if (r02 == null) goto L26;
        r02.w0(r52);
        goto L26
    L24:
        if (r13 == null) goto L26;
        r13.x0(r52);
    L8:
        if (this.f11168a.f11180r == true) goto L10;
        t0 r14 = null;
    L11:
        r13 = (C1138e) r14;
        goto L12
    L10:
        x r15 = new x();
        AbstractC0124f.z(this, new e0(r15, this, r52, 10));
        r14 = (t0) r15.f12981a;
        goto L11
    }

    public final void y0(i r22) {
        C1138e r02 = this.f12235s;
        if (r02 == null) goto L6;
        r02.y0(r22);
        return;
    }
}
