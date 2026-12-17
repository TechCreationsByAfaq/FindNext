package W4;

import B3.C0091p;
import C4.k;
import C4.n;
import C4.t;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Projection;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class h implements t, n {

    /* renamed from: a, reason: collision with root package name */
    public final B5.c f7204a;

    /* renamed from: b, reason: collision with root package name */
    public b f7205b;

    /* renamed from: c, reason: collision with root package name */
    public MapboxMap f7206c;

    /* renamed from: d, reason: collision with root package name */
    public MapboxMap f7207d;

    /* renamed from: e, reason: collision with root package name */
    public X4.b f7208e;

    /* renamed from: f, reason: collision with root package name */
    public final C0091p f7209f;

    /* renamed from: l, reason: collision with root package name */
    public Cancelable f7210l;

    public h() {
        this.f7204a = f.f7186c;
        this.f7208e = K2.h.d(f.f7187d);
        this.f7209f = new C0091p(this, 5);
    }

    public final void a(CameraState r52) {
        double r02 = Projection.getMetersPerPixelAtLatitude(r52.getCenter().latitude(), r52.getZoom());
        b r53 = this.f7205b;
        if (r53 == null) goto L9;
        if (r53 == null) goto L7;
        ((g) r53).setDistancePerPixel((float) (r02 / ((g) r53).getPixelRatio()));
        return;
    L7:
        l.l("scaleBar");
        throw null;
    L9:
        l.l("scaleBar");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // C4.t
    public final void c(View r22) {
        l.g(r22, "view");
        if ((r22 instanceof b) == false) goto L5;
        b r23 = (b) r22;
    L6:
        if (r23 == null) goto L10;
        this.f7205b = r23;
        return;
    L10:
        throw new IllegalArgumentException("The provided view needs to implement ScaleBarContract.ScaleBarView");
    L5:
        r23 = null;
        goto L6
    }

    @Override // C4.l
    public final void e(k r22) {
        this.f7207d = r22.f995b;
        this.f7206c = r22.g;
    }

    @Override // C4.t
    public final View f(MapView r52, AttributeSet r6, float r7) {
        l.g(r52, "mapView");
        Context r02 = r52.getContext();
        l.f(r02, "mapView.context");
        TypedArray r62 = r02.obtainStyledAttributes(r6, a.f7179a, 0, 0);
        l.f(r62, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        X4.b r03 = K2.h.d(new I4.a(r62, r7, 3));     // Catch: Throwable -> L6
        r62.recycle();
        this.f7208e = r03;
        Context r53 = r52.getContext();
        l.f(r53, "mapView.context");
        g r54 = (g) this.f7204a.invoke(r53);
        l.e(r54, "null cannot be cast to non-null type com.mapbox.maps.plugin.scalebar.ScaleBar");
        r54.setPixelRatio(r7);
        return r54;
    L6:
        th = move-exception;
        r62.recycle();
        throw th;
    }

    @Override // C4.l
    public final void g() {
        Cancelable r02 = this.f7210l;
        if (r02 == null) goto L6;
        r02.cancel();
        return;
    }

    @Override // C4.l
    public final void initialize() {
        b r02 = this.f7205b;
        if (r02 == null) goto L14;
        g r03 = (g) r02;
        r03.setSettings(this.f7208e);
        MapboxMap r04 = this.f7207d;
        if (r04 == null) goto L12;
        a(r04.getCameraState());
        MapboxMap r05 = this.f7206c;
        if (r05 == null) goto L10;
        this.f7210l = r05.subscribeCameraChangedCoalesced(this.f7209f);
        return;
    L10:
        l.l("mapListenerDelegate");
        throw null;
    L12:
        l.l("mapCameraManagerDelegate");
        throw null;
    L14:
        l.l("scaleBar");
        throw null;
    }

    @Override // C4.n
    public final void onSizeChanged(int r22, int r32) {
        b r33 = this.f7205b;
        if (r33 == null) goto L12;
        ((g) r33).setMapViewWidth(r22);
        if (this.f7208e.f7319a == false) goto L11;
        MapboxMap r23 = this.f7207d;
        if (r23 == null) goto L9;
        a(r23.getCameraState());
        return;
    L9:
        l.l("mapCameraManagerDelegate");
        throw null;
    L11:
        return;
    L12:
        l.l("scaleBar");
        throw null;
    }
}
