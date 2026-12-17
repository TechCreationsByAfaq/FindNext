package a2;

import S.C0461b0;
import o5.C1514n;

/* renamed from: a2.c1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0564c1 implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8210a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0461b0 f8211b;

    public /* synthetic */ C0564c1(C0461b0 r12, int r22) {
        this.f8210a = r22;
        this.f8211b = r12;
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f8210a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        C0461b0 r02 = this.f8211b;
        r02.g(r02.f() + 1);
        return C1514n.f14137a;
    L6:
        C0461b0 r03 = this.f8211b;
        r03.g(r03.f() + 1);
        return C1514n.f14137a;
    }
}
