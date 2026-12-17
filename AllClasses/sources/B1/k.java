package b1;

import D0.F;
import androidx.lifecycle.InterfaceC0703t;
import e0.InterfaceC1006q;
import o5.C1514n;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public static final k f9512b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final k f9513c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final k f9514d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final k f9515e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final k f9516f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final k f9517l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final k f9518m = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9519a;

    static {
        f9512b = new k(2, 0);
        f9513c = new k(2, 1);
        f9514d = new k(2, 2);
        f9515e = new k(2, 3);
        f9516f = new k(2, 4);
        f9517l = new k(2, 5);
        f9518m = new k(2, 6);
    }

    public /* synthetic */ k(int r12, int r22) {
        this.f9519a = r22;
        super(r12);
    }

    @Override // B5.e
    public final Object invoke(Object r22, Object r32) {
        switch(this.f9519a) {
            case 0: goto L24;
            case 1: goto L22;
            case 2: goto L20;
            case 3: goto L18;
            case 4: goto L16;
            case 5: goto L14;
            default: goto L4;
        };
    L4:
        o r23 = androidx.compose.ui.viewinterop.a.c((F) r22);
        int r33 = ((Y0.k) r32).ordinal();
        if (r33 == 0) goto L11;
        int r02 = 1;
        if (r33 != 1) goto L10;
    L12:
        r23.setLayoutDirection(r02);
        return C1514n.f14137a;
    L10:
        throw new I0.f();
    L11:
        r02 = 0;
        goto L12
    L14:
        o r24 = androidx.compose.ui.viewinterop.a.c((F) r22);
        r24.setSavedStateRegistryOwner((V1.e) r32);
        return C1514n.f14137a;
    L16:
        o r25 = androidx.compose.ui.viewinterop.a.c((F) r22);
        r25.setLifecycleOwner((InterfaceC0703t) r32);
        return C1514n.f14137a;
    L18:
        o r26 = androidx.compose.ui.viewinterop.a.c((F) r22);
        r26.setDensity((Y0.b) r32);
        return C1514n.f14137a;
    L20:
        o r27 = androidx.compose.ui.viewinterop.a.c((F) r22);
        r27.setModifier((InterfaceC1006q) r32);
        return C1514n.f14137a;
    L22:
        o r28 = androidx.compose.ui.viewinterop.a.c((F) r22);
        r28.setReleaseBlock((B5.c) r32);
        return C1514n.f14137a;
    L24:
        o r29 = androidx.compose.ui.viewinterop.a.c((F) r22);
        r29.setUpdateBlock((B5.c) r32);
        return C1514n.f14137a;
    }
}
