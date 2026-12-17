package K;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import i0.C1181d;
import k0.C1246f;
import l0.C1279g;
import l0.C1284l;
import l0.C1285m;

/* renamed from: K.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0267h extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f3267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.a f3268b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f3269c;

    public C0267h(long r12, B5.a r32, boolean r42) {
        this.f3267a = r12;
        this.f3268b = r32;
        this.f3269c = r42;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r9) {
        C1181d r92 = (C1181d) r9;
        C1279g r02 = T3.A.t(r92, C1246f.d(r92.f12479a.e()) / 2.0f);
        int r22 = Build.VERSION.SDK_INT;
        long r52 = this.f3267a;
        if (r22 < 29) goto L5;
        ColorFilter r23 = C1285m.f13058a.a(r52, 5);
    L6:
        C1284l r12 = new C1284l(r52, 5, r23);
        return r92.a(new C0266g(this.f3268b, this.f3269c, r02, r12));
    L5:
        r23 = new PorterDuffColorFilter(l0.M.D(r52), l0.M.G(5));
        goto L6
    }
}
