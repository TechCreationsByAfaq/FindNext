package H4;

import B3.C0093s;
import C4.k;
import C4.t;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mapbox.maps.MapView;
import com.mapbox.maps.attribution.AttributionParser;
import com.mapbox.maps.geofencing.MapGeofencingConsent;
import com.neartrack.familygps.R;
import i.C1154c;
import i.DialogInterfaceC1157f;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.l;
import p5.AbstractC1545k;
import p5.C1553s;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class g implements View.OnClickListener, t, C4.d {

    /* renamed from: a, reason: collision with root package name */
    public final B5.c f2816a;

    /* renamed from: b, reason: collision with root package name */
    public h f2817b;

    /* renamed from: c, reason: collision with root package name */
    public C4.h f2818c;

    /* renamed from: d, reason: collision with root package name */
    public e f2819d;

    /* renamed from: e, reason: collision with root package name */
    public I4.c f2820e;

    public g() {
        this.f2816a = f.f2813b;
        this.f2820e = AbstractC1693g.d(f.f2814c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // C4.t
    public final void c(View r22) {
        l.g(r22, "view");
        if ((r22 instanceof h) == false) goto L5;
        h r23 = (h) r22;
    L6:
        if (r23 == null) goto L10;
        this.f2817b = r23;
        ((i) r23).setViewOnClickListener(this);
        return;
    L10:
        throw new IllegalArgumentException("The provided view needs to implement AttributionView");
    L5:
        r23 = null;
        goto L6
    }

    @Override // C4.l
    public final void e(k r12) {
        this.f2818c = (C4.h) r12.f998e.getValue();
    }

    @Override // C4.t
    public final View f(MapView r52, AttributeSet r6, float r7) {
        l.g(r52, "mapView");
        Context r02 = r52.getContext();
        l.f(r02, "mapView.context");
        TypedArray r62 = r02.obtainStyledAttributes(r6, j.f2821a, 0, 0);
        l.f(r62, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        I4.c r72 = AbstractC1693g.d(new I4.a(r62, r7, 0));     // Catch: Throwable -> L6
        r62.recycle();
        this.f2820e = r72;
        Context r73 = r52.getContext();
        l.f(r73, "mapView.context");
        this.f2819d = new e(r73);
        Context r53 = r52.getContext();
        l.f(r53, "mapView.context");
        return (View) this.f2816a.invoke(r53);
    L6:
        th = move-exception;
        r62.recycle();
        throw th;
    }

    @Override // C4.l
    public final void initialize() {
        h r02 = this.f2817b;
        if (r02 == null) goto L22;
        i r03 = (i) r02;
        r03.setGravity(this.f2820e.f3015c);
        h r04 = this.f2817b;
        if (r04 == null) goto L20;
        i r05 = (i) r04;
        r05.setEnable(this.f2820e.f3013a);
        h r06 = this.f2817b;
        if (r06 == null) goto L18;
        i r07 = (i) r06;
        r07.setIconColor(this.f2820e.f3014b);
        h r08 = this.f2817b;
        if (r08 == null) goto L16;
        I4.c r32 = this.f2820e;
        int r42 = (int) r32.f3016d;
        int r52 = (int) r32.f3017e;
        int r6 = (int) r32.f3018f;
        int r33 = (int) r32.f3019l;
        ViewGroup.LayoutParams r09 = ((i) r08).getLayoutParams();
        l.e(r09, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r010 = (FrameLayout.LayoutParams) r09;
        r010.setMargins(r42, r52, r6, r33);
        r010.setMarginStart(r42);
        r010.setMarginEnd(r6);
        h r011 = this.f2817b;
        if (r011 == null) goto L14;
        r011.requestLayout();
        return;
    L14:
        l.l("attributionView");
        throw null;
    L16:
        l.l("attributionView");
        throw null;
    L18:
        l.l("attributionView");
        throw null;
    L20:
        l.l("attributionView");
        throw null;
    L22:
        l.l("attributionView");
        throw null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r8) {
        if (this.f2820e.f3020m == true) goto L5;
        return;
    L5:
        e r82 = this.f2819d;
        if (r82 == null) goto L21;
        C4.h r12 = this.f2818c;
        if (r12 == null) goto L19;
        r82.f2810f = r12;
        r82.f2811l = r12.f990b;
        MapGeofencingConsent r22 = r12.f991c;
        r82.f2812m = r22;
        boolean r23 = r22.shouldShowConsent();
        Context r32 = r82.f2805a;
        boolean r42 = false;
        Object[] r13 = r12.f989a.getAttributions().toArray(new String[0]);
        l.e(r13, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] r14 = (String[]) r13;
        r82.f2806b = AbstractC1545k.J0(new AttributionParser.Options(r32).withCopyrightSign(true).withImproveMap(true).withTelemetryAttribution(true).withMapboxAttribution(true).withMapboxPrivacyPolicy(true).withMapboxGeofencingConsent(r23).withAttributionData((String[]) Arrays.copyOf(r14, r14.length)).withExtraAttributions(C1553s.f14914a).build().getAttributions());
        if ((r32 instanceof Activity) == false) goto L12;
        r42 = ((Activity) r32).isFinishing();
    L12:
        if (r42 == true) goto L18;
        List r15 = r82.f2806b;
        if (r15 == null) goto L16;
        C0093s r02 = r82.a();
        C1154c r24 = (C1154c) r02.f658c;
        r24.f12330d = r24.f12327a.getText(R.string.mapbox_attributionsDialogTitle);
        r24.f12338n = new d(r32, r15);
        r24.f12339o = r82;
        DialogInterfaceC1157f r03 = r02.c();
        r03.show();
        r82.f2807c = r03;
        return;
    L16:
        l.l("attributionList");
        throw null;
    L18:
        return;
    L19:
        l.l("mapAttributionDelegate");
        throw null;
    L21:
        l.l("dialogManager");
        throw null;
    }

    @Override // C4.d
    public final void onStop() {
        e r02 = this.f2819d;
        DialogInterfaceC1157f r12 = null;
        if (r02 == null) goto L28;
        DialogInterfaceC1157f r22 = r02.f2807c;
        if (r22 != null) goto L7;
    L12:
        DialogInterfaceC1157f r23 = r02.f2808d;
        if (r23 != null) goto L15;
    L20:
        DialogInterfaceC1157f r03 = r02.f2809e;
        if (r03 != null) goto L23;
        return;
    L23:
        if (r03.isShowing() == false) goto L25;
        r12 = r03;
    L25:
        if (r12 == null) goto L31;
        r12.dismiss();
        return;
    L31:
        return;
    L15:
        if (r23.isShowing() == true) goto L18;
        r23 = null;
    L18:
        if (r23 == null) goto L20;
        r23.dismiss();
        goto L20
    L7:
        if (r22.isShowing() == true) goto L10;
        r22 = null;
    L10:
        if (r22 == null) goto L12;
        r22.dismiss();
        goto L12
    L28:
        l.l("dialogManager");
        throw null;
    }

    @Override // C4.l
    public final void g() {
    }

    @Override // C4.d
    public final void onStart() {
    }
}
