package b1;

import e0.AbstractC1005p;
import j0.InterfaceC1220i;
import j0.InterfaceC1223l;

/* loaded from: classes.dex */
public final class n extends AbstractC1005p implements InterfaceC1223l {
    @Override // j0.InterfaceC1223l
    public final void R(InterfaceC1220i r22) {
        if (this.f11168a.f11180r == true) goto L5;
    L7:
        boolean r02 = false;
    L8:
        r22.c(r02);
        return;
    L5:
        if (j.c(this).hasFocusable() == false) goto L7;
        r02 = true;
        goto L8
    }
}
