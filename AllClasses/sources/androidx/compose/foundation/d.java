package androidx.compose.foundation;

import e0.C1003n;
import e0.InterfaceC1006q;
import z.j;

/* loaded from: classes.dex */
public abstract class d {
    static {
        new FocusableKt$FocusableInNonTouchModeElement$1();
    }

    public static final InterfaceC1006q a(InterfaceC1006q r02, boolean r12, j r22) {
        if (r12 == false) goto L4;
        InterfaceC1006q r13 = new FocusableElement(r22);
    L6:
        return r02.e(r13);
    L4:
        r13 = C1003n.f11167a;
        goto L6
    }
}
