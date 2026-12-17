package E0;

import android.content.res.Configuration;
import o5.C1514n;
import z0.AbstractC1984b;

/* renamed from: E0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0204o extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C0204o f2102b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0204o f2103c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0204o f2104d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0204o f2105e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C0204o f2106f = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2107a;

    static {
        f2102b = new C0204o(1, 0);
        f2103c = new C0204o(1, 1);
        f2104d = new C0204o(1, 2);
        f2105e = new C0204o(1, 3);
        f2106f = new C0204o(1, 4);
    }

    public /* synthetic */ C0204o(int r12, int r22) {
        this.f2107a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r32) {
        switch(this.f2107a) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L6;
            default: goto L5;
        };
    L6:
        K0.j r33 = ((D0.F) r32).o();
        if (r33 == null) goto L13;
        boolean r12 = true;
        if (r33.f3367b != true) goto L13;
        K0.u r02 = K0.r.f3423x;
        if (r33.f3366a.containsKey(r02) == false) goto L13;
    L15:
        return Boolean.valueOf(r12);
    L13:
        r12 = false;
        goto L15
    L16:
        AbstractC1984b r34 = (AbstractC1984b) r32;
        return Boolean.FALSE;
    L18:
        j0.r r35 = (j0.r) r32;
        return Boolean.TRUE;
    L20:
        Configuration r36 = (Configuration) r32;
        return C1514n.f14137a;
    L5:
        return Boolean.valueOf(Y.l(r32));
    }
}
