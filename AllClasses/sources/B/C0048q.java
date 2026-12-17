package B;

import S.C0464d;
import S.C0488p;
import o5.C1514n;

/* renamed from: B.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0048q extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f364a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C.A f365b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f366c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f367d;

    public C0048q(int r22, C.A r32, Object r42) {
        this.f364a = 0;
        this.f365b = r32;
        this.f366c = r22;
        this.f367d = r42;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        switch(this.f364a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((Number) r52).intValue();
        int r53 = C0464d.W(1);
        Object r02 = this.f367d;
        C.A r12 = this.f365b;
        int r22 = this.f366c;
        r12.a(r22, r02, (C0488p) r42, r53);
        return C1514n.f14137a;
    L6:
        C0488p r43 = (C0488p) r42;
        if ((((Number) r52).intValue() & 3) == 2) goto L9;
    L12:
        C.A r54 = this.f365b;
        Object r03 = this.f367d;
        r54.a(this.f366c, r03, r43, 0);
    L14:
        return C1514n.f14137a;
    L9:
        if (r43.z() == false) goto L12;
        r43.N();
        goto L14
    }

    public C0048q(C.A r12, int r22, Object r32, int r42) {
        this.f364a = 1;
        this.f365b = r12;
        this.f366c = r22;
        this.f367d = r32;
        super(2);
    }
}
