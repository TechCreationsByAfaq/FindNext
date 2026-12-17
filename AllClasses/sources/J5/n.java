package J5;

import S.C0464d;
import S.Q;
import a2.P1;
import d.C0966h;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class n implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3151a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3152b;

    public /* synthetic */ n(Object r12, int r22) {
        this.f3151a = r22;
        this.f3152b = r12;
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f3151a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L4;
        };
    L4:
        C0966h r12 = (C0966h) this.f3152b;
        r12.a(new String[]{"image/*"});
        return C1514n.f14137a;
    L7:
        return C0464d.M(v0.c.W((P1) this.f3152b), Q.f6396f);
    L9:
        return this.f3152b;
    }
}
