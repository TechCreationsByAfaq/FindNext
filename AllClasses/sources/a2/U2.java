package a2;

import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class U2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f8070a;

    public U2(boolean r12) {
        this.f8070a = r12;
    }

    @Override // B5.f
    public final Object invoke(Object r24, Object r25, Object r26) {
        C0488p r18 = (C0488p) r25;
        int r12 = ((Number) r26).intValue();
        kotlin.jvm.internal.l.g((A.o0) r24, "$this$Button");
        if ((r12 & 17) != 16) goto L9;
        if (r18.z() == false) goto L9;
        r18.N();
    L15:
        return C1514n.f14137a;
    L9:
        if (this.f8070a == false) goto L12;
        String r22 = "Save profile";
    L11:
        String r52 = r22;
        P.r1.b(r52, null, 0, K2.h.B(16), R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r18, 199680, 0, 131030);
        goto L15
    L12:
        r22 = "Create profile";
        goto L11
    }
}
