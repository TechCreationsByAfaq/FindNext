package e5;

import B3.RunnableC0078c;

/* loaded from: classes.dex */
public final class J1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11312a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L1 f11313b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g2 f11314c;

    public /* synthetic */ J1(g2 r12, L1 r22, int r32) {
        this.f11312a = r32;
        this.f11314c = r12;
        this.f11313b = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g2 r02 = this.f11314c;
        switch(this.f11312a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        G0 r03 = (G0) r02.f11681c;
        c5.U r12 = G0.f11251E;
        r03.r(this.f11313b);
        return;
    L6:
        ((G0) r02.f11681c).f11260b.execute(new RunnableC0078c(this, 18));
    }
}
