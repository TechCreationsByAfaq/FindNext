package com.mapbox.common.location;

import B3.C0091p;
import B3.C0098x;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Parcelable;
import com.google.android.gms.common.internal.AbstractC0871f;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.Task;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.Cancelable;
import com.mapbox.common.FeatureTelemetryCounter;
import com.mapbox.common.MapboxCommonLogger;
import com.mapbox.common.location.BaseDeviceLocationProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;
import p5.AbstractC1547m;
import p5.C1553s;
import v.AbstractC1816w;
import y2.InterfaceC1961b;

/* loaded from: classes.dex */
public final class GoogleDeviceLocationProvider extends BaseDeviceLocationProvider {
    public static final Companion Companion = null;
    private static final String TAG = "GoogleDeviceLocationProvider";
    private HandlerThread fusedLocationClientHandlerThread;
    private ProxyGoogleFusedLocationProviderClient fusedLocationProviderClient;
    private final GoogleDeviceLocationProvider$locationCallback$1 locationCallback;
    private final int persistentId;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final boolean isAvailable() {
            if (LocationServiceUtils.getGooglePlayServicesBundled() == true) goto L5;
        L9:
            return false;
        L5:
            if (ProxyGoogleFusedLocationProviderClient.Companion.getAvailable$common_release() == false) goto L9;
            if (GoogleDeviceLocationProviderKt.getGooglePlayServicesHelper().isGooglePlayServicesReady() == false) goto L9;
            return true;
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

        static {
            int[] r02 = new int[PermissionStatus.values().length];
            r02[PermissionStatus.FOREGROUND.ordinal()] = 1;     // Catch: NoSuchFieldError -> L15
        L26:
            r02[PermissionStatus.GRANTED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L16
        L34:
            r02[PermissionStatus.BACKGROUND.ordinal()] = 3;     // Catch: NoSuchFieldError -> L17
        L28:
            r02[PermissionStatus.DENIED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L18
        L9:
            $EnumSwitchMapping$0 = r02;
            int[] r03 = new int[BaseDeviceLocationProvider.DeviceLocationProviderMode.values().length];
            r03[BaseDeviceLocationProvider.DeviceLocationProviderMode.CALLBACK.ordinal()] = 1;     // Catch: NoSuchFieldError -> L19
        L30:
            r03[BaseDeviceLocationProvider.DeviceLocationProviderMode.PENDING_INTENT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L20
        L22:
            r03[BaseDeviceLocationProvider.DeviceLocationProviderMode.NONE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L21
        L13:
            $EnumSwitchMapping$1 = r03;
        }
    }

    /* renamed from: com.mapbox.common.location.GoogleDeviceLocationProvider$doStart$1, reason: invalid class name */
    public static final class AnonymousClass1 extends m implements B5.c {
        final /* synthetic */ GoogleDeviceLocationProvider this$0;

        public AnonymousClass1(GoogleDeviceLocationProvider r12) {
            this.this$0 = r12;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((Void) r12);
            return C1514n.f14137a;
        }

        public final void invoke(Void r52) {
            FeatureTelemetryCounter.create("common/location/googleProviderStarted").increment();
            MapboxCommonLogger r53 = MapboxCommonLogger.INSTANCE;
            r53.logD$common_release(GoogleDeviceLocationProvider.TAG, "Location request succeeded state=" + this.this$0.state + " currentMode=" + this.this$0.getCurrentMode());
            GoogleDeviceLocationProvider r02 = this.this$0;
            if (r02.state != BaseDeviceLocationProvider.DeviceLocationProviderState.STARTING) goto L5;
            r02.state = BaseDeviceLocationProvider.DeviceLocationProviderState.STARTED;
            r53.logD$common_release(GoogleDeviceLocationProvider.TAG, "Started location updates with mode " + this.this$0.getCurrentMode());
        L6:
            LocationUpdatesReceiver.Companion.addDeviceLocationProvider$common_release(this.this$0.getPersistentId(), this.this$0);
            return;
        L5:
            r53.logW$common_release(GoogleDeviceLocationProvider.TAG, "Skipped start state change: current state is " + this.this$0.state);
            goto L6
        }
    }

    /* renamed from: com.mapbox.common.location.GoogleDeviceLocationProvider$doStop$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09391 extends m implements B5.c {
        final /* synthetic */ GoogleDeviceLocationProvider this$0;

        public C09391(GoogleDeviceLocationProvider r12) {
            this.this$0 = r12;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((Void) r12);
            return C1514n.f14137a;
        }

        public final void invoke(Void r52) {
            MapboxCommonLogger r53 = MapboxCommonLogger.INSTANCE;
            r53.logD$common_release(GoogleDeviceLocationProvider.TAG, "Location cancellation succeeded state=" + this.this$0.state + " currentMode=" + this.this$0.getCurrentMode());
            GoogleDeviceLocationProvider r02 = this.this$0;
            if (r02.state != BaseDeviceLocationProvider.DeviceLocationProviderState.STOPPING) goto L5;
            GoogleDeviceLocationProvider.access$quitFusedLocationClientHandler(r02);
            this.this$0.setCurrentMode(BaseDeviceLocationProvider.DeviceLocationProviderMode.NONE);
            this.this$0.state = BaseDeviceLocationProvider.DeviceLocationProviderState.STOPPED;
        L6:
            LocationUpdatesReceiver.Companion.removeDeviceLocationProvider$common_release(this.this$0.getPersistentId());
            return;
        L5:
            r53.logD$common_release(GoogleDeviceLocationProvider.TAG, "Skipped stop state change: current state is " + this.this$0.state);
            goto L6
        }
    }

    /* renamed from: com.mapbox.common.location.GoogleDeviceLocationProvider$removeLocationUpdates$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09401 extends m implements B5.c {
        public static final C09401 INSTANCE = null;

        static {
            INSTANCE = new C09401();
        }

        public C09401() {
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((Void) r12);
            return C1514n.f14137a;
        }

        public final void invoke(Void r32) {
            MapboxCommonLogger.INSTANCE.logD$common_release(GoogleDeviceLocationProvider.TAG, "Location update removed");
        }
    }

    /* renamed from: com.mapbox.common.location.GoogleDeviceLocationProvider$requestLocationUpdates$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09411 extends m implements B5.c {
        public static final C09411 INSTANCE = null;

        static {
            INSTANCE = new C09411();
        }

        public C09411() {
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((Void) r12);
            return C1514n.f14137a;
        }

        public final void invoke(Void r32) {
            MapboxCommonLogger.INSTANCE.logD$common_release(GoogleDeviceLocationProvider.TAG, "Location update requested");
        }
    }

    static {
        Companion = new Companion(null);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.mapbox.common.location.GoogleDeviceLocationProvider$locationCallback$1] */
    public GoogleDeviceLocationProvider(Context r32, LocationProviderRequest r42) {
        l.g(r32, "context");
        super(r32, r42);
        this.fusedLocationProviderClient = new ProxyGoogleFusedLocationProviderClient(r32);
        this.locationCallback = new GoogleDeviceLocationProvider$locationCallback$1(this);
        this.persistentId = Objects.hash(new Object[]{DeviceLocationProviderType.GOOGLE_PLAY_SERVICES.name(), String.valueOf(r42)});
    }

    public static final /* synthetic */ void access$quitFusedLocationClientHandler(GoogleDeviceLocationProvider r02) {
        r02.quitFusedLocationClientHandler();
    }

    public static /* synthetic */ void b(PermissionStatus r02, GoogleDeviceLocationProvider r12, Exception r22) {
        doStart$lambda$1(r02, r12, r22);
    }

    public static /* synthetic */ void c(B5.c r02, Object r12) {
        doStart$lambda$0(r02, r12);
    }

    private final Looper createFusedLocationClientHandler() {
        HandlerThread r02 = new HandlerThread("fusedLocationClientHandlerThread");
        this.fusedLocationClientHandlerThread = r02;
        r02.start();
        HandlerThread r03 = this.fusedLocationClientHandlerThread;
        if (r03 != null) goto L7;
        return null;
    L7:
        return r03.getLooper();
    }

    public static /* synthetic */ void d(Exception r02) {
        removeLocationUpdates$lambda$10(r02);
    }

    private static final void doStart$lambda$0(B5.c r12, Object r22) {
        l.g(r12, "$tmp0");
        r12.invoke(r22);
    }

    private static final void doStart$lambda$1(PermissionStatus r32, GoogleDeviceLocationProvider r42, Exception r52) {
        l.g(r32, "$permission");
        l.g(r42, "this$0");
        l.g(r52, "exception");
        MapboxCommonLogger.INSTANCE.logE$common_release(TAG, "Failed to start: " + r52);
        if (r32 != PermissionStatus.DENIED) goto L5;
        FeatureTelemetryCounter.create("common/location/googleProviderNoPermissions").increment();
    L6:
        r42.state = BaseDeviceLocationProvider.DeviceLocationProviderState.STOPPED;
        r42.setCurrentMode(BaseDeviceLocationProvider.DeviceLocationProviderMode.NONE);
        if (r42.getCurrentMode() != BaseDeviceLocationProvider.DeviceLocationProviderMode.CALLBACK) goto L10;
        r42.quitFusedLocationClientHandler();
        return;
    L10:
        return;
    L5:
        FeatureTelemetryCounter.create("common/location/googleProviderFailed").increment();
        goto L6
    }

    private static final void doStop$lambda$2(B5.c r12, Object r22) {
        l.g(r12, "$tmp0");
        r12.invoke(r22);
    }

    private static final void doStop$lambda$3(GoogleDeviceLocationProvider r32, Exception r42) {
        l.g(r32, "this$0");
        l.g(r42, "exception");
        MapboxCommonLogger.INSTANCE.logE$common_release(TAG, "Failed to stop: " + r42);
        r32.quitFusedLocationClientHandler();
    }

    public static /* synthetic */ void e(B5.c r02, Object r12) {
        doStop$lambda$2(r02, r12);
    }

    public static /* synthetic */ void f(Exception r02) {
        requestLocationUpdates$lambda$8(r02);
    }

    public static /* synthetic */ void g(B5.c r02, Object r12) {
        requestLocationUpdates$lambda$7(r02, r12);
    }

    public static /* synthetic */ void getFusedLocationProviderClient$annotations() {
    }

    private static final void getLastLocation$lambda$6(BaseDeviceLocationProvider.LocationCancelable r12, GetLocationCallback r22, Task r32) {
        l.g(r12, "$cancelable");
        l.g(r22, "$callback");
        l.g(r32, "it");
        r12.invokeIfNotCanceled(new GoogleDeviceLocationProvider$getLastLocation$1$1(r32, r12, r22));
    }

    public static /* synthetic */ void h(BaseDeviceLocationProvider.LocationCancelable r02, GetLocationCallback r12, Task r22) {
        getLastLocation$lambda$6(r02, r12, r22);
    }

    public static /* synthetic */ void i(GoogleDeviceLocationProvider r02, Exception r12) {
        doStop$lambda$3(r02, r12);
    }

    public static /* synthetic */ void j(B5.c r02, Object r12) {
        removeLocationUpdates$lambda$9(r02, r12);
    }

    private final void quitFusedLocationClientHandler() {
        HandlerThread r02 = this.fusedLocationClientHandlerThread;
        if (r02 == null) goto L6;
        r02.quitSafely();
        return;
    }

    private static final void removeLocationUpdates$lambda$10(Exception r32) {
        l.g(r32, "exception");
        MapboxCommonLogger.INSTANCE.logE$common_release(TAG, "Failed to remove location updates: " + r32);
    }

    private static final void removeLocationUpdates$lambda$9(B5.c r12, Object r22) {
        l.g(r12, "$tmp0");
        r12.invoke(r22);
    }

    private static final void requestLocationUpdates$lambda$7(B5.c r12, Object r22) {
        l.g(r12, "$tmp0");
        r12.invoke(r22);
    }

    private static final void requestLocationUpdates$lambda$8(Exception r32) {
        l.g(r32, "exception");
        MapboxCommonLogger.INSTANCE.logE$common_release(TAG, "Failed to request location updates: " + r32);
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider
    public synchronized void doStart() {
        monitor-enter(this);
        LocationProviderRequest r12 = getRequest();     // Catch: Throwable -> L11
        if (r12 == null) goto L13;
        Expected<LocationError, LocationRequest> r13 = LocationProviderSettingsExtKt.toLocationRequest(r12);     // Catch: Throwable -> L11
        if (r13 == null) goto L13;
        LocationRequest r14 = r13.getValue();     // Catch: Throwable -> L11
        if (r14 == null) goto L13;
    L14:
        PermissionStatus r22 = LocationServiceUtils.getPermissionStatus(getContext());     // Catch: Throwable -> L11
        MapboxCommonLogger.INSTANCE.logD$common_release(TAG, "Permission status: " + r22);     // Catch: Throwable -> L11
        int r02 = WhenMappings.$EnumSwitchMapping$0[r22.ordinal()];     // Catch: Throwable -> L11
        if (r02 != 1) goto L17;
    L26:
        setCurrentMode(BaseDeviceLocationProvider.DeviceLocationProviderMode.CALLBACK);     // Catch: Throwable -> L11
        Task<Void> r15 = this.fusedLocationProviderClient.requestLocationUpdates(r14, this.locationCallback, createFusedLocationClientHandler());     // Catch: Throwable -> L11
    L27:
        if (r15 == null) goto L31;
        Task<Void> r03 = r15.addOnSuccessListener(new a(new AnonymousClass1(this), 2));     // Catch: Throwable -> L11
        if (r03 == null) goto L31;
        r03.addOnFailureListener(new b(r22, this));     // Catch: Throwable -> L11
    L31:
        monitor-exit(this);
        return;
    L17:
        if (r02 == 2) goto L26;
        if (r02 != 3) goto L21;
        setCurrentMode(BaseDeviceLocationProvider.DeviceLocationProviderMode.PENDING_INTENT);     // Catch: Throwable -> L11
        r15 = this.fusedLocationProviderClient.requestLocationUpdates(r14, getLocationUpdatePendingIntent());     // Catch: Throwable -> L11
        goto L27
    L21:
        if (r02 != 4) goto L24;
        r15 = new FailedTask(new Exception("Cannot start Google device location provider: permission denied"));     // Catch: Throwable -> L11
        goto L27
    L24:
        throw new I0.f();     // Catch: Throwable -> L11
    L13:
        r14 = LocationRequest.b();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider
    public synchronized void doStop() {
        monitor-enter(this);
        MapboxCommonLogger.INSTANCE.logD$common_release(TAG, "doStop() called with currentMode=" + getCurrentMode() + " currentState=" + this.state);     // Catch: Throwable -> L11
        int r12 = WhenMappings.$EnumSwitchMapping$1[getCurrentMode().ordinal()];     // Catch: Throwable -> L11
        if (r12 != 1) goto L7;
        Task<Void> r13 = this.fusedLocationProviderClient.removeLocationUpdates(this.locationCallback);     // Catch: Throwable -> L11
    L17:
        if (r13 == null) goto L21;
        Task<Void> r02 = r13.addOnSuccessListener(new a(new C09391(this), 1));     // Catch: Throwable -> L11
        if (r02 == null) goto L21;
        r02.addOnFailureListener(new C0091p(this, 10));     // Catch: Throwable -> L11
    L21:
        monitor-exit(this);
        return;
    L7:
        if (r12 != 2) goto L9;
        r13 = this.fusedLocationProviderClient.removeLocationUpdates(getLocationUpdatePendingIntent());     // Catch: Throwable -> L11
        goto L17
    L9:
        if (r12 != 3) goto L14;
        r13 = new FailedTask(new Exception("Cannot stop Google device location provider. Invalid mode: " + getCurrentMode()));     // Catch: Throwable -> L11
        goto L17
    L14:
        throw new I0.f();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider
    public List<Location> extractResult(Intent r52) {
        l.g(r52, "intent");
        Parcelable.Creator<LocationResult> r02 = LocationResult.CREATOR;
        InterfaceC1961b r22 = null;
        LocationResult r23 = null;
        if (r52.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT") == false) goto L5;
    L6:
        Parcelable.Creator<LocationResult> r12 = LocationResult.CREATOR;
        byte[] r32 = r52.getByteArrayExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT_BYTES");
        if (r32 == null) goto L10;
        r22 = AbstractC1816w.d(r32, r12);
    L10:
        r23 = (LocationResult) r22;
        if (r23 != null) goto L13;
        r23 = (LocationResult) r52.getParcelableExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT");
    L13:
        if (r23 == null) goto L20;
        List r53 = r23.f10516a;
        l.f(r53, "locationResult.locations");
        ArrayList r03 = new ArrayList(AbstractC1547m.i0(r53));
        Iterator r54 = r53.iterator();
    L16:
        if (r54.hasNext() == false) goto L18;
        android.location.Location r13 = (android.location.Location) r54.next();
        l.f(r13, "location");
        r03.add(LocationServiceUtils.toCommonLocation(r13));
        goto L16
    L18:
        return r03;
    L20:
        return C1553s.f14914a;
    L5:
        if (r52.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT_BYTES") == false) goto L13;
        goto L6
    }

    public final ProxyGoogleFusedLocationProviderClient getFusedLocationProviderClient() {
        return this.fusedLocationProviderClient;
    }

    @Override // com.mapbox.common.location.LocationProvider
    public Cancelable getLastLocation(GetLocationCallback r42) {
        l.g(r42, "callback");
        BaseDeviceLocationProvider.LocationCancelable r02 = new BaseDeviceLocationProvider.LocationCancelable(this);
        Task<android.location.Location> r12 = this.fusedLocationProviderClient.getLastLocation();
        if (r12 == null) goto L5;
        r12.addOnCompleteListener(new b(r02, r42));
    L5:
        return r02;
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider, com.mapbox.common.location.DeviceLocationProvider
    public String getName() {
        return "mapbox-google";
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider
    public int getPersistentId() {
        return this.persistentId;
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider, com.mapbox.common.location.DeviceLocationProvider
    public void removeLocationUpdates(PendingIntent r42) {
        l.g(r42, AbstractC0871f.KEY_PENDING_INTENT);
        Task<Void> r43 = this.fusedLocationProviderClient.removeLocationUpdates(r42);
        if (r43 == null) goto L8;
        Task<Void> r44 = r43.addOnSuccessListener(new a(C09401.INSTANCE, 0));
        if (r44 == null) goto L9;
        r44.addOnFailureListener(new C0098x(27));
        return;
    L9:
        return;
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider, com.mapbox.common.location.DeviceLocationProvider
    public void requestLocationUpdates(PendingIntent r42) {
        l.g(r42, AbstractC0871f.KEY_PENDING_INTENT);
        LocationProviderRequest r02 = getRequest();
        if (r02 == null) goto L8;
        Expected<LocationError, LocationRequest> r03 = LocationProviderSettingsExtKt.toLocationRequest(r02);
        if (r03 == null) goto L8;
        LocationRequest r04 = r03.getValue();
        if (r04 == null) goto L8;
    L9:
        Task<Void> r43 = this.fusedLocationProviderClient.requestLocationUpdates(r04, r42);
        if (r43 == null) goto L15;
        Task<Void> r44 = r43.addOnSuccessListener(new a(C09411.INSTANCE, 3));
        if (r44 == null) goto L16;
        r44.addOnFailureListener(new C0098x(28));
        return;
    L16:
        return;
    L15:
        return;
    L8:
        r04 = LocationRequest.b();
        goto L9
    }

    public final void setFusedLocationProviderClient(ProxyGoogleFusedLocationProviderClient r22) {
        l.g(r22, "<set-?>");
        this.fusedLocationProviderClient = r22;
    }

    public String toString() {
        return "GoogleDeviceLocationProvider(" + getPersistentId() + "): [request: " + getRequest() + ']';
    }
}
