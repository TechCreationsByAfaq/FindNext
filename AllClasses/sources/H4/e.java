package H4;

import B3.C0093s;
import B3.C0098x;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.widget.Toast;
import com.mapbox.common.MapboxOptions;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.geofencing.MapGeofencingConsent;
import com.mapbox.maps.module.MapTelemetry;
import com.neartrack.familygps.R;
import h.AbstractC1133a;
import i.C1154c;
import i.DialogInterfaceC1157f;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class e implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2805a;

    /* renamed from: b, reason: collision with root package name */
    public List f2806b;

    /* renamed from: c, reason: collision with root package name */
    public DialogInterfaceC1157f f2807c;

    /* renamed from: d, reason: collision with root package name */
    public DialogInterfaceC1157f f2808d;

    /* renamed from: e, reason: collision with root package name */
    public DialogInterfaceC1157f f2809e;

    /* renamed from: f, reason: collision with root package name */
    public C4.h f2810f;

    /* renamed from: l, reason: collision with root package name */
    public MapTelemetry f2811l;

    /* renamed from: m, reason: collision with root package name */
    public MapGeofencingConsent f2812m;

    public e(Context r12) {
        this.f2805a = r12;
    }

    public final C0093s a() {
        int[] r02 = AbstractC1133a.j;
        Context r12 = this.f2805a;
        TypedArray r03 = r12.obtainStyledAttributes(r02);
        l.f(r03, "context.obtainStyledAttr…styleable.AppCompatTheme)");
        boolean r22 = r03.hasValue(117);     // Catch: Throwable -> L5
    L6:
        if (r22 == false) goto L8;
        C0093s r23 = new C0093s(r12);
    L9:
        r03.recycle();
        return r23;
    L8:
        r23 = new C0093s(new m.c(r12, R.style.Theme_AppCompat_DayNight_Dialog_Alert));
    L5:
        r22 = false;
        goto L6
    }

    public final void b(String r52) {
        Context r02 = this.f2805a;
        Intent r22 = new Intent("android.intent.action.VIEW");     // Catch: Throwable -> L5 ActivityNotFoundException -> L7
        r22.setData(Uri.parse(r52));     // Catch: Throwable -> L5 ActivityNotFoundException -> L7
        r02.startActivity(r22);     // Catch: Throwable -> L5 ActivityNotFoundException -> L7
    L12:
        return;
    L7:
        Toast.makeText(r02, R.string.mapbox_attributionErrorNoBrowser, 1).show();
        return;
    L5:
        th = move-exception;
        Toast.makeText(r02, th.getLocalizedMessage(), 1).show();
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [H4.b] */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r8, int r9) {
        l.g(r8, "dialog");
        List r82 = this.f2806b;
        if (r82 == null) goto L36;
        a r83 = (a) r82.get(r9);
        String r92 = r83.f2798b;
        if (r92.equals("https://www.mapbox.com/telemetry/") == false) goto L7;
        C0093s r84 = a();
        C1154c r93 = (C1154c) r84.f658c;
        r93.f12330d = r93.f12327a.getText(R.string.mapbox_attributionTelemetryTitle);
        r93.f12332f = r93.f12327a.getText(R.string.mapbox_attributionTelemetryMessage);
        final int r12 = 0;
        DialogInterface.OnClickListener r02 = new b(this, r12);
        r93.g = r93.f12327a.getText(R.string.mapbox_attributionTelemetryPositive);
        r93.f12333h = r02;
        final int r13 = 1;
        ?? r03 = new b(this, r13);
        r93.f12335k = r93.f12327a.getText(R.string.mapbox_attributionTelemetryNeutral);
        r93.f12336l = r03;
        final int r14 = 2;
        DialogInterface.OnClickListener r04 = new b(this, r14);
        r93.f12334i = r93.f12327a.getText(R.string.mapbox_attributionTelemetryNegative);
        r93.j = r04;
        DialogInterfaceC1157f r85 = r84.c();
        r85.show();
        this.f2808d = r85;
        return;
    L7:
        boolean r05 = false;
        if (r92.equals("geofencing_url_marker") == false) goto L19;
        C0093s r86 = a();
        C1154c r94 = (C1154c) r86.f658c;
        r94.f12330d = r94.f12327a.getText(R.string.mapbox_attributionGeofencingTitle);
        r94.f12332f = r94.f12327a.getText(R.string.mapbox_attributionGeofencingMessage);
        MapGeofencingConsent r15 = this.f2812m;
        if (r15 == null) goto L12;
        r05 = r15.getUserConsent();
    L12:
        if (r05 == false) goto L14;
        int r16 = R.string.mapbox_attributionGeofencingConsentedPositive;
    L15:
        if (r05 == false) goto L17;
        int r06 = R.string.mapbox_attributionGeofencingConsentedNegative;
    L18:
        final C0098x r22 = new C0098x(3);
        final int r42 = 0;
        DialogInterface.OnClickListener r32 = new c(this, r22, r42);
        r94.g = r94.f12327a.getText(r16);
        r94.f12333h = r32;
        final int r33 = 1;
        DialogInterface.OnClickListener r17 = new c(this, r22, r33);
        r94.f12334i = r94.f12327a.getText(r06);
        r94.j = r17;
        DialogInterfaceC1157f r87 = r86.c();
        r87.show();
        this.f2809e = r87;
        return;
    L17:
        r06 = R.string.mapbox_attributionGeofencingRevokedNegative;
        goto L18
    L14:
        r16 = R.string.mapbox_attributionGeofencingRevokedPositive;
        goto L15
    L19:
        C4.h r95 = this.f2810f;
        String r88 = r83.f2798b;
        if (r95 == null) goto L33;
        if (K5.f.l0(r88, "feedback", false) == false) goto L33;
        Context r89 = this.f2805a;
        Uri.Builder r07 = Uri.parse("https://apps.mapbox.com/feedback").buildUpon();
        MapboxMap r96 = r95.f989a;
        CameraState r18 = r96.getCameraState();
        Point r23 = r18.getCenter();
        r07.encodedFragment("/" + r23.longitude() + '/' + r23.latitude() + '/' + r18.getZoom() + '/' + r18.getBearing() + '/' + r18.getPitch());
        String r810 = r89.getApplicationContext().getPackageName();
        if (r810 == null) goto L26;
        r07.appendQueryParameter("referrer", r810);
    L26:
        r07.appendQueryParameter("access_token", MapboxOptions.getAccessToken());
        Style r811 = r96.getStyle();
        if (r811 == null) goto L31;
        Pattern r97 = Pattern.compile("^(.*://[^:^/]*)/(.*)/(.*)");
        l.f(r97, "compile(MAP_FEEDBACK_STYLE_URI_REGEX)");
        Matcher r812 = r97.matcher(r811.getStyleURI());
        l.f(r812, "pattern.matcher(it.styleURI)");
        if (r812.find() == false) goto L31;
        String r98 = r812.group(2);
        r07.appendQueryParameter("owner", r98).appendQueryParameter("id", r812.group(3));
    L31:
        r88 = r07.build().toString();
        l.f(r88, "builder.build().toString()");
    L33:
        if (r88.length() <= 0) goto L40;
        b(r88);
        return;
    L40:
        return;
    L36:
        l.l("attributionList");
        throw null;
    }
}
