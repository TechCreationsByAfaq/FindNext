package androidx.compose.ui.draw;

import B0.J;
import B5.c;
import e0.C0991b;
import e0.InterfaceC0993d;
import e0.InterfaceC1006q;
import l0.C1284l;
import q0.AbstractC1568b;

/* loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC1006q a(InterfaceC1006q r12, c r22) {
        return r12.e(new DrawBehindElement(r22));
    }

    public static final InterfaceC1006q b(InterfaceC1006q r12, c r22) {
        return r12.e(new DrawWithCacheElement(r22));
    }

    public static final InterfaceC1006q c(InterfaceC1006q r12, c r22) {
        return r12.e(new DrawWithContentElement(r22));
    }

    public static InterfaceC1006q d(InterfaceC1006q r6, AbstractC1568b r7, InterfaceC0993d r8, J r9, float r10, C1284l r11, int r12) {
        if ((r12 & 4) == 0) goto L5;
        r8 = C0991b.f11144e;
    L5:
        InterfaceC0993d r22 = r8;
        if ((r12 & 16) == 0) goto L9;
        r10 = 1.0f;
    L9:
        return r6.e(new PainterElement(r7, r22, r9, r10, r11));
    }
}
