package K;

import k0.C1243c;
import o5.C1514n;
import u.C1760m;

/* loaded from: classes.dex */
public final class C extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3164a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1760m f3165b;

    public /* synthetic */ C(C1760m r12, int r22) {
        this.f3164a = r22;
        this.f3165b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f3164a) {
            case 0: goto L9;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        this.f3165b.f15794f = false;
        return C1514n.f14137a;
    L6:
        this.f3165b.f15794f = false;
        return C1514n.f14137a;
    L9:
        return new C1243c(((C1243c) this.f3165b.f15790b.getValue()).f12873a);
    }
}
