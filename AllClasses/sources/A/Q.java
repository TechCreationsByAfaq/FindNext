package A;

import S.C0480l;
import S.C0488p;
import e0.InterfaceC1006q;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class Q extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: b, reason: collision with root package name */
    public static final Q f62b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Q f63c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final Q f64d = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65a;

    static {
        f62b = new Q(3, 0);
        f63c = new Q(3, 1);
        f64d = new Q(3, 2);
    }

    public /* synthetic */ Q(int r12, int r22) {
        this.f65a = r22;
        super(r12);
    }

    @Override // B5.f
    public final Object invoke(Object r52, Object r6, Object r7) {
        S.Q r12 = C0480l.f6456a;
        switch(this.f65a) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L10;
            default: goto L4;
        };
    L4:
        InterfaceC1006q r53 = (InterfaceC1006q) r52;
        C0488p r62 = (C0488p) r6;
        ((Number) r7).intValue();
        r62.T(359872873);
        WeakHashMap r54 = y0.f222v;
        y0 r55 = T.f(r62);
        boolean r72 = r62.f(r55);
        Object r22 = r62.I();
        if (r72 == true) goto L7;
        if (r22 == r12) goto L7;
    L8:
        Y r23 = (Y) r22;
        r62.p(false);
        return r23;
    L7:
        r22 = new Y(r55.f231k);
        r62.c0(r22);
        goto L8
    L10:
        InterfaceC1006q r56 = (InterfaceC1006q) r52;
        C0488p r63 = (C0488p) r6;
        ((Number) r7).intValue();
        r63.T(359872873);
        WeakHashMap r57 = y0.f222v;
        y0 r58 = T.f(r63);
        boolean r73 = r63.f(r58);
        Object r24 = r63.I();
        if (r73 == true) goto L13;
        if (r24 == r12) goto L13;
    L14:
        Y r25 = (Y) r24;
        r63.p(false);
        return r25;
    L13:
        r24 = new Y(r58.f225c);
        r63.c0(r24);
        goto L14
    L16:
        ((Number) r6).intValue();
        return Integer.valueOf(((B0.E) r52).R(((Number) r7).intValue()));
    L18:
        ((Number) r6).intValue();
        return Integer.valueOf(((B0.E) r52).U(((Number) r7).intValue()));
    L20:
        ((Number) r6).intValue();
        return Integer.valueOf(((B0.E) r52).T(((Number) r7).intValue()));
    }
}
