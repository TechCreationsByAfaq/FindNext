package h0;

import D0.s0;
import D0.t0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.t;
import x.V;
import x0.C1921j;
import x2.i;

/* renamed from: h0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1137d extends m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12233a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f12234b;

    public /* synthetic */ C1137d(t r12, int r22) {
        this.f12233a = r22;
        this.f12234b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        switch(this.f12233a) {
            case 0: goto L19;
            case 1: goto L9;
            default: goto L5;
        };
    L9:
        t0 r43 = (t0) r42;
        t r02 = this.f12234b;
        if (r02.f12977a == true) goto L15;
        l.e(r43, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode");
        if (((V) r43).f16505s == true) goto L15;
        boolean r44 = false;
    L16:
        r02.f12977a = r44;
        return Boolean.valueOf(!r44);
    L15:
        r44 = true;
        goto L16
    L5:
        if (((C1921j) r42).f16742s == false) goto L8;
        this.f12234b.f12977a = false;
        return s0.f1315c;
    L8:
        return s0.f1313a;
    L19:
        if (((C1138e) r42).f11180r == false) goto L24;
        t r45 = this.f12234b;
        r45.f12977a = r45.f12977a;
        return s0.f1313a;
    L24:
        return s0.f1314b;
    }

    public C1137d(i r12, C1138e r22, t r32) {
        this.f12233a = 0;
        this.f12234b = r32;
        super(1);
    }
}
