package A;

import e0.AbstractC1005p;

/* renamed from: A.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0008c0 extends AbstractC1005p implements D0.m0 {

    /* renamed from: s, reason: collision with root package name */
    public float f111s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f112t;

    @Override // D0.m0
    public final Object Z(Object r22) {
        if ((r22 instanceof k0) == false) goto L5;
        k0 r23 = (k0) r22;
    L6:
        if (r23 != null) goto L8;
        r23 = new k0();
    L8:
        r23.f151a = this.f111s;
        r23.f152b = this.f112t;
        return r23;
    L5:
        r23 = null;
        goto L6
    }
}
