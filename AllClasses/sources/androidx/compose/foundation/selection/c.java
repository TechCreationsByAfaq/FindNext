package androidx.compose.foundation.selection;

import K0.g;
import S0.r;
import androidx.compose.foundation.e;
import androidx.compose.material3.MinimumInteractiveModifier;
import e0.AbstractC0990a;
import e0.C1003n;
import e0.InterfaceC1006q;
import v.V;
import v.a0;
import z.j;

/* loaded from: classes.dex */
public abstract class c {
    public static final InterfaceC1006q a(InterfaceC1006q r9, boolean r10, j r11, V r12, boolean r13, g r14, B5.a r15) {
        if ((r12 instanceof a0) == false) goto L5;
        InterfaceC1006q r7 = new SelectableElement(r10, r11, (a0) r12, r13, r14, r15);
    L12:
        return r9.e(r7);
    L5:
        if (r12 != null) goto L7;
        r7 = new SelectableElement(r10, r11, null, r13, r14, r15);
        goto L12
    L7:
        C1003n r6 = C1003n.f11167a;
        if (r11 == null) goto L10;
        r7 = e.a(r6, r11, r12).e(new SelectableElement(r10, r11, null, r13, r14, r15));
        goto L12
    L10:
        r7 = AbstractC0990a.b(r6, new b(r12, r10, r13, r14, r15));
        goto L12
    }

    public static InterfaceC1006q b(InterfaceC1006q r12, boolean r22, g r32, B5.a r42) {
        return AbstractC0990a.b(r12, new a(r22, r32, r42));
    }

    public static final InterfaceC1006q c(MinimumInteractiveModifier r7, boolean r8, j r9, boolean r10, g r11, B5.c r12) {
        ToggleableElement r6 = new ToggleableElement(r8, r9, r10, r11, r12);
        r7.getClass();
        return r.d(r7, r6);
    }
}
