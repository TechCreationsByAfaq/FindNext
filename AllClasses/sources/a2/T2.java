package a2;

import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class T2 implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8059a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8060b;

    public /* synthetic */ T2(String r12, int r22) {
        this.f8059a = r22;
        this.f8060b = r12;
    }

    @Override // B5.e
    public final Object invoke(Object r24, Object r25) {
        switch(this.f8059a) {
            case 0: goto L13;
            default: goto L4;
        };
    L4:
        C0488p r19 = (C0488p) r24;
        if ((((Number) r25).intValue() & 3) == 2) goto L7;
    L10:
        P.r1.b(this.f8060b, null, 0, 0, null, 0, null, 0, 0, false, 0, 0, null, r19, 0, 0, 131070);
    L12:
        return C1514n.f14137a;
    L7:
        if (r19.z() == false) goto L10;
        r19.N();
        goto L12
    L13:
        C0488p r192 = (C0488p) r24;
        if ((((Number) r25).intValue() & 3) == 2) goto L16;
    L19:
        P.r1.b(this.f8060b, null, 0, 0, null, 0, null, 0, 0, false, 0, 0, null, r192, 0, 0, 131070);
    L21:
        return C1514n.f14137a;
    L16:
        if (r192.z() == false) goto L19;
        r192.N();
        goto L21
    }
}
