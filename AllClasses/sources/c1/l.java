package c1;

import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public static final l f9772b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final l f9773c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9774a;

    static {
        f9772b = new l(2, 0);
        f9773c = new l(2, 1);
    }

    public /* synthetic */ l(int r12, int r22) {
        this.f9774a = r22;
        super(r12);
    }

    @Override // B5.e
    public final Object invoke(Object r22, Object r32) {
        switch(this.f9774a) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        C0488p r23 = (C0488p) r22;
        if ((((Number) r32).intValue() & 3) != 2) goto L11;
        if (r23.z() == false) goto L11;
        r23.N();
    L11:
        return C1514n.f14137a;
    L12:
        C0488p r24 = (C0488p) r22;
        if ((((Number) r32).intValue() & 3) != 2) goto L19;
        if (r24.z() == false) goto L19;
        r24.N();
    L19:
        return C1514n.f14137a;
    }
}
