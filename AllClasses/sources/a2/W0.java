package a2;

import A.AbstractC0005b;
import S.C0488p;
import e0.C1003n;
import o5.C1514n;
import r0.C1628f;

/* loaded from: classes.dex */
public final class W0 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8089a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1628f f8090b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8091c;

    public /* synthetic */ W0(C1628f r12, String r22, int r32) {
        this.f8089a = r32;
        this.f8090b = r12;
        this.f8091c = r22;
    }

    @Override // B5.f
    public final Object invoke(Object r26, Object r27, Object r28) {
        switch(this.f8089a) {
            case 0: goto L16;
            default: goto L4;
        };
    L4:
        C0488p r12 = (C0488p) r27;
        int r22 = ((Number) r28).intValue();
        kotlin.jvm.internal.l.g((A.o0) r26, "$this$Button");
        if ((r22 & 17) == 16) goto L7;
    L10:
        r12.T(-1611255856);
        C1628f r23 = this.f8090b;
        if (r23 == null) goto L13;
        C1003n r10 = C1003n.f11167a;
        P.Z.a(r23, null, androidx.compose.foundation.layout.c.i(r10, 21), 0, r12, 432, 8);
        AbstractC0005b.b(r12, androidx.compose.foundation.layout.c.m(r10, 5));
    L13:
        r12.p(false);
        long r6 = K2.h.B(14);
        long r232 = K2.h.B(17);
        P.r1.b(this.f8091c, null, 0, r6, R0.k.f6247e, 0, new X0.i(3), r232, 0, false, 0, 0, null, r12, 199680, 6, 129494);
    L15:
        return C1514n.f14137a;
    L7:
        if (r12.z() == false) goto L10;
        r12.N();
        goto L15
    L16:
        C0488p r15 = (C0488p) r27;
        int r24 = ((Number) r28).intValue();
        kotlin.jvm.internal.l.g((A.o0) r26, "$this$Button");
        if ((r24 & 17) == 16) goto L19;
    L22:
        r15.T(-1905807752);
        C1628f r25 = this.f8090b;
        if (r25 == null) goto L25;
        C1003n r13 = C1003n.f11167a;
        P.Z.a(r25, null, androidx.compose.foundation.layout.c.i(r13, 18), 0, r15, 432, 8);
        AbstractC0005b.b(r15, androidx.compose.foundation.layout.c.m(r13, 9));
    L25:
        r15.p(false);
        P.r1.b(this.f8091c, null, 0, 0, R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r15, 196608, 0, 131038);
    L27:
        return C1514n.f14137a;
    L19:
        if (r15.z() == false) goto L22;
        r15.N();
        goto L27
    }
}
