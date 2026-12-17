package P;

import S.C0488p;
import o5.C1514n;

/* renamed from: P.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0401d extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5067a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0.a f5068b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0.a f5069c;

    public /* synthetic */ C0401d(a0.a r12, a0.a r22, int r32) {
        this.f5067a = r32;
        this.f5068b = r12;
        this.f5069c = r22;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r7, Object r8) {
        C1514n r02 = C1514n.f14137a;
        int r12 = 0;
        a0.a r22 = this.f5068b;
        a0.a r32 = this.f5069c;
        switch(this.f5067a) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        C0488p r72 = (C0488p) r7;
        if ((((Number) r8).intValue() & 3) == 2) goto L7;
    L10:
        float r82 = AbstractC0409h.f5132a;
        AbstractC0409h.b(a0.f.b(1887135077, new C0401d(r22, r32, r12), r72), r72, 438);
    L11:
        return r02;
    L7:
        if (r72.z() == false) goto L10;
        r72.N();
        goto L11
    L12:
        C0488p r73 = (C0488p) r7;
        if ((((Number) r8).intValue() & 3) == 2) goto L15;
    L18:
        r73.T(1497073862);
        if (r22 == null) goto L22;
        r22.invoke(r73, 0);
    L22:
        r73.p(false);
        r32.invoke(r73, 0);
    L23:
        return r02;
    L15:
        if (r73.z() == false) goto L18;
        r73.N();
        goto L23
    }
}
