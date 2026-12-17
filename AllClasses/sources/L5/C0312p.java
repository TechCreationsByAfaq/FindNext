package L5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.C1514n;

/* renamed from: L5.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0312p extends AbstractC0308m0 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3627e;

    /* renamed from: f, reason: collision with root package name */
    public final C0309n f3628f;

    public /* synthetic */ C0312p(C0309n r12, int r22) {
        this.f3627e = r22;
        this.f3628f = r12;
    }

    @Override // L5.AbstractC0308m0
    public final boolean j() {
        switch(this.f3627e) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        return true;
    }

    @Override // L5.AbstractC0308m0
    public final void k(Throwable r7) {
        switch(this.f3627e) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        C1514n r72 = C1514n.f14137a;
        this.f3628f.resumeWith(r72);
        return;
    L6:
        v0 r73 = i();
        C0309n r02 = this.f3628f;
        Throwable r74 = r02.q(r73);
        if (r02.x() == false) goto L23;
        Q5.f r12 = (Q5.f) r02.f3619d;
    L10:
        AtomicReferenceFieldUpdater r22 = Q5.f.f5966m;
        Object r32 = r22.get(r12);
        C.y r42 = Q5.a.f5957c;
        if (kotlin.jvm.internal.l.c(r32, r42) == true) goto L13;
        if ((r32 instanceof Throwable) == true) goto L42;
    L22:
        if (r22.compareAndSet(r12, r32, null) == true) goto L23;
        if (r22.get(r12) == r32) goto L22;
    L42:
        return;
    L13:
        if (r22.compareAndSet(r12, r42, r74) == true) goto L41;
        if (r22.get(r12) == r42) goto L13;
    L41:
        return;
    L23:
        r02.f(r74);
        if (r02.x() == true) goto L40;
        r02.n();
        return;
    }
}
