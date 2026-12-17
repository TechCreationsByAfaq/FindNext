package Q4;

import B3.C0091p;
import C.C0110l;
import L5.F;
import T3.A;
import android.content.Context;
import com.mapbox.common.Cancelable;
import com.mapbox.common.location.DeviceLocationProvider;
import com.mapbox.maps.MapboxLogger;
import d4.AbstractC0984a;
import g1.AbstractC1126h;
import o.v1;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class a extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public long f5865a;

    /* renamed from: b, reason: collision with root package name */
    public int f5866b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5867c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f5868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DeviceLocationProvider f5869e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f5870f;

    public a(Context r12, DeviceLocationProvider r22, v1 r32, InterfaceC1690d r42) {
        this.f5868d = r12;
        this.f5869e = r22;
        this.f5870f = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r52, InterfaceC1690d r6) {
        DeviceLocationProvider r12 = this.f5869e;
        v1 r22 = this.f5870f;
        a r02 = new a(this.f5868d, r12, r22, r6);
        r02.f5867c = r52;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((a) create((N5.s) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0084 -> B:24:0x0087). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5866b;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        K2.h.R(r9);
    L20:
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        long r42 = this.f5865a;
        N5.s r13 = (N5.s) this.f5867c;
        K2.h.R(r9);
    L24:
        r42 = AbstractC0984a.t(r42 * 2, 5000);
    L11:
        Context r92 = this.f5868d;
        kotlin.jvm.internal.l.f(r92, "applicationContext");
        if (AbstractC1126h.checkSelfPermission(r92, "android.permission.ACCESS_COARSE_LOCATION") != 0) goto L15;
    L16:
        C0091p r93 = new C0091p(r13, 4);
        DeviceLocationProvider r32 = this.f5869e;
        Cancelable r94 = r32.getLastLocation(r93);
        this.f5870f.getClass();
        m r43 = new m(r94, r13);
        r32.addLocationObserver(r43);
        C0110l r95 = new C0110l(16, r32, r43);
        this.f5867c = null;
        this.f5866b = 2;
        if (A.n(r13, r95, this) != r02) goto L20;
        return r02;
    L15:
        if (AbstractC1126h.checkSelfPermission(r92, "android.permission.ACCESS_FINE_LOCATION") == 0) goto L16;
        MapboxLogger.logW("MapboxLocationProvider", "Missing location permission, location component will not take effect before location permission is granted.");
        this.f5867c = r13;
        this.f5865a = r42;
        this.f5866b = 1;
        if (F.i(r42, this) != r02) goto L24;
        return r02;
    L10:
        K2.h.R(r9);
        r42 = 500;
        r13 = (N5.s) this.f5867c;
        goto L11
    }
}
