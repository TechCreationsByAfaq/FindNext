package l0;

import k0.C1244d;
import k0.C1245e;

/* loaded from: classes.dex */
public final class J extends K {

    /* renamed from: a, reason: collision with root package name */
    public final C1245e f12995a;

    /* renamed from: b, reason: collision with root package name */
    public final C1281i f12996b;

    public J(C1245e r22) {
        this.f12995a = r22;
        if (T3.A.D(r22) == true) goto L5;
        C1281i r02 = M.h();
        f5.f.c(r02, r22);
    L6:
        this.f12996b = r02;
        return;
    L5:
        r02 = null;
        goto L6
    }

    @Override // l0.K
    public final C1244d a() {
        C1245e r12 = this.f12995a;
        float r22 = r12.f12879a;
        float r32 = r12.f12881c;
        float r42 = r12.f12882d;
        return new C1244d(r22, r12.f12880b, r32, r42);
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof J) == true) goto L8;
        return false;
    L8:
        C1245e r43 = ((J) r42).f12995a;
        if (kotlin.jvm.internal.l.c(this.f12995a, r43) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f12995a.hashCode();
    }
}
