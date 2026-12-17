package F4;

import C4.k;
import D0.Y;
import N4.o;
import S0.r;
import android.os.HandlerThread;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Geometry;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapInteraction;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.l;
import l4.C1304c;
import p5.AbstractC1547m;
import s4.C1684a;
import s4.C1686c;
import u4.AbstractC1780b;
import v.U;
import v4.C1831a;

/* loaded from: classes.dex */
public abstract class f implements a {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f2287t = 0;

    /* renamed from: a, reason: collision with root package name */
    public final k f2288a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f2289b;

    /* renamed from: c, reason: collision with root package name */
    public final MapboxMap f2290c;

    /* renamed from: d, reason: collision with root package name */
    public G4.a f2291d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f2292e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f2293f;
    public final JsonObject g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedHashSet f2294h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f2295i;
    public final ArrayList j;

    /* renamed from: k, reason: collision with root package name */
    public final C1304c f2296k;

    /* renamed from: l, reason: collision with root package name */
    public final AbstractC1780b f2297l;

    /* renamed from: m, reason: collision with root package name */
    public final y4.d f2298m;

    /* renamed from: n, reason: collision with root package name */
    public final AbstractC1780b f2299n;

    /* renamed from: o, reason: collision with root package name */
    public final y4.d f2300o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f2301p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f2302q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f2303r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f2304s;

    static {
        C1686c[] r22 = {new C1686c("point_count")};
        C1684a r12 = new C1684a("get");
        r12.a(r22[0]);
        r12.b();
    }

    public f(k r19, long r20, String r22, B5.e r23) {
        l.g(r19, "delegateProvider");
        this.f2288a = r19;
        this.f2289b = new LinkedHashMap();
        MapboxMap r6 = r19.f1001i;
        this.f2290c = r6;
        LinkedHashMap r7 = new LinkedHashMap();
        this.f2292e = r7;
        LinkedHashMap r8 = new LinkedHashMap();
        this.f2293f = r8;
        this.g = new JsonObject();
        LinkedHashSet r9 = new LinkedHashSet();
        this.f2294h = r9;
        ArrayList r10 = new ArrayList();
        this.f2295i = r10;
        ArrayList r11 = new ArrayList();
        this.j = r11;
        N4.c r12 = (N4.c) r19.f999f.getPlugin("MAPBOX_GESTURES_PLUGIN_ID");
        if (r12 == null) goto L26;
        Y r122 = ((o) r12).f4275c;
        if (r122 == null) goto L23;
        this.f2296k = (C1304c) r122.f1207i;
        this.f2301p = new ArrayList();
        this.f2302q = new ArrayList();
        this.f2303r = new ArrayList();
        this.f2304s = new ArrayList();
        String r13 = "mapbox-android-" + r22 + "-source-" + r20;
        int r82 = 1;
        y4.d r92 = U.f(r13, new b(r82, 1));
        this.f2298m = r92;
        AbstractC1780b r123 = (AbstractC1780b) r23.invoke("mapbox-android-" + r22 + "-layer-" + r20, r13);
        this.f2297l = r123;
        String r24 = "mapbox-android-" + r22 + "-dragsource-" + r20;
        y4.d r32 = U.f(r24, new b(r82, 0));
        this.f2300o = r32;
        AbstractC1780b r25 = (AbstractC1780b) r23.invoke("mapbox-android-" + r22 + "-draglayer-" + r20, r24);
        this.f2299n = r25;
        MapboxMap r14 = r19.f1000h;
        String r42 = r92.f16985a;
        if (r14.styleSourceExists(r42) == true) goto L10;
        r92.b(r14);
        r11.add(r42);
    L10:
        if (r14.styleLayerExists(r123.b()) == true) goto L12;
        u4.c.a(r14, r123, null);
        r10.add(r123.b());
    L12:
        String r43 = r32.f16985a;
        if (r14.styleSourceExists(r43) == true) goto L16;
        r32.b(r14);
        r11.add(r43);
    L16:
        if (r14.styleLayerExists(r25.b()) == true) goto L19;
        u4.c.a(r14, r25, new LayerPosition(r123.b(), null, null));
        r10.add(r25.b());
    L19:
        if ((r123 instanceof v4.b) == true) goto L21;
        boolean r15 = r123 instanceof C1831a;
    L21:
        h();
        d r16 = new d(this, 0);
        r9.add(r6.addInteraction((MapInteraction) r16.invoke(r123.b(), r7)));
        r9.add(r6.addInteraction((MapInteraction) r16.invoke(r25.b(), r8)));
        d r17 = new d(this, 2);
        r9.add(r6.addInteraction((MapInteraction) r17.invoke(r123.b(), r7)));
        r9.add(r6.addInteraction((MapInteraction) r17.invoke(r25.b(), r8)));
        d r18 = new d(this, 1);
        r9.add(r6.addInteraction((MapInteraction) r18.invoke(r123.b(), r7)));
        r9.add(r6.addInteraction((MapInteraction) r18.invoke(r25.b(), r8)));
        return;
    L23:
        l.l("gesturesManager");
        throw null;
    L26:
        throw new C4.b("Can't look up an instance of plugin, is it available on the clazz path and loaded through the map?");
    }

