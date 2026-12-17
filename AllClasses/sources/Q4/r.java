package Q4;

import B.O;
import B3.C0092q;
import L5.C0306l0;
import L5.F;
import L5.InterfaceC0302j0;
import O5.S;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.common.location.LocationError;
import com.mapbox.geojson.Point;
import com.mapbox.maps.ImageHolder;
import com.mapbox.maps.MapboxLocationComponentException;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.neartrack.familygps.R;
import d4.AbstractC0984a;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import o.v1;
import p5.AbstractC1544j;
import p5.AbstractC1546l;
import p5.C1553s;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class r implements C4.l, C4.o, C4.d, C4.a {

    /* renamed from: a, reason: collision with root package name */
    public C4.k f5920a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f5921b;

    /* renamed from: c, reason: collision with root package name */
    public v f5922c;

    /* renamed from: d, reason: collision with root package name */
    public v1 f5923d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f5924e;

    /* renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet f5925f;

    /* renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArraySet f5926l;

    /* renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArraySet f5927m;

    /* renamed from: n, reason: collision with root package name */
    public final o f5928n;

    /* renamed from: o, reason: collision with root package name */
    public final p f5929o;

    /* renamed from: p, reason: collision with root package name */
    public final q f5930p;

    /* renamed from: q, reason: collision with root package name */
    public S4.d f5931q;

    public r() {
        this.f5925f = new CopyOnWriteArraySet();
        this.f5926l = new CopyOnWriteArraySet();
        this.f5927m = new CopyOnWriteArraySet();
        this.f5928n = new o(this);
        this.f5929o = new p(this);
        this.f5930p = new q(this);
    }

    @Override // C4.o
    public final void a(Style r32) {
        v r02 = this.f5922c;
        if (r02 == null) goto L6;
        r02.f5947m.i(r32);
        r02.f5939c.f318b = r32;
        return;
    }

    @Override // C4.a
    public final void d(Context r38, AttributeSet r39, float r40) {
        kotlin.jvm.internal.l.g(r38, "context");
        this.f5921b = new WeakReference(r38);
        List r6 = C1553s.f14914a;
        TypedArray r7 = r38.obtainStyledAttributes(r39, x.f5954a, 0, 0);
        kotlin.jvm.internal.l.f(r7, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        boolean r8 = r7.getBoolean(91, false);     // Catch: Throwable -> L21
        int r9 = r7.getInt(54, -1);     // Catch: Throwable -> L21
        if (r9 == 0) goto L32;
        if (r9 == 1) goto L16;
        ImageHolder.Companion r32 = ImageHolder.Companion;     // Catch: Throwable -> L21
        ImageHolder r14 = r32.from(R.drawable.mapbox_user_icon);     // Catch: Throwable -> L21
        if (r8 == false) goto L10;
        ImageHolder r62 = r32.from(R.drawable.mapbox_user_bearing_icon);     // Catch: Throwable -> L21
    L9:
        ImageHolder r15 = r62;
        if (r8 == false) goto L14;
        ImageHolder r33 = r32.from(R.drawable.mapbox_user_stroke_icon);     // Catch: Throwable -> L21
    L15:
        C4.g r22 = new C4.e(r14, r15, r33, null, 1.0f);     // Catch: Throwable -> L21
    L54:
        S4.d r23 = D5.b.c(r22, new S4.a(r7, r40, r8));     // Catch: Throwable -> L21
        r7.recycle();
        this.f5931q = r23;
        if (h().f6753a == true) goto L58;
        return;
    L58:
        if (this.f5923d != null) goto L74;
        Context r02 = r38.getApplicationContext();
        kotlin.jvm.internal.l.f(r02, "context.applicationContext");
        v1 r24 = new v1(r02, 1);
        S4.d r03 = h();
        if (r03.f6762o == false) goto L62;
        C4.s r11 = r03.f6763p;
    L63:
        ((S) r24.f13960d).g(r11);
        this.f5923d = r24;
        return;
    L62:
        r11 = null;
        goto L63
    L74:
        return;
    L14:
        r33 = r32.from(R.drawable.mapbox_user_icon_shadow);     // Catch: Throwable -> L21
        goto L15
    L10:
        r62 = r32.from(R.drawable.mapbox_user_stroke_icon);     // Catch: Throwable -> L21
        goto L9
    L16:
        String r142 = r7.getString(86);     // Catch: Throwable -> L21
        if (r142 == null) goto L31;
        List r152 = AbstractC1546l.e0(new Float[]{Float.valueOf(r7.getFloat(89, 0.0f)), Float.valueOf(r7.getFloat(88, 0.0f))});     // Catch: Throwable -> L21
        float r16 = r7.getFloat(71, 1.0f);     // Catch: Throwable -> L21
        List r92 = AbstractC1546l.e0(new Float[]{Float.valueOf(r7.getFloat(80, 1.0f)), Float.valueOf(r7.getFloat(81, 1.0f)), Float.valueOf(r7.getFloat(82, 1.0f))});     // Catch: Throwable -> L21
        String r18 = r7.getString(78);     // Catch: Throwable -> L21
        List r10 = AbstractC1546l.e0(new Float[]{Float.valueOf(r7.getFloat(84, 0.0f)), Float.valueOf(r7.getFloat(83, 0.0f)), Float.valueOf(r7.getFloat(85, 0.0f))});     // Catch: Throwable -> L21
        List r25 = AbstractC1546l.e0(new Float[]{Float.valueOf(r7.getFloat(75, 0.0f)), Float.valueOf(r7.getFloat(76, 0.0f)), Float.valueOf(r7.getFloat(77, 90.0f))});     // Catch: Throwable -> L21
        boolean r21 = r7.getBoolean(61, true);     // Catch: Throwable -> L21
        boolean r222 = r7.getBoolean(73, true);     // Catch: Throwable -> L21
        int r232 = AbstractC1756i.f(2)[r7.getInt(79, 1)];     // Catch: Throwable -> L21
        float r242 = r7.getFloat(69, 1.0f);     // Catch: Throwable -> L21
        String r252 = r7.getString(70);     // Catch: Throwable -> L21
        String r26 = r7.getString(72);     // Catch: Throwable -> L21
        String r27 = r7.getString(74);     // Catch: Throwable -> L21
        int r28 = r7.getColor(62, Color.parseColor("#ffffff"));     // Catch: Throwable -> L21
        String r29 = r7.getString(63);     // Catch: Throwable -> L21
        float r30 = r7.getFloat(64, 0.0f);     // Catch: Throwable -> L21
        String r31 = r7.getString(65);     // Catch: Throwable -> L21
        String[] r34 = r7.getResources().getStringArray(r7.getResourceId(60, 0));     // Catch: Throwable -> L21 Exception -> L23
        kotlin.jvm.internal.l.f(r34, "typedArray.resources.get…k3DMaterialOverrides, 0))");     // Catch: Throwable -> L21 Exception -> L23
        List r322 = AbstractC1544j.k0(r34);     // Catch: Throwable -> L21 Exception -> L23
    L68:
        String[] r35 = r7.getResources().getStringArray(r7.getResourceId(87, 0));     // Catch: Throwable -> L21 Exception -> L67
        kotlin.jvm.internal.l.f(r35, "typedArray.resources.get…nPuck3DNodeOverrides, 0))");     // Catch: Throwable -> L21 Exception -> L67
        r6 = AbstractC1544j.k0(r35);     // Catch: Throwable -> L21 Exception -> L67
    L25:
        List r332 = r6;
        int r342 = AbstractC1756i.f(2)[r7.getInt(68, 1)];     // Catch: Throwable -> L21
        String r36 = r7.getString(66);     // Catch: Throwable -> L21
        if (r36 != null) goto L29;
        r36 = "default";
    L29:
        r22 = new C4.f(r142, r152, r16, r92, r18, r10, r25, r21, r222, r232, r242, r252, r26, r27, r28, r29, r30, r31, r322, r332, r342, r36, r7.getString(67));     // Catch: Throwable -> L21
    L23:
        r322 = r6;
        goto L68
    L31:
        throw new IllegalArgumentException("model-uri must be specified in order to use 3d location puck.");     // Catch: Throwable -> L21
    L32:
        int r210 = r7.getResourceId(59, -1);     // Catch: Throwable -> L21
        Integer r37 = Integer.valueOf(r210);     // Catch: Throwable -> L21
        if (r210 != (-1)) goto L36;
        r37 = null;
    L36:
        if (r37 == null) goto L38;
        ImageHolder r12 = ImageHolder.Companion.from(r37.intValue());     // Catch: Throwable -> L21
    L39:
        int r211 = r7.getResourceId(55, -1);     // Catch: Throwable -> L21
        Integer r310 = Integer.valueOf(r211);     // Catch: Throwable -> L21
        if (r211 != (-1)) goto L43;
        r310 = null;
    L43:
        if (r310 == null) goto L45;
        ImageHolder r13 = ImageHolder.Companion.from(r310.intValue());     // Catch: Throwable -> L21
    L46:
        int r212 = r7.getResourceId(58, -1);     // Catch: Throwable -> L21
        Integer r311 = Integer.valueOf(r212);     // Catch: Throwable -> L21
        if (r212 != (-1)) goto L50;
        r311 = null;
    L50:
        if (r311 == null) goto L52;
        ImageHolder r143 = ImageHolder.Companion.from(r311.intValue());     // Catch: Throwable -> L21
    L53:
        r22 = new C4.e(r12, r13, r143, r7.getString(57), r7.getFloat(56, 1.0f));     // Catch: Throwable -> L21
        goto L54
    L52:
        r143 = null;
        goto L53
    L45:
        r13 = null;
        goto L46
    L38:
        r12 = null;
    L21:
        th = move-exception;
        r7.recycle();
        throw th;
    }

    @Override // C4.l
    public final void e(C4.k r12) {
        this.f5920a = r12;
    }

    public final S4.d h() {
        S4.d r02 = this.f5931q;
        if (r02 == null) goto L5;
        return r02;
    L5:
        kotlin.jvm.internal.l.l("internalSettings");
        throw null;
    }

    @Override // C4.d
    public final void onStart() {
        boolean r22 = false;
        if (h().f6753a == false) goto L89;
        C4.k r32 = this.f5920a;
        if (r32 == null) goto L87;
        v r6 = this.f5922c;
        if (r6 != null) goto L9;
    L13:
        v r62 = this.f5922c;
        MapboxMap r33 = r32.f1000h;
        if (r62 != null) goto L24;
        S4.d r9 = h();
        WeakReference r10 = this.f5921b;
        if (r10 == null) goto L22;
        C4.k r11 = this.f5920a;
        if (r11 == null) goto L20;
        S4.d r52 = h();
        S4.d r8 = h();
        kotlin.jvm.internal.l.g(r33, "style");
        O r12 = new O(9, r22);
        r12.f318b = r33;
        r12.f319c = r52.f6760m;
        r12.f320d = r8.f6761n;
        float r53 = r33.getPixelRatio();
        o r14 = this.f5928n;
        kotlin.jvm.internal.l.g(r14, "indicatorPositionChangedListener");
        p r15 = this.f5929o;
        kotlin.jvm.internal.l.g(r15, "indicatorBearingChangedListener");
        q r23 = this.f5930p;
        kotlin.jvm.internal.l.g(r23, "indicatorAccuracyRadiusChangedListener");
        C0092q r13 = new C0092q(5);
        r13.f649c = new R4.f(r15);
        r13.f648b = new R4.g(r14);
        r13.f650d = new R4.c(r23);
        r13.f651e = new R4.h(r53);
        this.f5922c = new v(r9, r10, r11, r12, r13);
        goto L24
    L20:
        kotlin.jvm.internal.l.l("delegateProvider");
        throw null;
    L22:
        kotlin.jvm.internal.l.l("weakContext");
        throw null;
    L24:
        v r24 = this.f5922c;
        if (r24 == null) goto L71;
        kotlin.jvm.internal.l.g(r33, "style");
        t r54 = r24.f5947m;
        if (r54.e() == true) goto L71;
        u r63 = r24.g;
        C0092q r7 = r24.f5940d;
        u r92 = r24.f5944i;
        kotlin.jvm.internal.l.g(r92, "onBearingUpdated");
        u r102 = r24.f5946l;
        kotlin.jvm.internal.l.g(r102, "onAccuracyRadiusUpdated");
        R4.g r82 = (R4.g) r7.f648b;
        r82.getClass();
        if (kotlin.jvm.internal.l.c(r82.f6280a, r63) == true) goto L31;
        r82.f6280a = r63;
    L31:
        R4.f r64 = (R4.f) r7.f649c;
        r64.getClass();
        if (kotlin.jvm.internal.l.c(r64.f6280a, r92) == true) goto L34;
        r64.f6280a = r92;
    L34:
        R4.c r93 = (R4.c) r7.f650d;
        r93.getClass();
        if (kotlin.jvm.internal.l.c(r93.f6280a, r102) == true) goto L37;
        r93.f6280a = r102;
    L37:
        r64.f6282c = r54;
        r82.f6282c = r54;
        R4.h r65 = (R4.h) r7.f651e;
        r65.getClass();
        r65.f6282c = r54;
        r93.f6282c = r54;
        S4.d r72 = r24.f5937a;
        boolean r83 = r72.f6754b;
        r65.f6283d = r83;
        r65.f6289l = r72.f6756d;
        r65.f6290m = r72.f6755c;
        if (r83 == false) goto L40;
        r65.f();
    L41:
        boolean r66 = r72.f6757e;
        r93.f6283d = r66;
        r93.f6275l = r72.f6758f;
        r93.f6276m = r72.f6759l;
        Point r84 = r24.f5942f;
        if (r84 == null) goto L44;
        char r103 = 0;
        r24.c(new Point[]{r84});
    L45:
        double[] r112 = new double[1];
        r112[r103] = r24.f5943h;
        v.b(r24, r112, 2);
        r54.f(r24.f5939c);
        r54.n(r33);
        C4.g r34 = r72.f6765r;
        if ((r34 instanceof C4.e) == false) goto L49;
        String r35 = ((C4.e) r34).f964d;
    L51:
        if (r35 == null) goto L62;
        Expected<String, Value> r36 = Value.fromJson(r35);
        kotlin.jvm.internal.l.f(r36, "fromJson(it)");
        String r85 = r36.getError();
        if (r85 != null) goto L60;
        Value r37 = r36.getValue();
        if (r37 == null) goto L58;
        r54.d(r37);
        goto L62
    L58:
        throw new MapboxLocationComponentException("Error in parsing expression.");
    L60:
        throw new MapboxLocationComponentException(r85);
    L62:
        if (r24.f5942f != null) goto L64;
    L66:
        r24.f5941e = true;
        r54.s();
    L67:
        if (r66 == false) goto L71;
        r24.d(new double[]{r24.f5945k});
        goto L71
    L64:
        if (r72.f6753a == false) goto L66;
        r24.f5941e = false;
        r24.f5947m.a();
        goto L67
    L49:
        if ((r34 instanceof C4.f) == false) goto L70;
        r35 = ((C4.f) r34).f972e;
        goto L51
    L70:
        throw new I0.f();
    L44:
        r103 = 0;
        goto L45
    L40:
        r65.b();
    L71:
        v r25 = this.f5922c;
        if (r25 == null) goto L76;
        R4.h r26 = (R4.h) r25.f5940d.f651e;
        if (r26.f6283d == false) goto L76;
        r26.f();
    L76:
        v1 r27 = this.f5923d;
        if (r27 == null) goto L86;
        LocationError r38 = (LocationError) r27.f13959c;
        if (r38 != null) goto L81;
        InterfaceC0302j0 r28 = (InterfaceC0302j0) ((ConcurrentHashMap) r27.g).put(this, F.x(F.b(AbstractC0984a.M(new C0306l0(null), (M5.d) r27.f13958b)), null, new j(r27, this, null), 3));
        if (r28 == null) goto L86;
        r28.cancel(null);
        goto L86
    L81:
        if (this.f5922c == null) goto L86;
        MapboxLogger.logW("LocationPuckManager", "Location error: " + r38);
    L86:
        this.f5924e = true;
        return;
    L9:
        if (r6.f5947m.e() != true) goto L13;
        if (this.f5924e == false) goto L13;
        return;
    L87:
        kotlin.jvm.internal.l.l("delegateProvider");
        throw null;
    }

    @Override // C4.d
    public final void onStop() {
        this.f5924e = false;
        v r02 = this.f5922c;
        if (r02 == null) goto L5;
        C0092q r03 = r02.f5940d;
        ((R4.f) r03.f649c).b();
        ((R4.g) r03.f648b).b();
        ((R4.h) r03.f651e).b();
        ((R4.c) r03.f650d).b();
    L5:
        v1 r04 = this.f5923d;
        if (r04 == null) goto L11;
        InterfaceC0302j0 r05 = (InterfaceC0302j0) ((ConcurrentHashMap) r04.g).remove(this);
        if (r05 == null) goto L12;
        r05.cancel(null);
        return;
    L12:
        return;
    }

    @Override // C4.l
    public final void g() {
    }

    @Override // C4.l
    public final void initialize() {
    }
}
