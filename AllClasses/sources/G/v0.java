package G;

import b0.C0714b;
import p5.AbstractC1546l;
import x.EnumC1865P;

/* loaded from: classes.dex */
public final class v0 extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public static final v0 f2651a = null;

    static {
        f2651a = new v0(2);
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        C0714b r43 = (C0714b) r42;
        w0 r53 = (w0) r52;
        Float r44 = Float.valueOf(r53.f2662a.f());
        if (((EnumC1865P) r53.f2666e.getValue()) != EnumC1865P.f16471a) goto L5;
        boolean r54 = true;
    L7:
        return AbstractC1546l.e0(new Object[]{r44, Boolean.valueOf(r54)});
    L5:
        r54 = false;
        goto L7
    }
}
