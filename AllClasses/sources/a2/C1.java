package a2;

import S.C0461b0;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class C1 implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7701a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7702b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7703c;

    public /* synthetic */ C1(int r12, C0461b0 r22, int r32) {
        this.f7701a = r32;
        this.f7702b = r12;
        this.f7703c = r22;
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f7701a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        Integer r02 = Integer.valueOf(this.f7702b);
        ((B5.c) this.f7703c).invoke(r02);
        return C1514n.f14137a;
    L6:
        ((C0461b0) this.f7703c).g(this.f7702b);
        return C1514n.f14137a;
    L8:
        ((C0461b0) this.f7703c).g(this.f7702b);
        return C1514n.f14137a;
    L10:
        ((C0461b0) this.f7703c).g(this.f7702b);
        return C1514n.f14137a;
    }

    public /* synthetic */ C1(B5.c r22, int r32) {
        this.f7701a = 3;
        this.f7703c = r22;
        this.f7702b = r32;
    }
}
