package androidx.compose.ui.layout;

import B0.C0067q;
import B0.E;
import B5.c;
import B5.f;
import e0.InterfaceC1006q;

/* loaded from: classes.dex */
public abstract class a {
    public static final Object a(E r22) {
        Object r23 = r22.j();
        if ((r23 instanceof C0067q) == false) goto L5;
        C0067q r24 = (C0067q) r23;
    L6:
        if (r24 != null) goto L8;
        return null;
    L8:
        return r24.f474s;
    L5:
        r24 = null;
        goto L6
    }

    public static final InterfaceC1006q b(f r12) {
        return new LayoutElement(r12);
    }

    public static final InterfaceC1006q c(InterfaceC1006q r12, String r22) {
        return r12.e(new LayoutIdElement(r22));
    }

    public static final InterfaceC1006q d(InterfaceC1006q r12, c r22) {
        return r12.e(new OnGloballyPositionedElement(r22));
    }

    public static final InterfaceC1006q e(InterfaceC1006q r12, c r22) {
        return r12.e(new OnSizeChangedModifier(r22));
    }
}
