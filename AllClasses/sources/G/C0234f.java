package G;

import S.C0480l;
import S.C0488p;
import e0.C1003n;
import e0.InterfaceC1006q;

/* renamed from: G.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0234f extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public static final C0234f f2468a = null;

    static {
        f2468a = new C0234f(3);
    }

    @Override // B5.f
    public final Object invoke(Object r52, Object r6, Object r7) {
        InterfaceC1006q r53 = (InterfaceC1006q) r52;
        C0488p r62 = (C0488p) r6;
        ((Number) r7).intValue();
        r62.T(-2126899193);
        long r02 = ((K.W) r62.k(K.X.f3235a)).f3233a;
        C1003n r72 = C1003n.f11167a;
        boolean r22 = r62.e(r02);
        Object r32 = r62.I();
        if (r22 == false) goto L5;
    L6:
        r32 = new C0233e(0, r02);
        r62.c0(r32);
    L7:
        InterfaceC1006q r54 = r53.e(androidx.compose.ui.draw.a.b(r72, (B5.c) r32));
        r62.p(false);
        return r54;
    L5:
        if (r32 != C0480l.f6456a) goto L7;
        goto L6
    }
}
