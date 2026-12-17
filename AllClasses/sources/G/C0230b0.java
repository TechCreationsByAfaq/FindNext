package G;

import o5.C1514n;

/* renamed from: G.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0230b0 extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2422a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f2423b;

    public /* synthetic */ C0230b0(f0 r12, int r22) {
        this.f2422a = r22;
        this.f2423b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f2422a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        this.f2423b.onCancel();
        return C1514n.f14137a;
    L6:
        this.f2423b.onStop();
        return C1514n.f14137a;
    }
}
