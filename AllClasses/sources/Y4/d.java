package y4;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Geometry;
import com.mapbox.maps.GeoJSONSourceData;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.MapboxStyleManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import o5.C1511k;
import w4.C1848a;

/* loaded from: classes.dex */
public final class d extends x4.c {

    /* renamed from: i, reason: collision with root package name */
    public static final HandlerThread f17116i = null;

    /* renamed from: e, reason: collision with root package name */
    public FeatureCollection f17117e;

    /* renamed from: f, reason: collision with root package name */
    public String f17118f;
    public final C1511k g;

    /* renamed from: h, reason: collision with root package name */
    public final C1511k f17119h;

    static {
        HandlerThread r02 = new HandlerThread("GEOJSON_PARSER", 0);
        r02.start();
        f17116i = r02;
    }

    public d(C1978b r32) {
        super(r32.f17109a);
        ((HashMap) this.f16986b.getValue()).putAll(r32.f17110b);
        ((HashMap) this.f16987c.getValue()).putAll(r32.f17111c);
        this.f17117e = null;
        this.f17118f = r32.f17112d;
        this.g = I2.b.L(C1979c.f17114c);
        this.f17119h = I2.b.L(C1979c.f17113b);
    }

    public final void b(MapboxStyleManager r6) {
        l.g(r6, "delegate");
        this.f16988d = r6;
        Value r02 = a();
        String r12 = this.f16985a;
        String r62 = r6.addStyleSource(r12, r02).getError();
        if (r62 != null) goto L18;
        Iterator r63 = ((HashMap) this.f16987c.getValue()).entrySet().iterator();
    L6:
        if (r63.hasNext() == false) goto L14;
        C1848a r03 = (C1848a) ((Map.Entry) r63.next()).getValue();
        MapboxStyleManager r22 = this.f16988d;
        if (r22 == null) goto L6;
        String r32 = r03.f16367a;
        Value r42 = r03.f16369c;
        String r23 = r22.setStyleSourceProperty(r12, r32, r42).getError();
        if (r23 == null) goto L6;
        throw new MapboxStyleException("Set source property \"" + r03.f16367a + "\" failed:\nError: " + r23 + "\nValue set: " + r42);
    L14:
        FeatureCollection r64 = this.f17117e;
        if (r64 == null) goto L26;
        c(r64, this.f17118f);
        return;
    L26:
        return;
    L18:
        Log.e("Mbgl-Source", a().toString());
        throw new MapboxStyleException("Add source failed: ".concat(r62));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(FeatureCollection r6, String r7) {
        l.g(r6, "geoJson");
        if ((r6 instanceof Geometry) == false) goto L5;
        GeoJSONSourceData r12 = GeoJSONSourceData.valueOf((Geometry) r6);
        l.f(r12, "valueOf(geoJson)");
    L6:
        MapboxStyleManager r02 = this.f16988d;
        if (r02 == null) goto L9;
        C1511k r22 = this.g;
        ((Handler) r22.getValue()).removeCallbacksAndMessages(null);
        ((Handler) r22.getValue()).post(new RunnableC1977a(r02, this, r7, r12));
    L9:
        this.f17117e = r6;
        this.f17118f = r7;
        return;
    L5:
        List<Feature> r03 = r6.features();
        l.d(r03);
        r12 = GeoJSONSourceData.valueOf(r03);
        l.f(r12, "valueOf(geoJson.features()!!)");
        goto L6
    }
}