    public final ArrayList c(Collection r8) {
        Collection r82 = r8;
        ArrayList r02 = new ArrayList(AbstractC1547m.i0(r82));
        Iterator r83 = r82.iterator();
    L4:
        if (r83.hasNext() == false) goto L42;
        G4.a r12 = (G4.a) r83.next();
        JsonObject r22 = r12.f2740b;
        JsonElement r42 = r22.get("circle-sort-key");
        G4.c r52 = r12.f2743e;
        if (r42 == null) goto L9;
        r52.d("circle-sort-key");
    L9:
        if (r22.get("circle-blur") == null) goto L12;
        r52.d("circle-blur");
    L12:
        if (r22.get("circle-color") == null) goto L15;
        r52.d("circle-color");
    L15:
        if (r22.get("circle-opacity") == null) goto L18;
        r52.d("circle-opacity");
    L18:
        if (r22.get("circle-radius") == null) goto L21;
        r52.d("circle-radius");
    L21:
        if (r22.get("circle-stroke-color") == null) goto L24;
        r52.d("circle-stroke-color");
    L24:
        if (r22.get("circle-stroke-opacity") == null) goto L27;
        r52.d("circle-stroke-opacity");
    L27:
        if (r22.get("circle-stroke-width") == null) goto L30;
        r52.d("circle-stroke-width");
    L30:
        if (r22.get("circle-color-use-theme") == null) goto L33;
        r52.d("circle-color-use-theme");
    L33:
        if (r22.get("circle-stroke-color-use-theme") == null) goto L35;
        r52.d("circle-stroke-color-use-theme");
    L35:
        Geometry r23 = r12.f2741c;
        JsonObject r32 = r12.f2740b.deepCopy();
        l.f(r32, "jsonObject.deepCopy()");
        Set<Map.Entry<String, JsonElement>> r43 = this.g.entrySet();
        l.f(r43, "dataDrivenPropertyDefaultValues.entrySet()");
        Iterator<T> r44 = r43.iterator();
    L37:
        if (r44.hasNext() == false) goto L41;
        Map.Entry r53 = (Map.Entry) r44.next();
        if (r32.has((String) r53.getKey()) == true) goto L37;
        r32.add((String) r53.getKey(), (JsonElement) r53.getValue());
        goto L37
    L41:
        r02.add(Feature.fromGeometry(r23, r32, r12.f2739a));
        goto L4
    L42:
        return r02;
    }

    public final void d(String r42) {
        LinkedHashMap r02 = this.f2289b;
        if (l.c(r02.get(r42), Boolean.FALSE) == false) goto L6;
        r02.put(r42, Boolean.TRUE);
        f(r42);
        return;
    }

    public abstract String e();

    public abstract void f(String r12);

    public final void g() {
        if (this.f2291d == null) goto L9;
        Iterator r02 = this.f2301p.iterator();
        if (r02.hasNext() == true) goto L8;
        this.f2291d = null;
        return;
    L8:
        throw r.o(r02);
    }

    public final void h() {
        MapboxMap r02 = this.f2288a.f1000h;
        y4.d r12 = this.f2298m;
        if (r02.styleSourceExists(r12.f16985a) == true) goto L5;
    L13:
        MapboxLogger.logE("AnnotationManagerImpl", "Can't update source: source or layer has not been added to style.");
        return;
    L5:
        if (r02.styleLayerExists(this.f2297l.b()) == false) goto L13;
        LinkedHashMap r03 = this.f2292e;
        Collection r22 = r03.values();
        l.f(r22, "annotationMap.values");
        Iterator r23 = r22.iterator();
    L9:
        if (r23.hasNext() == false) goto L11;
        G4.a r42 = (G4.a) r23.next();
        goto L9
    L11:
        Collection r04 = r03.values();
        l.f(r04, "annotationMap.values");
        FeatureCollection r05 = FeatureCollection.fromFeatures(c(r04));
        l.f(r05, "fromFeatures(features)");
        HandlerThread r24 = y4.d.f17116i;
        r12.c(r05, "");
    }
}
