package j0;

import o5.C1514n;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12663a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f12664b;

    public /* synthetic */ s(r r12, int r22) {
        this.f12663a = r22;
        this.f12664b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f12663a) {
            case 0: goto L9;
            default: goto L4;
        };
    L4:
        r r02 = this.f12664b;
        if (r02.f11168a.f11180r == false) goto L8;
        AbstractC1215d.A(r02);
    L8:
        return C1514n.f14137a;
    L9:
        this.f12664b.u0();
        return C1514n.f14137a;
    }
}
