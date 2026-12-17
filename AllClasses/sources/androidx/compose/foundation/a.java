package androidx.compose.foundation;

import K0.g;
import e0.AbstractC0990a;
import e0.C1003n;
import e0.InterfaceC1006q;
import l0.F;
import l0.M;
import l0.S;
import v.V;
import v.a0;
import z.j;

/* loaded from: classes.dex */
public abstract class a {
    public static InterfaceC1006q a(InterfaceC1006q r7, F r8) {
        return r7.e(new BackgroundElement(0, r8, M.f12997a, 1));
    }

    public static final InterfaceC1006q b(InterfaceC1006q r7, long r8, S r10) {
        return r7.e(new BackgroundElement(r8, null, r10, 2));
    }

    public static InterfaceC1006q c(InterfaceC1006q r7, j r8, V r9, boolean r10, g r11, B5.a r12, int r13) {
        if ((r13 & 16) == 0) goto L6;
        r11 = null;
    L6:
        if ((r9 instanceof a0) == false) goto L8;
        InterfaceC1006q r92 = new ClickableElement(r8, (a0) r9, r10, null, r11, r12);
    L15:
        return r7.e(r92);
    L8:
        if (r9 != null) goto L10;
        r92 = new ClickableElement(r8, null, r10, null, r11, r12);
        goto L15
    L10:
        C1003n r132 = C1003n.f11167a;
        if (r8 == null) goto L13;
        r92 = e.a(r132, r8, r9).e(new ClickableElement(r8, null, r10, null, r11, r12));
        goto L15
    L13:
        r92 = AbstractC0990a.b(r132, new c(r9, r10, null, r11, r12));
        goto L15
    }

    public static InterfaceC1006q d(InterfaceC1006q r22, boolean r32, String r42, g r52, B5.a r6, int r7) {
        if ((r7 & 1) == 0) goto L6;
        r32 = true;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r42 = null;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r52 = null;
    L12:
        return AbstractC0990a.b(r22, new b(r32, r42, r52, r6));
    }
}
