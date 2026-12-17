package androidx.compose.ui.focus;

import B5.c;
import e0.InterfaceC1006q;
import j0.n;

/* loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC1006q a(n r12) {
        return new FocusRequesterElement(r12);
    }

    public static final InterfaceC1006q b(InterfaceC1006q r12, c r22) {
        return r12.e(new FocusChangedElement(r22));
    }
}
