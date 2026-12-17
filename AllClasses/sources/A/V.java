package A;

import e0.AbstractC1005p;
import e0.C0996g;

/* loaded from: classes.dex */
public final class V extends AbstractC1005p implements D0.m0 {

    /* renamed from: s, reason: collision with root package name */
    public C0996g f77s;

    @Override // D0.m0
    public final Object Z(Object r32) {
        if ((r32 instanceof k0) == false) goto L5;
        k0 r33 = (k0) r32;
    L6:
        if (r33 != null) goto L8;
        r33 = new k0();
    L8:
        r33.f153c = new C0030y(this.f77s);
        return r33;
    L5:
        r33 = null;
        goto L6
    }
}
