package androidx.compose.foundation.text.handwriting;

import H.d;
import androidx.compose.foundation.layout.b;
import e0.C1003n;
import e0.InterfaceC1006q;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final float f9025a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public static final float f9026b = 0.0f;

    static {
        f9025a = 40;
        f9026b = 10;
    }

    public static final InterfaceC1006q a(B5.a r12, boolean r22) {
        C1003n r02 = C1003n.f11167a;
        if (r22 == true) goto L5;
        return r02;
    L5:
        if (d.f2759a == true) goto L7;
        return r02;
    L7:
        return b.i(new StylusHandwritingElementWithNegativePadding(r12), f9026b, f9025a);
    }
}
