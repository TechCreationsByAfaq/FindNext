package K0;

import o5.C1514n;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3370a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3371b;

    public /* synthetic */ l(String r12, int r22) {
        this.f3370a = r22;
        this.f3371b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r6) {
        C1514n r12 = C1514n.f14137a;
        String r22 = this.f3371b;
        switch(this.f3370a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        j r62 = (j) r6;
        t.d(r62, r22);
        t.e(r62, 5);
        return r12;
    L6:
        j r63 = (j) r6;
        t.d(r63, r22);
        t.e(r63, 5);
        return r12;
    L8:
        I5.j[] r02 = t.f3427a;
        u r03 = r.f3405d;
        I5.j r32 = t.f3427a[2];
        r03.a((j) r6, r22);
        return r12;
    L10:
        t.d((j) r6, r22);
        return r12;
    }
}
