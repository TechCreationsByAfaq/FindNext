package G;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import i0.C1181d;
import k0.C1246f;
import l0.C1279g;
import l0.C1284l;
import l0.C1285m;
import o5.C1514n;

/* renamed from: G.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0233e extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2457a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f2458b;

    public /* synthetic */ C0233e(int r12, long r22) {
        this.f2457a = r12;
        this.f2458b = r22;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r10) {
        switch(this.f2457a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((K0.j) r10).k(K.A.f3159c, new K.z(L.f2356a, this.f2458b, 2, true));
        return C1514n.f14137a;
    L6:
        C1181d r102 = (C1181d) r10;
        float r02 = C1246f.d(r102.f12479a.e()) / 2.0f;
        C1279g r12 = T3.A.t(r102, r02);
        int r32 = Build.VERSION.SDK_INT;
        long r6 = this.f2458b;
        if (r32 < 29) goto L9;
        ColorFilter r33 = C1285m.f13058a.a(r6, 5);
    L11:
        return r102.a(new C0232d(r02, r12, new C1284l(r6, 5, r33)));
    L9:
        r33 = new PorterDuffColorFilter(l0.M.D(r6), l0.M.G(5));
        goto L11
    }
}
