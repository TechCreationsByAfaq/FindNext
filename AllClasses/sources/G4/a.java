package G4;

import com.google.gson.JsonObject;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f2739a;

    /* renamed from: b, reason: collision with root package name */
    public final JsonObject f2740b;

    /* renamed from: c, reason: collision with root package name */
    public Geometry f2741c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2742d;

    /* renamed from: e, reason: collision with root package name */
    public final c f2743e;

    public a(String r12, c r22, JsonObject r32, Point r42) {
        this.f2739a = r12;
        this.f2740b = r32;
        this.f2741c = r42;
        this.f2743e = r22;
        r32.addProperty("CircleAnnotation", r12);
    }
}
