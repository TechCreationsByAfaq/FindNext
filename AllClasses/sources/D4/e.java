package D4;

import o5.C1514n;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1601a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f1602b;

    public /* synthetic */ e(t r12, int r22) {
        this.f1601a = r22;
        this.f1602b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f1601a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        this.f1602b.f1684b.cancel();
        return C1514n.f14137a;
    L6:
        this.f1602b.f1684b.start();
        return C1514n.f14137a;
    L8:
        t r02 = this.f1602b;
        r02.f1684b.cancel();
        r02.f1684b.removeAllListeners();
        return C1514n.f14137a;
    }
}
