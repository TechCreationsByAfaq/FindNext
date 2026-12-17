package L5;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: L5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0287c extends AbstractC0308m0 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3585m = null;
    private volatile /* synthetic */ Object _disposer$volatile;

    /* renamed from: e, reason: collision with root package name */
    public final C0309n f3586e;

    /* renamed from: f, reason: collision with root package name */
    public S f3587f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0291e f3588l;

    static {
        f3585m = AtomicReferenceFieldUpdater.newUpdater(C0287c.class, Object.class, "_disposer$volatile");
    }

    public C0287c(C0291e r12, C0309n r22) {
        this.f3588l = r12;
        this.f3586e = r22;
    }

    @Override // L5.AbstractC0308m0
    public final boolean j() {
        return false;
    }

    @Override // L5.AbstractC0308m0
    public final void k(Throwable r6) {
        C0309n r02 = this.f3586e;
        if (r6 == null) goto L9;
        r02.getClass();
        C.y r62 = r02.E(new C0318w(r6, false), null);
        if (r62 == null) goto L17;
        r02.o(r62);
        C0289d r63 = (C0289d) f3585m.get(this);
        if (r63 == null) goto L18;
        r63.b();
        return;
    L18:
        return;
    L17:
        return;
    L9:
        AtomicIntegerFieldUpdater r64 = C0291e.f3591b;
        C0291e r12 = this.f3588l;
        if (r64.decrementAndGet(r12) != 0) goto L20;
        I[] r13 = r12.f3592a;
        ArrayList r65 = new ArrayList(r13.length);
        int r22 = r13.length;
        int r32 = 0;
    L12:
        if (r32 >= r22) goto L14;
        r65.add(r13[r32].getCompleted());
        r32 = r32 + 1;
        goto L12
    L14:
        r02.resumeWith(r65);
        return;
    }
}
