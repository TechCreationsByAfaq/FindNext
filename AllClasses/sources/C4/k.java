package C4;

import C.C0109k;
import com.mapbox.maps.MapController;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.geofencing.MapGeofencingConsent;
import com.mapbox.maps.module.MapTelemetry;
import o5.C1511k;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final MapboxMap f994a;

    /* renamed from: b, reason: collision with root package name */
    public final MapboxMap f995b;

    /* renamed from: c, reason: collision with root package name */
    public final MapboxMap f996c;

    /* renamed from: d, reason: collision with root package name */
    public final MapboxMap f997d;

    /* renamed from: e, reason: collision with root package name */
    public final C1511k f998e;

    /* renamed from: f, reason: collision with root package name */
    public final MapController f999f;
    public final MapboxMap g;

    /* renamed from: h, reason: collision with root package name */
    public final MapboxMap f1000h;

    /* renamed from: i, reason: collision with root package name */
    public final MapboxMap f1001i;

    public k(MapboxMap r32, MapController r42, MapTelemetry r52, MapGeofencingConsent r6) {
        this.f994a = r32;
        this.f995b = r32;
        this.f996c = r32;
        this.f997d = r32;
        this.f998e = I2.b.L(new C0109k(this, r52, r6, 1));
        this.f999f = r42;
        this.g = r32;
        this.f1000h = r32;
        this.f1001i = r32;
    }
}
