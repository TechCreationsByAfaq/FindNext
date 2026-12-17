package D;

import D0.AbstractC0124f;
import D0.InterfaceC0131m;
import D0.d0;
import android.graphics.Rect;
import android.view.View;
import k0.C1244d;
import o5.C1514n;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class j implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0131m f1042a;

    public j(InterfaceC0131m r12) {
        this.f1042a = r12;
    }

    @Override // D.a
    public final Object y(d0 r42, B5.a r52, AbstractC1783c r6) {
        View r62 = AbstractC0124f.x(this.f1042a);
        long r02 = r42.P(0);
        C1244d r43 = (C1244d) r52.invoke();
        if (r43 == null) goto L5;
        C1244d r44 = r43.h(r02);
    L6:
        if (r44 == null) goto L9;
        r62.requestRectangleOnScreen(new Rect((int) r44.f12875a, (int) r44.f12876b, (int) r44.f12877c, (int) r44.f12878d), false);
    L9:
        return C1514n.f14137a;
    L5:
        r44 = null;
        goto L6
    }
}
