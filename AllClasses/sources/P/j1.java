package P;

import S.C0464d;
import S.C0479k0;
import S.C0488p;
import S.C0501x;
import androidx.compose.foundation.BorderModifierNodeElement;
import d4.AbstractC0984a;
import e0.C1003n;
import e0.InterfaceC1006q;
import l0.C1292u;
import v.C1815v;

/* loaded from: classes.dex */
public abstract class j1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0501x f5210a = null;

    static {
        f5210a = new C0501x(H.f4880p);
    }

    public static final void a(InterfaceC1006q r14, l0.S r15, long r16, long r18, float r20, float r21, C1815v r22, a0.a r23, C0488p r24, int r25, int r26) {
        if ((r26 & 1) == 0) goto L5;
        InterfaceC1006q r52 = C1003n.f11167a;
    L7:
        if ((r26 & 8) == 0) goto L9;
        long r32 = I.b(r16, r24);
    L11:
        if ((r26 & 16) == 0) goto L13;
        float r6 = 0;
    L15:
        if ((r26 & 32) == 0) goto L17;
        float r11 = 0;
    L19:
        if ((r26 & 64) == 0) goto L21;
        C1815v r10 = null;
    L22:
        C0501x r9 = f5210a;
        float r12 = ((Y0.e) r24.k(r9)).f7350a + r6;
        C0464d.b(new C0479k0[]{M.f4922a.a(new C1292u(r32)), r9.a(new Y0.e(r12))}, a0.f.b(-70914509, new g1(r52, r15, r16, r12, r10, r11, r23), r24), r24, 56);
        return;
    L21:
        r10 = r22;
        goto L22
    L17:
        r11 = r21;
        goto L19
    L13:
        r6 = r20;
        goto L15
    L9:
        r32 = r18;
        goto L11
    L5:
        r52 = r14;
        goto L7
    }

    public static final void b(B5.a r17, InterfaceC1006q r18, boolean r19, l0.S r20, long r21, long r23, float r25, C1815v r26, z.j r27, a0.a r28, C0488p r29, int r30, int r31) {
        if ((r31 & 4) == 0) goto L5;
        boolean r13 = true;
    L7:
        if ((r31 & 32) == 0) goto L9;
        long r42 = I.b(r21, r29);
    L10:
        float r6 = 0;
        if ((r31 & 128) == 0) goto L13;
        float r15 = 0;
    L15:
        if ((r31 & 256) == 0) goto L17;
        C1815v r11 = null;
    L19:
        if ((r31 & 512) == 0) goto L21;
        z.j r12 = null;
    L22:
        C0501x r14 = f5210a;
        float r10 = ((Y0.e) r29.k(r14)).f7350a + r6;
        C0464d.b(new C0479k0[]{M.f4922a.a(new C1292u(r42)), r14.a(new Y0.e(r10))}, a0.f.b(1279702876, new h1(r18, r20, r21, r10, r11, r12, r13, r17, r15, r28), r29), r29, 56);
        return;
    L21:
        r12 = r27;
        goto L22
    L17:
        r11 = r26;
        goto L19
    L13:
        r15 = r25;
        goto L15
    L9:
        r42 = r23;
        goto L10
    L5:
        r13 = r19;
        goto L7
    }

    public static final InterfaceC1006q c(InterfaceC1006q r10, l0.S r11, long r12, C1815v r14, float r15) {
        InterfaceC1006q r9 = C1003n.f11167a;
        if (r15 <= 0.0f) goto L5;
        InterfaceC1006q r152 = androidx.compose.ui.graphics.a.b(r9, 0.0f, 0.0f, 0.0f, r15, r11, false, 124895);
    L6:
        InterfaceC1006q r102 = r10.e(r152);
        if (r14 == null) goto L10;
        l0.U r153 = r14.f16093b;
        r9 = new BorderModifierNodeElement(r14.f16092a, r153, r11);
    L10:
        return AbstractC0984a.n(androidx.compose.foundation.a.b(r102.e(r9), r12, r11), r11);
    L5:
        r152 = r9;
        goto L6
    }

    public static final long d(long r32, float r52, C0488p r6) {
        G r02 = (G) r6.k(I.f4895a);
        boolean r62 = ((Boolean) r6.k(I.f4896b)).booleanValue();
        if (C1292u.c(r32, r02.f4857p) == false) goto L10;
        if (r62 == false) goto L11;
        boolean r33 = Y0.e.a(r52, 0);
        long r12 = r02.f4857p;
        if (r33 == false) goto L9;
        return r12;
    L9:
        return l0.M.l(C1292u.b(((((float) Math.log(r52 + 1)) * 4.5f) + 2.0f) / 100.0f, r02.f4861t), r12);
    L11:
        return r32;
    L10:
        return r32;
    }
}
