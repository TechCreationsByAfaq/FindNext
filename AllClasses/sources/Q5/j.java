package Q5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5982a = null;
    private volatile /* synthetic */ Object _cur$volatile;

    static {
        f5982a = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "_cur$volatile");
    }

    public j() {
        this._cur$volatile = new l(8, false);
    }

    public final boolean a(Runnable r52) {
    L2:
        AtomicReferenceFieldUpdater r02 = f5982a;
        l r12 = (l) r02.get(this);
        int r22 = r12.a(r52);
        if (r22 == 0) goto L17;
        if (r22 != 1) goto L6;
        l r23 = r12.c();
    L12:
        if (r02.compareAndSet(this, r12, r23) == true) goto L2;
        if (r02.get(this) == r12) goto L12;
    L6:
        if (r22 != 2) goto L2;
        return false;
    L17:
        return true;
    }

    public final void b() {
    L2:
        AtomicReferenceFieldUpdater r02 = f5982a;
        l r12 = (l) r02.get(this);
        if (r12.b() == true) goto L4;
        l r22 = r12.c();
    L7:
        if (r02.compareAndSet(this, r12, r22) == true) goto L2;
        if (r02.get(this) == r12) goto L7;
    }

    public final int c() {
        l r02 = (l) f5982a.get(this);
        r02.getClass();
        long r03 = l.f5985f.get(r02);
        int r22 = (int) (1073741823 & r03);
        return (((int) ((r03 & 1152921503533105152L) >> 30)) - r22) & 1073741823;
    }

    public final Object d() {
    L2:
        AtomicReferenceFieldUpdater r02 = f5982a;
        l r12 = (l) r02.get(this);
        Object r22 = r12.d();
        if (r22 != l.g) goto L4;
        l r23 = r12.c();
    L7:
        if (r02.compareAndSet(this, r12, r23) == true) goto L2;
        if (r02.get(this) == r12) goto L7;
    L4:
        return r22;
    }
}
