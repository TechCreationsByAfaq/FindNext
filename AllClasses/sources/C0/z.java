package c0;

import S.C0466e;

/* loaded from: classes.dex */
public abstract class z implements y {

    /* renamed from: a, reason: collision with root package name */
    public final C0466e f9738a;

    public z() {
        this.f9738a = new C0466e(0);
    }

    public final boolean b(int r22) {
        if ((r22 & this.f9738a.get()) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void d(int r42) {
    L2:
        C0466e r02 = this.f9738a;
        int r12 = r02.get();
        if ((r12 & r42) != 0) goto L4;
        if (r02.compareAndSet(r12, r12 | r42) == false) goto L2;
        return;
    }

    @Override // c0.y
    public /* synthetic */ AbstractC0771A e(AbstractC0771A r12, AbstractC0771A r22, AbstractC0771A r32) {
        return null;
    }
}
