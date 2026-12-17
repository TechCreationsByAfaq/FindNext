package E0;

import B3.AbstractC0083h;
import android.view.PointerIcon;
import android.view.View;
import x0.C1912a;
import x0.InterfaceC1923l;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public static final W f1947a = null;

    static {
        f1947a = new W();
    }

    public final void a(View r22, InterfaceC1923l r32) {
        if ((r32 instanceof C1912a) == false) goto L5;
        PointerIcon r33 = AbstractC0083h.k(r22.getContext(), ((C1912a) r32).f16714b);
    L7:
        if (kotlin.jvm.internal.l.c(AbstractC0083h.l(r22), r33) == true) goto L10;
        AbstractC0083h.u(r22, r33);
        return;
    L10:
        return;
    L5:
        r33 = AbstractC0083h.j(r22.getContext());
        goto L7
    }
}
