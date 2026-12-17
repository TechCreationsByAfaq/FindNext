package Q4;

import B.O;
import android.util.Log;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxLocationComponentException;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.Style;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import o5.C1507g;
import p5.AbstractC1546l;
import p5.AbstractC1547m;
import p5.AbstractC1557w;
import s4.C1684a;

/* loaded from: classes.dex */
public final class w implements t {

    /* renamed from: a, reason: collision with root package name */
    public final C4.f f5948a;

    /* renamed from: b, reason: collision with root package name */
    public MapboxStyleManager f5949b;

    /* renamed from: c, reason: collision with root package name */
    public Point f5950c;

    /* renamed from: d, reason: collision with root package name */
    public double f5951d;

    /* renamed from: e, reason: collision with root package name */
    public final s f5952e;

    /* renamed from: f, reason: collision with root package name */
    public final O f5953f;

    public w(C4.f r28) {
        kotlin.jvm.internal.l.g(r28, "locationModelLayerOptions");
        this.f5948a = r28;
        List r8 = r28.f971d;
        ArrayList r7 = new ArrayList(AbstractC1547m.i0(r8));
        Iterator r82 = r8.iterator();
    L4:
        if (r82.hasNext() == false) goto L6;
        r7.add(Double.valueOf(((Number) r82.next()).floatValue()));
        goto L4
    L6:
        List r9 = r28.f974l;
        ArrayList r83 = new ArrayList(AbstractC1547m.i0(r9));
        Iterator r92 = r9.iterator();
    L8:
        if (r92.hasNext() == false) goto L10;
        r83.add(Double.valueOf(((Number) r92.next()).floatValue()));
        goto L8
    L10:
        String r93 = r28.f981s;
        if (r93 == null) goto L21;
        Expected<String, Value> r94 = Value.fromJson(r93);
        kotlin.jvm.internal.l.f(r94, "fromJson(it)");
        String r12 = r94.getError();
        if (r12 != null) goto L20;
        Value r95 = r94.getValue();
        if (r95 == null) goto L18;
        Value r96 = r95;
    L22:
        List r13 = r28.f973f;
        ArrayList r122 = new ArrayList(AbstractC1547m.i0(r13));
        Iterator r132 = r13.iterator();
    L24:
        if (r132.hasNext() == false) goto L26;
        r122.add(Double.valueOf(((Number) r132.next()).floatValue()));
        goto L24
    L26:
        double r133 = r28.f970c;
        String r15 = r28.f980r;
        if (r15 == null) goto L37;
        Expected<String, Value> r152 = Value.fromJson(r15);
        kotlin.jvm.internal.l.f(r152, "fromJson(it)");
        String r22 = r152.getError();
        if (r22 != null) goto L36;
        Value r23 = r152.getValue();
        if (r23 == null) goto L34;
        Value r24 = r23;
    L38:
        double r52 = r28.f978p;
        String r153 = r28.f979q;
        if (r153 == null) goto L49;
        Expected<String, Value> r154 = Value.fromJson(r153);
        kotlin.jvm.internal.l.f(r154, "fromJson(it)");
        String r32 = r154.getError();
        if (r32 != null) goto L48;
        Value r33 = r154.getValue();
        if (r33 == null) goto L46;
        Value r34 = r33;
    L50:
        String r155 = r28.f983u;
        if (r155 == null) goto L61;
        Expected<String, Value> r156 = Value.fromJson(r155);
        kotlin.jvm.internal.l.f(r156, "fromJson(it)");
        String r42 = r156.getError();
        if (r42 != null) goto L60;
        Value r43 = r156.getValue();
        if (r43 == null) goto L58;
        Value r44 = r43;
    L62:
        Value r6 = r44;
        double r45 = r28.f984v;
        String r157 = r28.f985w;
        if (r157 == null) goto L73;
        Expected<String, Value> r158 = Value.fromJson(r157);
        kotlin.jvm.internal.l.f(r158, "fromJson(it)");
        String r11 = r158.getError();
        if (r11 != null) goto L72;
        Value r112 = r158.getValue();
        if (r112 == null) goto L70;
        Value r10 = r112;
    L74:
        int r159 = r28.f977o;
        f5.f.x(r159, "modelScaleMode");
        int r02 = r28.f988z;
        f5.f.x(r02, "modelElevationReference");
        s r113 = new s("mapbox-location-model-layer");
        HashMap r53 = r113.f5933b;
        r53.put("id", new Value("mapbox-location-model-layer"));
        r53.put("type", new Value("model"));
        r53.put("source", new Value("mapbox-location-model-source"));
        r53.put("model-type", new Value("location-indicator"));
        ArrayList r46 = new ArrayList(AbstractC1547m.i0(r7));
        Iterator r72 = r7.iterator();
    L76:
        if (r72.hasNext() == false) goto L78;
        r46.add(new Value(((Number) r72.next()).doubleValue()));
        r10 = r10;
        r72 = r72;
        goto L76
    L78:
        Value r25 = r10;
        r53.put("model-scale", new Value(r46));
        if (r96 != null) goto L85;
        ArrayList r47 = new ArrayList(AbstractC1547m.i0(r83));
        Iterator r73 = r83.iterator();
    L82:
        if (r73.hasNext() == false) goto L84;
        r47.add(new Value(((Number) r73.next()).doubleValue()));
        goto L82
    L84:
        r96 = new Value(r47);
    L85:
        r53.put("model-rotation", r96);
        ArrayList r48 = new ArrayList(AbstractC1547m.i0(r122));
        Iterator r74 = r122.iterator();
    L87:
        if (r74.hasNext() == false) goto L89;
        r48.add(new Value(((Number) r74.next()).doubleValue()));
        goto L87
    L89:
        r53.put("model-translation", new Value(r48));
        r53.put("model-cast-shadows", new Value(r28.f975m));
        r53.put("model-receive-shadows", new Value(r28.f976n));
        if (r24 != null) goto L92;
        r24 = new Value(r133);
    L92:
        r53.put("model-opacity", r24);
        if (r159 != 1) goto L95;
        String r49 = "map";
    L100:
        r53.put("model-scale-mode", new Value(r49));
        r53.put("model-scale-transition", s.c());
        r53.put("model-rotation-transition", s.c());
        if (r34 != null) goto L103;
        r34 = new Value(r52);
    L103:
        r53.put("model-emissive-strength", r34);
        if (r6 != null) goto L106;
        A4.a r410 = new A4.a(((r1 >> 24) & 255) / 255.0d, r28.f982t);
        C1684a r14 = new C1684a("rgba");
        r410.invoke(r14);
        Value r411 = r14.b();
    L107:
        r53.put("model-color", r411);
        if (r25 != null) goto L110;
        Value r102 = new Value(r45);
    L111:
        r53.put("model-color-mix-intensity", r102);
        if (r02 != 1) goto L114;
        String r03 = "sea";
    L119:
        r53.put("model-elevation-reference", new Value(r03));
        this.f5952e = r113;
        C4.f r16 = this.f5948a;
        kotlin.jvm.internal.l.g(r16, "locationModelLayerOptions");
        if (r16.f968a.length() == 0) goto L144;
        List r35 = r16.f969b;
        ArrayList r26 = new ArrayList(AbstractC1547m.i0(r35));
        Iterator r36 = r35.iterator();
    L123:
        if (r36.hasNext() == false) goto L125;
        r26.add(Double.valueOf(((Number) r36.next()).floatValue()));
        goto L123
    L125:
        List r412 = r16.f986x;
        List r54 = r16.f987y;
        String r17 = r16.f968a;
        kotlin.jvm.internal.l.g(r17, "url");
        kotlin.jvm.internal.l.g(r412, "materialOverrides");
        kotlin.jvm.internal.l.g(r54, "nodeOverrides");
        O r37 = new O(10, false);
        r37.f318b = r17;
        r37.f319c = new HashMap();
        HashMap r84 = new HashMap();
        r84.put("uri", new Value(r17));
        ArrayList r18 = new ArrayList(AbstractC1547m.i0(r26));
        Iterator r27 = r26.iterator();
    L127:
        if (r27.hasNext() == false) goto L129;
        r18.add(new Value(((Number) r27.next()).doubleValue()));
        goto L127
    L129:
        r84.put("position", new Value(r18));
        List r19 = AbstractC1546l.e0(new Double[]{Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d)});
        ArrayList r29 = new ArrayList(AbstractC1547m.i0(r19));
        Iterator r110 = r19.iterator();
    L131:
        if (r110.hasNext() == false) goto L133;
        r29.add(new Value(((Number) r110.next()).doubleValue()));
        goto L131
    L133:
        r84.put("orientation", new Value(r29));
        ArrayList r111 = new ArrayList(AbstractC1547m.i0(r412));
        Iterator r210 = r412.iterator();
    L135:
        if (r210.hasNext() == false) goto L137;
        r111.add(new Value((String) r210.next()));
        goto L135
    L137:
        r84.put("materialOverrides", new Value(r111));
        ArrayList r114 = new ArrayList(AbstractC1547m.i0(r54));
        Iterator r211 = r54.iterator();
    L139:
        if (r211.hasNext() == false) goto L141;
        r114.add(new Value((String) r211.next()));
        goto L139
    L141:
        r84.put("nodeOverrides", new Value(r114));
        HashMap r115 = new HashMap();
        r115.put("defaultModel", new Value(r84));
        ((HashMap) r37.f319c).put("type", new Value("model"));
        ((HashMap) r37.f319c).put("models", new Value(r115));
        this.f5953f = r37;
        return;
    L144:
        throw new IllegalArgumentException("Model Url must not be empty!");
    L114:
        if (r02 != 2) goto L117;
        r03 = "ground";
        goto L119
    L117:
        throw null;
    L110:
        r102 = r25;
        goto L111
    L106:
        r411 = r6;
        goto L107
    L95:
        if (r159 != 2) goto L98;
        r49 = "viewport";
        goto L100
    L98:
        throw null;
    L70:
        throw new MapboxLocationComponentException("Error in parsing expression.");
    L72:
        throw new MapboxLocationComponentException(r11);
    L73:
        r10 = null;
        goto L74
    L58:
        throw new MapboxLocationComponentException("Error in parsing expression.");
    L60:
        throw new MapboxLocationComponentException(r42);
    L61:
        r44 = null;
        goto L62
    L46:
        throw new MapboxLocationComponentException("Error in parsing expression.");
    L48:
        throw new MapboxLocationComponentException(r32);
    L49:
        r34 = null;
        goto L50
    L34:
        throw new MapboxLocationComponentException("Error in parsing expression.");
    L36:
        throw new MapboxLocationComponentException(r22);
    L37:
        r24 = null;
        goto L38
    L18:
        throw new MapboxLocationComponentException("Error in parsing expression.");
    L20:
        throw new MapboxLocationComponentException(r12);
    L21:
        r96 = null;
        goto L22
    }

    @Override // Q4.t
    public final void a() {
        s r02 = this.f5952e;
        r02.getClass();
        r02.d("visibility", new Value("visible"));
    }

    public final void b() {
        Point r42 = this.f5950c;
        if (r42 == null) goto L20;
        List r43 = AbstractC1546l.e0(new Double[]{Double.valueOf(r42.longitude()), Double.valueOf(r42.latitude())});
        List r52 = AbstractC1546l.e0(new Double[]{Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(this.f5951d)});
        O r6 = this.f5953f;
        r6.getClass();
        ArrayList r7 = new ArrayList(AbstractC1547m.i0(r43));
        Iterator r44 = r43.iterator();
    L6:
        if (r44.hasNext() == false) goto L8;
        r7.add(new Value(((Number) r44.next()).doubleValue()));
        goto L6
    L8:
        C1507g r72 = new C1507g("position", new Value(r7));
        ArrayList r45 = new ArrayList(AbstractC1547m.i0(r52));
        Iterator r53 = r52.iterator();
    L10:
        if (r53.hasNext() == false) goto L12;
        r45.add(new Value(((Number) r53.next()).doubleValue()));
        goto L10
    L12:
        Value r12 = new Value(AbstractC1557w.W(new C1507g[]{new C1507g("defaultModel", new Value(AbstractC1557w.W(new C1507g[]{r72, new C1507g("orientation", new Value(r45)), new C1507g("uri", new Value((String) r6.f318b))})))}));
        ((HashMap) r6.f319c).put("models", r12);
        MapboxStyleManager r02 = (MapboxStyleManager) r6.f320d;
        if (r02 == null) goto L21;
        String r03 = r02.setStyleSourceProperty("mapbox-location-model-source", "models", r12).getError();
        if (r03 == null) goto L22;
        MapboxLogger.logE("Mbgl-ModelSourceWrapper", "Set source property \"models\" failed:\nError: " + r03 + "\nValue set: " + r12);
        return;
    L22:
        return;
    L21:
        return;
    }

    @Override // Q4.t
    public final void d(Value r32) {
        s r02 = this.f5952e;
        r02.getClass();
        r02.d("model-scale", r32);
    }

    @Override // Q4.t
    public final boolean e() {
        MapboxStyleManager r02 = this.f5949b;
        if (r02 == null) goto L5;
        boolean r03 = r02.styleLayerExists("mapbox-location-model-layer");
    L6:
        if (r03 == false) goto L14;
        MapboxStyleManager r04 = this.f5949b;
        if (r04 == null) goto L10;
        boolean r05 = r04.styleSourceExists("mapbox-location-model-source");
    L11:
        if (r05 == false) goto L15;
        return true;
    L15:
        return false;
    L10:
        r05 = false;
        goto L11
    L14:
        return false;
    L5:
        r03 = false;
        goto L6
    }

    @Override // Q4.t
    public final void f(O r22) {
        r22.g(this.f5952e);
    }

    @Override // Q4.t
    public final void i(Style r22) {
        this.f5949b = r22;
        s r02 = this.f5952e;
        r02.getClass();
        r02.f5934c = r22;
        O r03 = this.f5953f;
        r03.getClass();
        r03.f320d = r22;
    }

    @Override // Q4.t
    public final void k(double r12) {
        this.f5951d = r12;
        b();
    }

    @Override // Q4.t
    public final void n(MapboxMap r42) {
        kotlin.jvm.internal.l.g(r42, "style");
        this.f5949b = r42;
        O r02 = this.f5953f;
        r02.getClass();
        r02.f320d = r42;
        HashMap r03 = (HashMap) r02.f319c;
        String r43 = r42.addStyleSource("mapbox-location-model-source", new Value(r03)).getError();
        if (r43 != null) goto L5;
        return;
    L5:
        Log.e("Mbgl-ModelSourceWrapper", r03.toString());
        throw new MapboxLocationComponentException("Add source failed: ".concat(r43));
    }

    @Override // Q4.t
    public final void q(Point r22) {
        kotlin.jvm.internal.l.g(r22, "latLng");
        this.f5950c = r22;
        b();
    }

    @Override // Q4.t
    public final void s() {
        s r02 = this.f5952e;
        r02.getClass();
        r02.d("visibility", new Value("none"));
    }

    @Override // Q4.t
    public final void l(float r12) {
    }

    @Override // Q4.t
    public final void c(int r12, int r22) {
    }

    @Override // Q4.t
    public final void j(int r12, float r22, Float r32) {
    }
}
