package P;

import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class P0 extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4939a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T0 f4940b;

    public P0(T0 r22, int r32) {
        this.f4939a = r32;
        switch(r32) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        a0.a r33 = L.f4916a;
        this.f4940b = r22;
        super(2);
        return;
    L6:
        this.f4940b = r22;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r24, Object r25) {
        switch(this.f4939a) {
            case 0: goto L13;
            default: goto L4;
        };
    L4:
        C0488p r19 = (C0488p) r24;
        if ((((Number) r25).intValue() & 3) == 2) goto L7;
    L10:
        this.f4940b.f4959a.getClass();
        r1.b("Location link copied", null, 0, 0, null, 0, null, 0, 0, false, 0, 0, null, r19, 0, 0, 131070);
    L12:
        return C1514n.f14137a;
    L7:
        if (r19.z() == false) goto L10;
        r19.N();
        goto L12
    L13:
        C0488p r12 = (C0488p) r24;
        if ((((Number) r25).intValue() & 3) == 2) goto L16;
    L19:
        T0 r22 = this.f4940b;
        kotlin.jvm.internal.l.d(r22);
        L.f4916a.invoke(r22, r12, 0);
    L21:
        return C1514n.f14137a;
    L16:
        if (r12.z() == false) goto L19;
        r12.N();
        goto L21
    }
}
