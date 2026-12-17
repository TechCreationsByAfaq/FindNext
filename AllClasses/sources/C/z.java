package C;

import B.C0039h;
import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f878a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f879b;

    public z(A r12, int r22) {
        this.f878a = r12;
        this.f879b = r22;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        C0488p r43 = (C0488p) r42;
        if ((((Number) r52).intValue() & 3) == 2) goto L5;
    L8:
        B.K r53 = this.f878a.f684b.f875a;
        int r02 = this.f879b;
        C0039h r54 = r53.e(r02);
        int r03 = r02 - r54.f341a;
        I.v r55 = r54.f343c;
        F r12 = F.f720a;
        Integer r04 = Integer.valueOf(r03);
        ((B5.g) r55.f2903c).a(r12, r04, r43, 0);
    L10:
        return C1514n.f14137a;
    L5:
        if (r43.z() == false) goto L8;
        r43.N();
        goto L10
    }
}
