package o;

import L5.AbstractC0283a;
import O5.C0377c;
import O5.C0381g;
import O5.InterfaceC0382h;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.location.AccuracyLevel;
import com.mapbox.common.location.DeviceLocationProvider;
import com.mapbox.common.location.IntervalSettings;
import com.mapbox.common.location.LocationError;
import com.mapbox.common.location.LocationErrorCode;
import com.mapbox.common.location.LocationProviderRequest;
import com.mapbox.common.location.LocationService;
import com.mapbox.common.location.LocationServiceFactory;
import com.mapbox.maps.MapboxLogger;
import com.neartrack.familygps.R;
import d4.AbstractC0984a;
import java.util.concurrent.ConcurrentHashMap;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class v1 {

    /* renamed from: a, reason: collision with root package name */
    public Object f13957a;

    /* renamed from: b, reason: collision with root package name */
    public Object f13958b;

    /* renamed from: c, reason: collision with root package name */
    public Object f13959c;

    /* renamed from: d, reason: collision with root package name */
    public Object f13960d;

    /* renamed from: e, reason: collision with root package name */
    public Object f13961e;

    /* renamed from: f, reason: collision with root package name */
    public Object f13962f;
    public Object g;

    public v1(Context r21, int r22) {
        switch(r22) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        WindowManager.LayoutParams r23 = new WindowManager.LayoutParams();
        this.f13960d = r23;
        this.f13961e = new Rect();
        this.f13962f = new int[2];
        this.g = new int[2];
        this.f13957a = r21;
        View r12 = LayoutInflater.from(r21).inflate(R.layout.abc_tooltip, null);
        this.f13958b = r12;
        this.f13959c = (TextView) r12.findViewById(R.id.message);
        r23.setTitle(v1.class.getSimpleName());
        r23.packageName = r21.getPackageName();
        r23.type = 1002;
        r23.width = -2;
        r23.height = -2;
        r23.format = -3;
        r23.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        r23.flags = 24;
        return;
    L6:
        Context r42 = r21.getApplicationContext();
        kotlin.jvm.internal.l.f(r42, "context.applicationContext");
        Q4.n r24 = new Q4.n(r42);
        LocationService r43 = LocationServiceFactory.getOrCreate();
        kotlin.jvm.internal.l.f(r43, "getOrCreate()");
        S5.e r52 = L5.P.f3565a;
        M5.d r53 = Q5.m.f5990a.f4068d;
        kotlin.jvm.internal.l.g(r53, "mainCoroutineDispatcher");
        this.f13957a = r24;
        this.f13958b = r53;
        Q5.c r25 = L5.F.b(AbstractC0984a.M(L5.F.c(), r53));
        this.f13960d = O5.H.b(C4.s.f1013b);
        C0377c r54 = O5.H.f(new Q4.l(this, null));
        O5.O r8 = O5.L.a(1);
        O5.K r55 = O5.H.g(r54);
        O5.G r13 = O5.H.a(1, r55.f4657a, (N5.a) r55.f4659c);
        C.y r18 = O5.H.f4648a;
        InterfaceC0382h r9 = (InterfaceC0382h) r55.f4658b;
        C0381g r14 = O5.L.f4661a;
        if (r8.equals(r14) == false) goto L10;
        L5.E r7 = L5.E.f3536a;
    L9:
        L5.E r15 = r7;
        O5.y r122 = new O5.y(r8, r9, r13, r18, null);
        InterfaceC1696j r56 = L5.F.y(r25, (InterfaceC1696j) r55.f4660d);
        L5.E r72 = L5.E.f3537b;
        if (r15 != r72) goto L14;
        AbstractC0283a r82 = new L5.w0(r56, r122);
    L15:
        r82.Z(r15, r82, r122);
        this.f13961e = new O5.B(r13);
        this.g = new ConcurrentHashMap();
        Expected<LocationError, DeviceLocationProvider> r16 = r43.getDeviceLocationProvider(new LocationProviderRequest.Builder().accuracy(AccuracyLevel.HIGH).interval(new IntervalSettings.Builder().minimumInterval(1000L).interval(1000L).build()).displacement(Float.valueOf(0.1f)).build());
        if (r16.isValue() == false) goto L26;
        Context r32 = r21.getApplicationContext();
        DeviceLocationProvider r17 = r16.getValue();
        kotlin.jvm.internal.l.d(r17);
        C0377c r19 = O5.H.f(new Q4.a(r32, r17, this, null));
        O5.O r152 = O5.L.a(1);
        O5.K r110 = O5.H.g(r19);
        O5.G r33 = O5.H.a(1, r110.f4657a, (N5.a) r110.f4659c);
        InterfaceC0382h r162 = (InterfaceC0382h) r110.f4658b;
        if (r152.equals(r14) == false) goto L20;
        L5.E r44 = L5.E.f3536a;
    L21:
        O5.y r57 = new O5.y(r152, r162, r33, r18, null);
        InterfaceC1696j r111 = L5.F.y(r25, (InterfaceC1696j) r110.f4660d);
        if (r44 != r72) goto L24;
        AbstractC0283a r26 = new L5.w0(r111, r57);
    L25:
        r26.Z(r44, r26, r57);
        Object r112 = new O5.B(r33);
    L27:
        this.f13962f = r112;
        return;
    L24:
        r26 = new L5.D0(r111, true);
        goto L25
    L20:
        r44 = L5.E.f3539d;
        goto L21
    L26:
        LocationError r113 = r16.getError();
        kotlin.jvm.internal.l.d(r113);
        MapboxLogger.logE("MapboxLocationProvider", "LocationService error: " + r113);
        this.f13959c = new LocationError(LocationErrorCode.NOT_AVAILABLE, "LiveTrackingClient not available");
        r112 = C0381g.f4699b;
        goto L27
    L14:
        r82 = new L5.D0(r56, true);
        goto L15
    L10:
        r7 = L5.E.f3539d;
        goto L9
    }
}
