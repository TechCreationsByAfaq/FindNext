package D3;

import A.w0;
import B3.RunnableC0081f;
import L5.C0;
import N4.o;
import S.C0461b0;
import S.F;
import S.X;
import a2.A1;
import a2.C0646x0;
import a2.C0650y0;
import a2.d3;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.HandlerThread;
import android.view.ContextThemeWrapper;
import com.google.firebase.auth.FirebaseAuth;
import com.google.gson.JsonObject;
import com.mapbox.common.MapboxOptions;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapInitOptions;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.neartrack.familygps.R;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.UUID;
import o5.C1509i;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1589a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1590b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1591c;

    public /* synthetic */ m(int r12, Object r22, Object r32) {
        this.f1589a = r12;
        this.f1590b = r22;
        this.f1591c = r32;
    }

    @Override // B5.c
    public final Object invoke(Object r25) {
        MapInitOptions r32 = null;
        boolean r33 = false;
        Object r42 = C1514n.f14137a;
        Object r52 = this.f1591c;
        Object r6 = this.f1590b;
        switch(this.f1589a) {
            case 0: goto L68;
            case 1: goto L66;
            case 2: goto L64;
            case 3: goto L62;
            case 4: goto L60;
            case 5: goto L50;
            case 6: goto L16;
            case 7: goto L14;
            default: goto L4;
        };
    L4:
        Context r62 = (Context) r6;
        Uri r22 = (Uri) r25;
        if (r22 != null) goto L70;
    L13:
        return r42;
    L70:
        r62.getContentResolver().takePersistableUriPermission(r22, 1);     // Catch: Throwable -> L8
        Object r02 = r42;
    L11:
        if ((r02 instanceof C1509i) == true) goto L13;
        C1514n r03 = (C1514n) r02;
        ((B5.c) r52).invoke(r22);
    L8:
        th = move-exception;
        r02 = K2.h.s(th);
        goto L11
    L14:
        kotlin.jvm.internal.l.g((F) r25, "$this$DisposableEffect");
        final C0461b0 r53 = (C0461b0) r52;
        SharedPreferences.OnSharedPreferenceChangeListener r04 = new A1(r53);
        SharedPreferences r63 = (SharedPreferences) r6;
        r63.registerOnSharedPreferenceChangeListener(r04);
        return new w0(6, r63, r04);
    L16:
        MapView r23 = (MapView) r25;
        kotlin.jvm.internal.l.g(r23, "view");
        C0646x0 r64 = (C0646x0) r6;
        if (r64 == null) goto L49;
        C0650y0 r54 = (C0650y0) r52;
        r54.getClass();
        if (r64.equals(r54.f8692c) == true) goto L49;
        r54.f8692c = r64;
        G4.c r7 = r54.f8690a;
        if (r7 != null) goto L28;
        C4.l r72 = r23.getPlugin("MAPBOX_ANNOTATION_PLUGIN_ID");
        kotlin.jvm.internal.l.d(r72);
        F4.g r73 = (F4.g) r72;
        C4.k r9 = r73.f2305a;
        if (r9 == null) goto L26;
        G4.c r8 = new G4.c(r9);
        r73.f2306b.add(new WeakReference(r8));
        r54.f8690a = r8;
        r7 = r8;
        goto L28
    L26:
        kotlin.jvm.internal.l.l("delegateProvider");
        throw null;
    L28:
        G4.a r82 = r54.f8691b;
        LinkedHashMap r92 = r7.f2292e;
        Point r10 = r64.f8661a;
        if (r82 != null) goto L31;
        String r05 = UUID.randomUUID().toString();
        kotlin.jvm.internal.l.f(r05, "randomUUID().toString()");
        JsonObject r24 = new JsonObject();
        r24.addProperty("circle-color", "#2164DB");
        r24.addProperty("circle-radius", Double.valueOf(9.0d));
        r24.addProperty("circle-stroke-color", "#FFFFFF");
        r24.addProperty("circle-stroke-width", Double.valueOf(3.0d));
        G4.a r65 = new G4.a(r05, r7, r24, r10);
        r24.add("custom_data", null);
        r92.put(r05, r65);
        r7.h();
        r54.f8691b = r65;
        goto L49
    L31:
        r82.f2741c = r10;
        String r34 = r82.f2739a;
        if (r92.containsKey(r34) == false) goto L34;
        r92.put(r34, r82);
        r7.h();
    L48:
        MapboxMap r06 = r23.getMapboxMap();
        CameraOptions r26 = r64.a();
        kotlin.jvm.internal.l.f(r26, "camera(...)");
        r06.setCamera(r26);
        goto L49
    L34:
        LinkedHashMap r55 = r7.f2293f;
        if (r55.containsKey(r34) == false) goto L47;
        r55.put(r34, r82);
        MapboxMap r35 = r7.f2288a.f1000h;
        y4.d r56 = r7.f2300o;
        if (r35.styleSourceExists(r56.f16985a) == true) goto L39;
    L46:
        MapboxLogger.logE("AnnotationManagerImpl", "Can't update dragSource: drag source or layer has not been added to style.");
        goto L48
    L39:
        if (r35.styleLayerExists(r7.f2299n.b()) == false) goto L46;
        LinkedHashMap r07 = r7.f2293f;
        Collection r36 = r07.values();
        kotlin.jvm.internal.l.f(r36, "dragAnnotationMap.values");
        Iterator r37 = r36.iterator();
    L43:
        if (r37.hasNext() == false) goto L45;
        G4.a r93 = (G4.a) r37.next();
        goto L43
    L45:
        Collection r08 = r07.values();
        kotlin.jvm.internal.l.f(r08, "dragAnnotationMap.values");
        FeatureCollection r09 = FeatureCollection.fromFeatures(r7.c(r08));
        kotlin.jvm.internal.l.f(r09, "fromFeatures(features)");
        HandlerThread r38 = y4.d.f17116i;
        r56.c(r09, "");
        goto L48
    L47:
        MapboxLogger.logE("AnnotationManagerImpl", "Can't update annotation: " + r82 + ", the annotation isn't an active annotation.");
    L49:
        return r42;
    L50:
        Context r010 = (Context) r25;
        kotlin.jvm.internal.l.g(r010, "context");
        MapboxOptions.setAccessToken((String) r52);
        MapView r011 = new MapView(new ContextThemeWrapper(r010, R.style.Theme_AppCompat_Light_NoActionBar), r32, 2, r33 ? 1 : 0);
        MapboxMap r27 = r011.getMapboxMap();
        C0646x0 r66 = (C0646x0) r6;
        if (r66 == null) goto L54;
        CameraOptions r57 = r66.a();
        if (r57 == null) goto L54;
    L55:
        kotlin.jvm.internal.l.d(r57);
        r27.setCamera(r57);
        if (r66 != null) goto L58;
        C4.l r28 = r011.getPlugin("MAPBOX_GESTURES_PLUGIN_ID");
        kotlin.jvm.internal.l.d(r28);
        o r29 = (o) ((N4.c) r28);
        O4.b r58 = r29.f4272Z;
        r58.getClass();
        int r12 = r58.f4615f;
        f5.f.x(r12, "scrollMode");
        r29.f4272Z = new O4.b(false, false, false, r58.f4613d, false, r12, false, false, false, r58.f4619o, r58.f4620p, r58.f4621q, r58.f4622r, r58.f4623s, r58.f4624t, r58.f4625u, r58.f4626v);
    L58:
        MapboxMap.loadStyle$default(r011.getMapboxMap(), Style.MAPBOX_STREETS, null, 2, null);
        return r011;
    L54:
        r57 = new CameraOptions.Builder().center(Point.fromLngLat(-73.9808d, 40.7803d)).zoom(Double.valueOf(14.5d)).build();
        goto L55
    L60:
        String r012 = (String) r25;
        kotlin.jvm.internal.l.g(r012, "it");
        ((X) r6).setValue(r012);
        ((X) r52).setValue(d3.f8241e);
        return r42;
    L62:
        kotlin.jvm.internal.l.g((F) r25, "$this$DisposableEffect");
        a2.X r013 = new a2.X((X) r52);
        FirebaseAuth r67 = (FirebaseAuth) r6;
        r67.f10654c.add(r013);
        r67.f10670u.execute(new C0(10, r67, r013, false));
        return new w0(5, r67, r013);
    L64:
        Throwable r014 = (Throwable) r25;
        ((U5.c) r52).getClass();
        ((U5.d) r6).e(null);
        return r42;
    L66:
        Throwable r015 = (Throwable) r25;
        ((M5.d) r6).f4065a.removeCallbacks((RunnableC0081f) r52);
        return r42;
    L68:
        H1.b r016 = (H1.b) r25;
        n r68 = (n) r6;
        r68.getClass();
        String r59 = (String) r52;
        r016.d(n.f1594d, r59);
        r68.h(r016, r59);
        return null;
    }

    public /* synthetic */ m(String r22, C0646x0 r32) {
        this.f1589a = 5;
        this.f1591c = r22;
        this.f1590b = r32;
    }
}
