package L5;

import p5.C1543i;

/* renamed from: L5.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0284a0 extends AbstractC0321z {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f3580d = 0;

    /* renamed from: a, reason: collision with root package name */
    public long f3581a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3582b;

    /* renamed from: c, reason: collision with root package name */
    public C1543i f3583c;

    public final void e(boolean r52) {
        long r02 = this.f3581a;
        if (r52 == false) goto L5;
        long r22 = 4294967296L;
    L6:
        long r03 = r02 - r22;
        this.f3581a = r03;
        if (r03 <= 0) goto L10;
        return;
    L10:
        if (this.f3582b == false) goto L13;
        shutdown();
        return;
    L13:
        return;
    L5:
        r22 = 1;
        goto L6
    }

    public final void f(N r22) {
        C1543i r02 = this.f3583c;
        if (r02 != null) goto L5;
        r02 = new C1543i();
        this.f3583c = r02;
    L5:
        r02.addLast(r22);
    }

    @Override // L5.AbstractC0321z
    public final AbstractC0321z limitedParallelism(int r12, String r22) {
        Q5.a.a(r12);
        if (r22 == null) goto L6;
        return new Q5.n(this, r22);
    L6:
        return this;
    }

    public abstract Thread m();

    public final void n(boolean r52) {
        long r02 = this.f3581a;
        if (r52 == false) goto L5;
        long r22 = 4294967296L;
    L6:
        this.f3581a = r22 + r02;
        if (r52 == true) goto L10;
        this.f3582b = true;
        return;
    L10:
        return;
    L5:
        r22 = 1;
        goto L6
    }

    public final boolean o() {
        if (this.f3581a < 4294967296L) goto L5;
        return true;
    L5:
        return false;
    }

    public abstract long p();

    public final boolean q() {
        C1543i r02 = this.f3583c;
        if (r02 != null) goto L6;
        return false;
    L6:
        if (r02.isEmpty() == false) goto L8;
        Object r03 = null;
    L9:
        N r04 = (N) r03;
        if (r04 != null) goto L12;
        return false;
    L12:
        r04.run();
        return true;
    L8:
        r03 = r02.removeFirst();
        goto L9
    }

    public void r(long r22, X r42) {
        G.f3549m.w(r22, r42);
    }

    public abstract void shutdown();
}
