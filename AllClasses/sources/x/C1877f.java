package x;

import u.AbstractC1751d;
import u.C1768v;
import u.InterfaceC1759l;

/* renamed from: x.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1877f implements InterfaceC1873d {

    /* renamed from: b, reason: collision with root package name */
    public final u.l0 f16537b;

    public C1877f() {
        this.f16537b = AbstractC1751d.o(125, 2, new C1768v(0.25f, 0.1f, 0.25f));
    }

    @Override // x.InterfaceC1873d
    public final float a(float r42, float r52, float r6) {
        float r53 = Math.abs((r52 + r42) - r42);
        if (r53 > r6) goto L5;
        boolean r02 = true;
    L6:
        float r12 = (0.3f * r6) - (0.0f * r53);
        float r22 = r6 - r12;
        if (r02 == false) goto L12;
        if (r22 >= r53) goto L12;
        r12 = r6 - r53;
    L12:
        return r42 - r12;
    L5:
        r02 = false;
        goto L6
    }

    @Override // x.InterfaceC1873d
    public final InterfaceC1759l b() {
        return this.f16537b;
    }
}
