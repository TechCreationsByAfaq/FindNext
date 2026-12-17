package x;

import u.InterfaceC1759l;

/* renamed from: x.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1869b implements InterfaceC1873d {
    @Override // x.InterfaceC1873d
    public final float a(float r32, float r42, float r52) {
        InterfaceC1873d.f16527a.getClass();
        float r43 = r42 + r32;
        if (r32 < 0.0f) goto L8;
        if (r43 > r52) goto L8;
    L17:
        return 0.0f;
    L8:
        if (r32 < 0.0f) goto L10;
    L12:
        float r44 = r43 - r52;
        if (Math.abs(r32) >= Math.abs(r44)) goto L16;
        return r32;
    L16:
        return r44;
    L10:
        if (r43 <= r52) goto L12;
        goto L12
    }

    @Override // x.InterfaceC1873d
    public final InterfaceC1759l b() {
        InterfaceC1873d.f16527a.getClass();
        return C1871c.f16521b;
    }
}
