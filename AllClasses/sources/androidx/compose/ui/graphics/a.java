package androidx.compose.ui.graphics;

import B5.c;
import e0.InterfaceC1006q;
import l0.D;
import l0.M;
import l0.S;
import l0.W;

/* loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC1006q a(InterfaceC1006q r12, c r22) {
        return r12.e(new BlockGraphicsLayerElement(r22));
    }

    public static InterfaceC1006q b(InterfaceC1006q r16, float r17, float r18, float r19, float r20, S r21, boolean r22, int r23) {
        if ((r23 & 1) == 0) goto L5;
        float r42 = 1.0f;
    L7:
        if ((r23 & 2) == 0) goto L9;
        float r52 = 1.0f;
    L11:
        if ((r23 & 4) == 0) goto L13;
        float r6 = 1.0f;
    L15:
        if ((r23 & 32) == 0) goto L17;
        float r7 = 0.0f;
    L18:
        long r8 = W.f13035b;
        if ((r23 & 2048) == 0) goto L21;
        S r10 = M.f12997a;
    L23:
        if ((r23 & 4096) == 0) goto L25;
        boolean r11 = false;
    L26:
        long r14 = D.f12987a;
        return r16.e(new GraphicsLayerElement(r42, r52, r6, r7, r8, r10, r11, r14, r14));
    L25:
        r11 = r22;
        goto L26
    L21:
        r10 = r21;
        goto L23
    L17:
        r7 = r20;
        goto L18
    L13:
        r6 = r19;
        goto L15
    L9:
        r52 = r18;
        goto L11
    L5:
        r42 = r17;
        goto L7
    }
}
