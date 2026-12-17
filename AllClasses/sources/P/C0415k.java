package P;

import S.C0488p;
import S.C0501x;
import c1.C0784b;
import e0.C1003n;
import o5.C1514n;

/* renamed from: P.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0415k extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5211a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.X f5212b;

    public /* synthetic */ C0415k(S.X r12, int r22) {
        this.f5211a = r22;
        this.f5212b = r12;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r10, Object r11) {
        C1514n r12 = C1514n.f14137a;
        S.X r22 = this.f5212b;
        switch(this.f5211a) {
            case 0: goto L28;
            case 1: goto L20;
            case 2: goto L12;
            default: goto L4;
        };
    L4:
        C0488p r102 = (C0488p) r10;
        if ((((Number) r11).intValue() & 3) == 2) goto L7;
    L10:
        C0501x r112 = c1.j.f9771a;
        ((B5.e) r22.getValue()).invoke(r102, 0);
    L11:
        return r12;
    L7:
        if (r102.z() == false) goto L10;
        r102.N();
        goto L11
    L12:
        C0488p r103 = (C0488p) r10;
        if ((((Number) r11).intValue() & 3) == 2) goto L15;
    L18:
        v0.c.d(K0.k.a(C1003n.f11167a, false, C0784b.f9741b), a0.f.b(-533674951, new C0415k(r22, 1), r103), r103, 48);
    L19:
        return r12;
    L15:
        if (r103.z() == false) goto L18;
        r103.N();
        goto L19
    L20:
        C0488p r104 = (C0488p) r10;
        if ((((Number) r11).intValue() & 3) == 2) goto L23;
    L26:
        ((B5.e) r22.getValue()).invoke(r104, 0);
    L27:
        return r12;
    L23:
        if (r104.z() == false) goto L26;
        r104.N();
        goto L27
    L28:
        Y0.i r105 = (Y0.i) r10;
        Y0.i r113 = (Y0.i) r11;
        float r02 = AbstractC0406f0.f5113a;
        int r03 = r113.f7355a;
        float r52 = 1.0f;
        if (r03 < r105.f7357c) goto L31;
    L30:
        float r04 = 0.0f;
    L38:
        int r42 = r113.f7356b;
        if (r42 < r105.f7358d) goto L41;
    L40:
        r52 = 0.0f;
    L48:
        r22.setValue(new l0.W((Float.floatToRawIntBits(r04) << 32) | (Float.floatToRawIntBits(r52) & 4294967295L)));
        return r12;
    L41:
        int r8 = r113.f7358d;
        int r106 = r105.f7356b;
        if (r8 <= r106) goto L48;
        if (r113.a() == 0) goto L40;
        int r107 = Math.max(r106, r42);
        r52 = (((Math.min(r7, r8) + r107) / 2) - r42) / r113.a();
        goto L48
    L31:
        int r43 = r113.f7357c;
        int r7 = r105.f7355a;
        if (r43 > r7) goto L35;
        r04 = 1.0f;
        goto L38
    L35:
        if ((r43 - r03) == 0) goto L30;
        int r72 = Math.max(r7, r03);
        r04 = (((Math.min(r105.f7357c, r43) + r72) / 2) - r03) / (r43 - r113.f7355a);
        goto L38
    }
}
