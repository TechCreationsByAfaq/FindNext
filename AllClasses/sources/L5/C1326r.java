package l5;

import c5.AbstractC0818f;
import c5.AbstractC0819g;
import c5.Z;

/* renamed from: l5.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1326r extends AbstractC0818f {

    /* renamed from: a, reason: collision with root package name */
    public final C1319k f13234a;

    /* renamed from: b, reason: collision with root package name */
    public final C1326r f13235b;

    public C1326r(C1319k r12, C1326r r22) {
        this.f13234a = r12;
        this.f13235b = r22;
    }

    @Override // c5.AbstractC0818f
    public final AbstractC0819g a(Y2.b r22, Z r32) {
        C1326r r02 = this.f13235b;
        if (r02 == null) goto L7;
        return new C1324p(this, r02.a(r22, r32));
    L7:
        return new C1325q(this);
    }
}
