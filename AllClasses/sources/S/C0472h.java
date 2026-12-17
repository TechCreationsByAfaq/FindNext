package S;

import o5.C1514n;

/* renamed from: S.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0472h extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public static final C0472h f6441b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0472h f6442c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6443a;

    static {
        f6441b = new C0472h(2, 0);
        f6442c = new C0472h(2, 1);
    }

    public /* synthetic */ C0472h(int r12, int r22) {
        this.f6443a = r22;
        super(r12);
    }

    @Override // B5.e
    public final Object invoke(Object r22, Object r32) {
        switch(this.f6443a) {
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
