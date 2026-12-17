package a2;

import B.C0044m;
import B3.C0095u;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class F0 implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7749a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.X f7750b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f7751c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f7752d;

    public /* synthetic */ F0(S.X r12, S.X r22, S.X r32, int r42) {
        this.f7749a = r42;
        this.f7750b = r12;
        this.f7751c = r22;
        this.f7752d = r32;
    }

    @Override // B5.c
    public final Object invoke(Object r6) {
        switch(this.f7749a) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g((S.F) r6, "$this$DisposableEffect");
        MapView r62 = (MapView) this.f7750b.getValue();
        if (r62 == null) goto L9;
        MapboxMap r02 = r62.getMapboxMap();
        if (r02 == null) goto L9;
        Cancelable r63 = r02.subscribeCameraChanged(new C0095u(r62, this.f7751c, this.f7752d, 6));
    L11:
        return new C0044m(r63, 5);
    L9:
        r63 = null;
        goto L11
    L12:
        c3 r64 = (c3) r6;
        kotlin.jvm.internal.l.g(r64, "it");
        if (r64 != c3.f8216c) goto L15;
        this.f7750b.setValue(Boolean.TRUE);
    L15:
        this.f7751c.setValue(r64);
        this.f7752d.setValue(null);
        return C1514n.f14137a;
    }
}
