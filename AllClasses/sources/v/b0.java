package v;

import B0.InterfaceC0066p;
import k0.C1243c;
import o5.C1514n;

/* loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15966a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f15967b;

    public /* synthetic */ b0(d0 r12, int r22) {
        this.f15966a = r22;
        this.f15967b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f15966a) {
            case 0: goto L8;
            case 1: goto L7;
            default: goto L4;
        };
    L4:
        this.f15967b.w0();
        return C1514n.f14137a;
    L8:
        InterfaceC0066p r02 = (InterfaceC0066p) this.f15967b.f15991y.getValue();
        if (r02 == null) goto L11;
        long r03 = r02.P(0);
    L13:
        return new C1243c(r03);
    L11:
        r03 = 9205357640488583168L;
        goto L13
    L7:
        return new C1243c(this.f15967b.f15982A);
    }
}
