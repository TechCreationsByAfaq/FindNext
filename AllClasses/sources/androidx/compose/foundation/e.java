package androidx.compose.foundation;

import C.r;
import S.R0;
import e0.AbstractC0990a;
import e0.InterfaceC1006q;
import v.V;
import v.X;
import v.a0;
import z.j;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final R0 f8953a = null;

    static {
        f8953a = new R0(X.f15955b);
    }

    public static final InterfaceC1006q a(InterfaceC1006q r22, j r32, V r42) {
        if (r42 != null) goto L5;
        return r22;
    L5:
        if ((r42 instanceof a0) == false) goto L9;
        return r22.e(new IndicationModifierElement(r32, (a0) r42));
    L9:
        return AbstractC0990a.b(r22, new r(4, r42, r32));
    }
}
