package C;

import d4.AbstractC0984a;
import u.InterfaceC1759l;
import x.InterfaceC1873d;

/* renamed from: C.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0115q implements InterfaceC1873d {

    /* renamed from: b, reason: collision with root package name */
    public final C0102d f847b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1873d f848c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1759l f849d;

    public C0115q(C0102d r12, InterfaceC1873d r22) {
        this.f847b = r12;
        this.f848c = r22;
        this.f849d = r22.b();
    }

    @Override // x.InterfaceC1873d
    public final float a(float r42, float r52, float r6) {
        float r43 = this.f848c.a(r42, r52, r6);
        C0102d r12 = this.f847b;
        if (r43 != 0.0f) goto L11;
        int r44 = r12.f756e;
        if (r44 == 0) goto L27;
        float r45 = r44 * (-1.0f);
        if (((Boolean) r12.f750F.getValue()).booleanValue() == false) goto L22;
        r45 = r45 + r12.n();
    L22:
        return AbstractC0984a.v(r45, -r6, r6);
    L27:
        return 0.0f;
    L11:
        float r62 = r12.f756e * (-1);
    L13:
        if (r43 <= 0.0f) goto L17;
        if (r62 >= r43) goto L17;
        r62 = r62 + r12.n();
    L17:
        float r53 = r62;
    L18:
        if (r43 >= 0.0f) goto L28;
        if (r53 <= r43) goto L29;
        r53 = r53 - r12.n();
        goto L18
    L29:
        return r53;
    L28:
        return r53;
    }

    @Override // x.InterfaceC1873d
    public final InterfaceC1759l b() {
        return this.f849d;
    }
}
