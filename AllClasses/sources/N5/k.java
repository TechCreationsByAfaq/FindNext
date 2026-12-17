package N5;

import C.y;
import L5.N0;
import java.util.concurrent.atomic.AtomicReferenceArray;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class k extends Q5.r {

    /* renamed from: e, reason: collision with root package name */
    public final c f4336e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f4337f;

    public k(long r12, k r32, c r42, int r52) {
        super(r12, r32, r52);
        this.f4336e = r42;
        this.f4337f = new AtomicReferenceArray(e.f4314b * 2);
    }

    @Override // Q5.r
    public final int g() {
        return e.f4314b;
    }

    @Override // Q5.r
    public final void h(int r52, InterfaceC1696j r6) {
        int r62 = e.f4314b;
        if (r52 < r62) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L8;
        r52 = r52 - r62;
    L8:
        this.f4337f.get(r52 * 2);
    L9:
        Object r63 = l(r52);
        boolean r12 = r63 instanceof N0;
        c r22 = this.f4336e;
        if (r12 == true) goto L39;
        if ((r63 instanceof v) == true) goto L39;
        if (r63 == e.j) goto L35;
        if (r63 == e.f4321k) goto L35;
        if (r63 == e.g) goto L9;
        if (r63 == e.f4318f) goto L9;
        if (r63 != e.f4320i) goto L27;
        return;
    L27:
        if (r63 != e.f4316d) goto L30;
        return;
    L30:
        if (r63 != e.f4322l) goto L33;
        return;
    L33:
        throw new IllegalStateException(("unexpected state: " + r63).toString());
    L35:
        n(r52, null);
        if (r02 == false) goto L61;
        kotlin.jvm.internal.l.d(r22);
        return;
    L61:
        return;
    L39:
        if (r02 == false) goto L41;
        y r13 = e.j;
    L43:
        if (k(r52, r63, r13) == false) goto L9;
        n(r52, null);
        m(r52, !r02);
        if (r02 == false) goto L62;
        kotlin.jvm.internal.l.d(r22);
        return;
    L62:
        return;
    L41:
        r13 = e.f4321k;
        goto L43
    L5:
        r02 = false;
        goto L6
    }

    public final boolean k(int r42, Object r52, Object r6) {
        AtomicReferenceArray r02 = this.f4337f;
        int r43 = (r42 * 2) + 1;
    L4:
        if (r02.compareAndSet(r43, r52, r6) == true) goto L13;
        if (r02.get(r43) == r52) goto L4;
        return false;
    L13:
        return true;
    }

    public final Object l(int r22) {
        return this.f4337f.get((r22 * 2) + 1);
    }

    public final void m(int r52, boolean r6) {
        if (r6 == false) goto L4;
        c r62 = this.f4336e;
        kotlin.jvm.internal.l.d(r62);
        r62.E((this.f5997c * e.f4314b) + r52);
    L4:
        i();
    }

    public final void n(int r22, Object r32) {
        this.f4337f.set(r22 * 2, r32);
    }

    public final void o(int r22, y r32) {
        this.f4337f.set((r22 * 2) + 1, r32);
    }
}
