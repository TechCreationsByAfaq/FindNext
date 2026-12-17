package F4;

import D0.s0;
import h0.C1138e;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;
import x0.C1921j;
import y4.C1978b;

/* loaded from: classes.dex */
public final class b extends m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2279a;

    public /* synthetic */ b(int r12, int r22) {
        this.f2279a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f2279a) {
            case 0: goto L13;
            case 1: goto L11;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        ((C1921j) r22).getClass();
        return Boolean.TRUE;
    L6:
        C1138e r23 = (C1138e) r22;
        if (r23.f11168a.f11180r == false) goto L15;
        r23.f12235s = null;
        return s0.f1313a;
    L15:
        return s0.f1314b;
    L11:
        l.g((C1978b) r22, "$this$geoJsonSource");
        return C1514n.f14137a;
    L13:
        l.g((C1978b) r22, "$this$geoJsonSource");
        return C1514n.f14137a;
    }

    public /* synthetic */ b(Object r12, int r22) {
        this.f2279a = r22;
        super(1);
    }
}
