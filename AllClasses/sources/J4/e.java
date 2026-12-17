package J4;

import C4.i;
import C4.k;
import C4.t;
import D4.h;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mapbox.geojson.Point;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ImageHolder;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.l;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class e implements t, i, C4.d {

    /* renamed from: a, reason: collision with root package name */
    public final B5.c f3118a;

    /* renamed from: b, reason: collision with root package name */
    public final ValueAnimator f3119b;

    /* renamed from: c, reason: collision with root package name */
    public a f3120c;

    /* renamed from: d, reason: collision with root package name */
    public MapboxMap f3121d;

    /* renamed from: e, reason: collision with root package name */
    public double f3122e;

    /* renamed from: f, reason: collision with root package name */
    public D4.a f3123f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f3124l;

    /* renamed from: m, reason: collision with root package name */
    public K4.b f3125m;

    /* renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArraySet f3126n;

    public e() {
        int r12 = 1;
        d r22 = d.f3115b;
        ValueAnimator r42 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        l.f(r42, "ofFloat(1f, 0f)");
        this.f3118a = r22;
        this.f3119b = r42;
        d r23 = d.f3116c;
        K4.a r52 = new K4.a();
        r52.f3473a = true;
        r52.f3474b = 8388661;
        r52.f3475c = 4.0f;
        r52.f3476d = 4.0f;
        r52.f3477e = 4.0f;
        r52.f3478f = 4.0f;
        r52.g = 1.0f;
        r52.f3480i = true;
        r52.j = true;
        r52.f3481k = true;
        r23.invoke(r52);
        this.f3125m = new K4.b(r52.f3473a, r52.f3474b, r52.f3475c, r52.f3476d, r52.f3477e, r52.f3478f, r52.g, r52.f3479h, r52.f3480i, r52.j, r52.f3481k, r52.f3482l);
        this.f3126n = new CopyOnWriteArraySet();
        r42.setDuration(500);
        r42.setStartDelay(500);
        r42.addListener(new h(this, r12));
        r42.addUpdateListener(new D4.b(this, r12));
    }

    public final boolean a() {
        if (this.f3125m.f3492o == true) goto L5;
    L18:
        return false;
    L5:
        if (this.f3120c != null) goto L7;
        l.l("compassView");
        throw null;
    L7:
        if (Math.abs(((c) r0).getCompassRotation()) < 359.0d) goto L9;
    L15:
        return true;
    L9:
        if (this.f3120c != null) goto L11;
        l.l("compassView");
        throw null;
    L11:
        if (Math.abs(((c) r0).getCompassRotation()) > 1.0d) goto L18;
        goto L18
    }

    @Override // C4.i
    public final void b(Point r12, EdgeInsets r22, double r32, double r52, double r7) {
        d(r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // C4.t
    public final void c(View r22) {
        l.g(r22, "view");
        if ((r22 instanceof a) == false) goto L5;
        a r23 = (a) r22;
    L6:
        if (r23 == null) goto L10;
        this.f3120c = r23;
        h(false);
        return;
    L10:
        throw new IllegalArgumentException("The provided view needs to implement CompassContract.CompassView");
    L5:
        r23 = null;
        goto L6
    }

    public final void d(double r22) {
        this.f3122e = r22;
        a r02 = this.f3120c;
        if (r02 == null) goto L6;
        c r03 = (c) r02;
        r03.setCompassRotation(-((float) r22));
        h(true);
        return;
    L6:
        l.l("compassView");
        throw null;
    }

    @Override // C4.l
    public final void e(k r32) {
        MapboxMap r02 = r32.f995b;
        this.f3121d = r02;
        this.f3122e = r02.getCameraState().getBearing();
        D4.a r33 = (D4.a) r32.f999f.getPlugin("MAPBOX_CAMERA_PLUGIN_ID");
        if (r33 == null) goto L7;
        this.f3123f = r33;
        return;
    L7:
        throw new C4.b("Can't look up an instance of plugin, is it available on the clazz path and loaded through the map?");
    }

    @Override // C4.t
    public final View f(MapView r22, AttributeSet r23, float r24) {
        l.g(r22, "mapView");
        Context r02 = r22.getContext();
        l.f(r02, "mapView.context");
        TypedArray r42 = r02.obtainStyledAttributes(r23, f.f3127a, 0, 0);
        l.f(r42, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        I4.a r03 = new I4.a(r42, r24, 1);     // Catch: Throwable -> L6
        K4.a r52 = new K4.a();     // Catch: Throwable -> L6
        r52.f3473a = true;     // Catch: Throwable -> L6
        r52.f3474b = 8388661;     // Catch: Throwable -> L6
        r52.f3475c = 4.0f;     // Catch: Throwable -> L6
        r52.f3476d = 4.0f;     // Catch: Throwable -> L6
        r52.f3477e = 4.0f;     // Catch: Throwable -> L6
        r52.f3478f = 4.0f;     // Catch: Throwable -> L6
        r52.g = 1.0f;     // Catch: Throwable -> L6
        r52.f3480i = true;     // Catch: Throwable -> L6
        r52.j = true;     // Catch: Throwable -> L6
        r52.f3481k = true;     // Catch: Throwable -> L6
        r03.invoke(r52);     // Catch: Throwable -> L6
        K4.b r04 = new K4.b(r52.f3473a, r52.f3474b, r52.f3475c, r52.f3476d, r52.f3477e, r52.f3478f, r52.g, r52.f3479h, r52.f3480i, r52.j, r52.f3481k, r52.f3482l);     // Catch: Throwable -> L6
        r42.recycle();
        this.f3125m = r04;
        Context r05 = r22.getContext();
        l.f(r05, "mapView.context");
        Object r06 = this.f3118a.invoke(r05);
        c r25 = (c) r06;
        r25.getClass();
        r25.f3114d = this;
        return (View) r06;
    L6:
        th = move-exception;
        r42.recycle();
        throw th;
    }

    @Override // C4.l
    public final void g() {
        this.f3126n.clear();
        this.f3119b.cancel();
        a r02 = this.f3120c;
        if (r02 == null) goto L6;
        ((c) r02).setCompassEnabled(false);
        return;
    L6:
        l.l("compassView");
        throw null;
    }

    public final void h(boolean r7) {
        a r02 = this.f3120c;
        if (r02 != null) goto L5;
        l.l("compassView");
        throw null;
    L5:
        if (((c) r02).isEnabled() == true) goto L7;
        return;
    L7:
        boolean r03 = a();
        ValueAnimator r42 = this.f3119b;
        if (r03 == true) goto L10;
        this.f3124l = false;
        r42.cancel();
        a r72 = this.f3120c;
        if (r72 == null) goto L32;
        ((c) r72).setCompassVisible(true);
        a r73 = this.f3120c;
        if (r73 == null) goto L30;
        c r74 = (c) r73;
        r74.setCompassAlpha(this.f3125m.f3489l);
        return;
    L30:
        l.l("compassView");
        throw null;
    L32:
        l.l("compassView");
        throw null;
    L10:
        if (this.f3124l == false) goto L12;
        return;
    L12:
        this.f3124l = true;
        if (r7 == false) goto L15;
        r42.start();
        return;
    L15:
        a r75 = this.f3120c;
        if (r75 == null) goto L22;
        ((c) r75).setCompassVisible(false);
        a r76 = this.f3120c;
        if (r76 == null) goto L20;
        ((c) r76).setCompassAlpha(0.0f);
        return;
    L20:
        l.l("compassView");
        throw null;
    L22:
        l.l("compassView");
        throw null;
    }

    @Override // C4.l
    public final void initialize() {
        K4.b r12 = this.f3125m;
        boolean r15 = r12.f3483a;
        boolean r13 = r12.f3493p;
        ImageHolder r122 = r12.f3494q;
        this.f3125m = new K4.b(r15, r12.f3484b, r12.f3485c, r12.f3486d, r12.f3487e, r12.f3488f, r12.f3489l, r12.f3490m, r12.f3491n, r12.f3492o, r13, r122);
        a r14 = this.f3120c;
        if (r14 == null) goto L42;
        ((c) r14).setCompassEnabled(r15);
        d(this.f3122e);
        if (r15 == true) goto L7;
    L17:
        a r16 = this.f3120c;
        if (r16 == null) goto L40;
        ((c) r16).setCompassAlpha(0.0f);
        a r17 = this.f3120c;
        if (r17 == null) goto L38;
        ((c) r17).setCompassVisible(false);
    L22:
        a r18 = this.f3120c;
        if (r18 == null) goto L36;
        c r19 = (c) r18;
        r19.setCompassGravity(this.f3125m.f3484b);
        ImageHolder r22 = this.f3125m.f3494q;
        if (r22 == null) goto L34;
        Context r32 = r19.getContext();
        Bitmap r42 = r22.getBitmap();
        if (r42 == null) goto L29;
        r19.setCompassImage(new BitmapDrawable(r32.getResources(), r42));
    L29:
        Integer r23 = r22.getDrawableId();
        if (r23 == null) goto L34;
        int r24 = r23.intValue();
        if (r24 == (-1)) goto L34;
        Drawable r25 = AbstractC1693g.C(r32, r24);
        l.d(r25);
        r19.setCompassImage(r25);
    L34:
        r19.setCompassRotation(this.f3125m.f3490m);
        r19.setCompassEnabled(this.f3125m.f3483a);
        r19.setCompassAlpha(this.f3125m.f3489l);
        K4.b r26 = this.f3125m;
        int r33 = (int) r26.f3485c;
        int r43 = (int) r26.f3486d;
        int r52 = (int) r26.f3487e;
        int r27 = (int) r26.f3488f;
        ViewGroup.LayoutParams r6 = r19.getLayoutParams();
        l.e(r6, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) r6).setMargins(r33, r43, r52, r27);
        d(this.f3122e);
        r19.requestLayout();
        return;
    L36:
        l.l("compassView");
        throw null;
    L38:
        l.l("compassView");
        throw null;
    L40:
        l.l("compassView");
        throw null;
    L7:
        if (a() == true) goto L17;
        a r110 = this.f3120c;
        if (r110 == null) goto L15;
        c r111 = (c) r110;
        r111.setCompassAlpha(this.f3125m.f3489l);
        a r112 = this.f3120c;
        if (r112 == null) goto L13;
        ((c) r112).setCompassVisible(true);
        goto L22
    L13:
        l.l("compassView");
        throw null;
    L15:
        l.l("compassView");
        throw null;
    L42:
        l.l("compassView");
        throw null;
    }

    @Override // C4.d
    public final void onStart() {
        d(this.f3122e);
    }

    @Override // C4.d
    public final void onStop() {
        this.f3119b.cancel();
    }
}
