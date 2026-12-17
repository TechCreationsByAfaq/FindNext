package com.mapbox.common.location;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.location.Criteria;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC0871f;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.Cancelable;
import com.mapbox.common.MapboxCommonLogger;
import com.mapbox.common.location.BaseDeviceLocationProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import o5.InterfaceC1505e;
import p5.C1553s;

/* loaded from: classes.dex */
public final class AndroidDeviceLocationProvider extends BaseDeviceLocationProvider {
    private static final Companion Companion = null;

    @Deprecated
    private static final String TAG = "AndroidDeviceLocationProvider";
    private final AndroidDeviceLocationProvider$locationListener$1 locationListener;
    private final InterfaceC1505e locationManager$delegate;
    private HandlerThread locationManagerHandlerThread;
    private final String locationProviderName;
    private final int persistentId;
    private final String providerName;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    public static final class LocationRequestAttributes {
        private final Criteria criteria;
        private final float minDisplacement;
        private final long minInterval;

        public LocationRequestAttributes(Criteria r22, long r32, float r52) {
            l.g(r22, "criteria");
            this.criteria = r22;
            this.minInterval = r32;
            this.minDisplacement = r52;
        }

        public static /* synthetic */ LocationRequestAttributes copy$default(LocationRequestAttributes r02, Criteria r12, long r22, float r42, int r52, Object r6) {
            if ((r52 & 1) == 0) goto L6;
            r12 = r02.criteria;
        L6:
            if ((r52 & 2) == 0) goto L9;
            r22 = r02.minInterval;
        L9:
            if ((r52 & 4) == 0) goto L12;
            r42 = r02.minDisplacement;
        L12:
            return r02.copy(r12, r22, r42);
        }

        public final Criteria component1() {
            return this.criteria;
        }

        public final long component2() {
            return this.minInterval;
        }

        public final float component3() {
            return this.minDisplacement;
        }

        public final LocationRequestAttributes copy(Criteria r22, long r32, float r52) {
            l.g(r22, "criteria");
            return new LocationRequestAttributes(r22, r32, r52);
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof LocationRequestAttributes) == true) goto L8;
            return false;
        L8:
            LocationRequestAttributes r82 = (LocationRequestAttributes) r8;
            if (l.c(this.criteria, r82.criteria) == true) goto L12;
            return false;
        L12:
            if (this.minInterval == r82.minInterval) goto L15;
            return false;
        L15:
            if (Float.compare(this.minDisplacement, r82.minDisplacement) == 0) goto L17;
            return false;
        L17:
            return true;
        }

        public final Criteria getCriteria() {
            return this.criteria;
        }

        public final float getMinDisplacement() {
            return this.minDisplacement;
        }

        public final long getMinInterval() {
            return this.minInterval;
        }

        public int hashCode() {
            int r02 = this.criteria.hashCode() * 31;
            long r12 = this.minInterval;
            int r03 = (r02 + ((int) (r12 ^ (r12 >>> 32)))) * 31;
            return Float.floatToIntBits(this.minDisplacement) + r03;
        }

        public String toString() {
            StringBuilder r02 = new StringBuilder("LocationRequestAttributes(criteria=");
            r02.append(this.criteria);
            r02.append(", minInterval=");
            r02.append(this.minInterval);
            r02.append(", minDisplacement=");
            return f5.f.t(r02, this.minDisplacement, ')');
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

        static {
            int[] r02 = new int[PermissionStatus.values().length];
            r02[PermissionStatus.FOREGROUND.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
        L20:
            r02[PermissionStatus.GRANTED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
        L26:
            r02[PermissionStatus.BACKGROUND.ordinal()] = 3;     // Catch: NoSuchFieldError -> L16
        L8:
            $EnumSwitchMapping$0 = r02;
            int[] r03 = new int[BaseDeviceLocationProvider.DeviceLocationProviderMode.values().length];
            r03[BaseDeviceLocationProvider.DeviceLocationProviderMode.CALLBACK.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
        L22:
            r03[BaseDeviceLocationProvider.DeviceLocationProviderMode.PENDING_INTENT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
        L28:
            r03[BaseDeviceLocationProvider.DeviceLocationProviderMode.NONE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L19
        L12:
            $EnumSwitchMapping$1 = r03;
        }
    }

    static {
        Companion = new Companion(null);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.mapbox.common.location.AndroidDeviceLocationProvider$locationListener$1] */
    public AndroidDeviceLocationProvider(Context r32, LocationProviderRequest r42, String r52) {
        l.g(r32, "context");
        super(r32, r42);
        this.locationProviderName = r52;
        if (r52 != null) goto L11;
        r52 = null;
        if (r42 == null) goto L7;
        AccuracyLevel r02 = r42.getAccuracy();
    L9:
        if (r02 != AccuracyLevel.PASSIVE) goto L11;
        r52 = "passive";
        goto L11
    L7:
        r02 = null;
    L11:
        this.providerName = r52;
        this.locationManager$delegate = I2.b.L(new AndroidDeviceLocationProvider$locationManager$2(r32));
        this.locationListener = new AndroidDeviceLocationProvider$locationListener$1(this);
        this.persistentId = Objects.hash(new Object[]{DeviceLocationProviderType.ANDROID.name(), r52, String.valueOf(r42)});
    }

    public static /* synthetic */ void b(BaseDeviceLocationProvider.LocationCancelable r02, GetLocationCallback r12) {
        getLastLocation$lambda$4(r02, r12);
    }

    public static /* synthetic */ void c(BaseDeviceLocationProvider.LocationCancelable r02, GetLocationCallback r12) {
        getLastLocation$lambda$3(r02, r12);
    }

    private final void createLocationManagerWithHandlerThread() {
        this.locationManagerHandlerThread = new HandlerThread("locationManagerHandlerThread");
    }

    public static /* synthetic */ void d(BaseDeviceLocationProvider.LocationCancelable r02, GetLocationCallback r12, android.location.Location r22) {
        getLastLocation$lambda$2(r02, r12, r22);
    }

    private final LocationRequestAttributes extractAttributesFromRequest() {
        LocationProviderRequest r02 = getRequest();
        if (r02 == null) goto L8;
        Expected<LocationError, Criteria> r03 = LocationProviderSettingsExtKt.toCriteria(r02);
        if (r03 == null) goto L8;
        Criteria r04 = r03.getValue();
        if (r04 == null) goto L8;
    L9:
        LocationProviderRequest r12 = getRequest();
        if (r12 == null) goto L15;
        IntervalSettings r13 = r12.getInterval();
        if (r13 == null) goto L15;
        Long r14 = r13.getMinimumInterval();
        if (r14 == null) goto L15;
    L16:
        long r15 = r14.longValue();
        LocationProviderRequest r32 = getRequest();
        if (r32 == null) goto L20;
        Float r33 = r32.getDisplacement();
        if (r33 == null) goto L20;
    L22:
        return new LocationRequestAttributes(r04, r15, r33.floatValue());
    L20:
        r33 = Float.valueOf(0.0f);
    L15:
        r14 = 1000L;
    L8:
        r04 = new Criteria();
        goto L9
    }

    private static final void getLastLocation$lambda$2(BaseDeviceLocationProvider.LocationCancelable r12, GetLocationCallback r22, android.location.Location r32) {
        l.g(r12, "$cancelable");
        l.g(r22, "$callback");
        r12.invokeIfNotCanceled(new AndroidDeviceLocationProvider$getLastLocation$1$1(r22, r32));
    }

    private static final void getLastLocation$lambda$3(BaseDeviceLocationProvider.LocationCancelable r12, GetLocationCallback r22) {
        l.g(r12, "$cancelable");
        l.g(r22, "$callback");
        r12.invokeIfNotCanceled(new AndroidDeviceLocationProvider$getLastLocation$2$1(r22));
    }

    private static final void getLastLocation$lambda$4(BaseDeviceLocationProvider.LocationCancelable r12, GetLocationCallback r22) {
        l.g(r12, "$cancelable");
        l.g(r22, "$callback");
        r12.invokeIfNotCanceled(new AndroidDeviceLocationProvider$getLastLocation$3$1(r22));
    }

    private final LocationManager getLocationManager() {
        return (LocationManager) this.locationManager$delegate.getValue();
    }

    public static /* synthetic */ void getPersistentId$annotations() {
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider
    public synchronized void doStart() {
        monitor-enter(this);
        createLocationManagerWithHandlerThread();     // Catch: Throwable -> L13
        LocationRequestAttributes r32 = extractAttributesFromRequest();     // Catch: Throwable -> L13
        Criteria r8 = r32.component1();     // Catch: Throwable -> L13
        long r11 = r32.component2();     // Catch: Throwable -> L13
        float r13 = r32.component3();     // Catch: Throwable -> L13
        PermissionStatus r33 = LocationServiceUtils.getPermissionStatus(getContext());     // Catch: Throwable -> L13
        MapboxCommonLogger r15 = MapboxCommonLogger.INSTANCE;     // Catch: Throwable -> L13
        r15.logD$common_release(TAG, "Permission status: " + r33);     // Catch: Throwable -> L13
        BaseDeviceLocationProvider.DeviceLocationProviderMode r22 = BaseDeviceLocationProvider.DeviceLocationProviderMode.NONE;     // Catch: Throwable -> L13
        int r23 = WhenMappings.$EnumSwitchMapping$0[r33.ordinal()];     // Catch: Throwable -> L13
        if (r23 != 1) goto L7;
    L20:
        BaseDeviceLocationProvider.DeviceLocationProviderMode r24 = BaseDeviceLocationProvider.DeviceLocationProviderMode.CALLBACK;     // Catch: Throwable -> L13
        HandlerThread r42 = this.locationManagerHandlerThread;     // Catch: Throwable -> L13
        if (r42 == null) goto L23;
        r42.start();     // Catch: Throwable -> L13
    L23:
        Looper r52 = null;
        if (this.providerName == null) goto L30;
        LocationManager r9 = getLocationManager();     // Catch: Throwable -> L13
        String r10 = this.providerName;     // Catch: Throwable -> L13
        AndroidDeviceLocationProvider$locationListener$1 r14 = this.locationListener;     // Catch: Throwable -> L13
        HandlerThread r43 = this.locationManagerHandlerThread;     // Catch: Throwable -> L13
        if (r43 == null) goto L28;
        Looper r44 = r43.getLooper();     // Catch: Throwable -> L13
    L29:
        r9.requestLocationUpdates(r10, r11, r13, r14, r44);     // Catch: Throwable -> L13
        MapboxCommonLogger r112 = r15;
    L34:
        setCurrentMode(r24);     // Catch: Throwable -> L13
        this.state = BaseDeviceLocationProvider.DeviceLocationProviderState.STARTED;     // Catch: Throwable -> L13
        r112.logD$common_release(TAG, "Started location updates with mode " + getCurrentMode());     // Catch: Throwable -> L13
        if (r33 != PermissionStatus.BACKGROUND) goto L37;
        LocationUpdatesReceiver.Companion.addDeviceLocationProvider$common_release(getPersistentId(), this);     // Catch: Throwable -> L13
    L37:
        monitor-exit(this);
        return;
    L28:
        r44 = null;
        goto L29
    L30:
        LocationManager r45 = getLocationManager();     // Catch: Throwable -> L13
        AndroidDeviceLocationProvider$locationListener$1 r92 = this.locationListener;     // Catch: Throwable -> L13
        HandlerThread r6 = this.locationManagerHandlerThread;     // Catch: Throwable -> L13
        if (r6 == null) goto L33;
        r52 = r6.getLooper();     // Catch: Throwable -> L13
    L33:
        r112 = r15;
        r45.requestLocationUpdates(r11, r13, r8, r92, r52);     // Catch: Throwable -> L13
        goto L34
    L7:
        if (r23 == 2) goto L20;
        if (r23 == 3) goto L15;
        this.state = BaseDeviceLocationProvider.DeviceLocationProviderState.STOPPED;     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L15:
        r24 = BaseDeviceLocationProvider.DeviceLocationProviderMode.PENDING_INTENT;     // Catch: Throwable -> L13
        if (this.providerName == null) goto L18;
        getLocationManager().requestLocationUpdates(this.providerName, r11, r13, getLocationUpdatePendingIntent());     // Catch: Throwable -> L13
    L19:
        r112 = r15;
        goto L34
    L18:
        getLocationManager().requestLocationUpdates(r11, r13, r8, getLocationUpdatePendingIntent());     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider
    public synchronized void doStop() {
        monitor-enter(this);
        int r12 = WhenMappings.$EnumSwitchMapping$1[getCurrentMode().ordinal()];     // Catch: Throwable -> L12
        if (r12 != 1) goto L7;
        getLocationManager().removeUpdates(this.locationListener);     // Catch: Throwable -> L12
        HandlerThread r02 = this.locationManagerHandlerThread;     // Catch: Throwable -> L12
        if (r02 == null) goto L18;
        r02.quitSafely();     // Catch: Throwable -> L12
    L18:
        this.state = BaseDeviceLocationProvider.DeviceLocationProviderState.STOPPED;     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L7:
        if (r12 != 2) goto L9;
        getLocationManager().removeUpdates(getLocationUpdatePendingIntent());     // Catch: Throwable -> L12
        LocationUpdatesReceiver.Companion.removeDeviceLocationProvider$common_release(getPersistentId());     // Catch: Throwable -> L12
        goto L18
    L9:
        if (r12 != 3) goto L18;
        MapboxCommonLogger.INSTANCE.logE$common_release(TAG, "Failed to stop: Cannot stop Android device location provider. Invalid mode: " + getCurrentMode());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider
    public List<Location> extractResult(Intent r32) {
        l.g(r32, "intent");
        if (r32.hasExtra("location") == false) goto L9;
        Bundle r33 = r32.getExtras();
        if (r33 == null) goto L9;
        Object r34 = r33.get("location");
        l.e(r34, "null cannot be cast to non-null type android.location.Location");
        return v0.c.W(LocationServiceUtils.toCommonLocation((android.location.Location) r34));
    L9:
        return C1553s.f14914a;
    }

    @Override // com.mapbox.common.location.LocationProvider
    public Cancelable getLastLocation(GetLocationCallback r14) {
        l.g(r14, "callback");
        Handler r22 = new Handler(Looper.getMainLooper());
        BaseDeviceLocationProvider.LocationCancelable r32 = new BaseDeviceLocationProvider.LocationCancelable(this);
        List<String> r42 = getLocationManager().getAllProviders();     // Catch: Exception -> L9
        l.f(r42, "locationManager.allProviders");     // Catch: Exception -> L9
        ArrayList r52 = new ArrayList();     // Catch: Exception -> L9
        Iterator<T> r43 = r42.iterator();     // Catch: Exception -> L9
    L5:
        if (r43.hasNext() == false) goto L11;
        android.location.Location r6 = getLocationManager().getLastKnownLocation((String) r43.next());     // Catch: Exception -> L9
        if (r6 == null) goto L5;
        r52.add(r6);     // Catch: Exception -> L9
        goto L5
    L11:
        Iterator r44 = r52.iterator();     // Catch: Exception -> L9
        if (r44.hasNext() == true) goto L14;
        Object r45 = null;
    L24:
        android.location.Location r46 = (android.location.Location) r45;     // Catch: Exception -> L9
        if (r46 == null) goto L27;
        r22.post(new c(r32, r14, r46, 1));     // Catch: Exception -> L9
    L30:
        return r32;
    L27:
        LocationError r47 = new LocationError(LocationErrorCode.NOT_AVAILABLE, LocationServiceImpl.ERROR_MESSAGE_LAST_LOCATION_NOT_AVAILABLE);     // Catch: Exception -> L9
        MapboxCommonLogger.INSTANCE.logW$common_release(TAG, "failed to get last known location: " + r47.getMessage());     // Catch: Exception -> L9
        r22.post(new d(1, r32, r14));     // Catch: Exception -> L9
        goto L30
    L14:
        Object r53 = r44.next();     // Catch: Exception -> L9
        if (r44.hasNext() == true) goto L17;
    L16:
        r45 = r53;
        goto L24
    L17:
        long r62 = TimeUnit.NANOSECONDS.toMillis(((android.location.Location) r53).getElapsedRealtimeNanos());     // Catch: Exception -> L9
    L18:
        Object r8 = r44.next();     // Catch: Exception -> L9
        long r9 = TimeUnit.NANOSECONDS.toMillis(((android.location.Location) r8).getElapsedRealtimeNanos());     // Catch: Exception -> L9
        if (r62 >= r9) goto L22;
        r53 = r8;
        r62 = r9;
    L22:
        if (r44.hasNext() == true) goto L18;
    L9:
        e = move-exception;
        MapboxCommonLogger.INSTANCE.logW$common_release(TAG, "failed to get last known location: " + e.getMessage());
        r22.post(new d(2, r32, r14));
        goto L30
    }

    public final String getLocationProviderName() {
        return this.locationProviderName;
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider, com.mapbox.common.location.DeviceLocationProvider
    public String getName() {
        return "mapbox-android";
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider
    public int getPersistentId() {
        return this.persistentId;
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider, com.mapbox.common.location.DeviceLocationProvider
    public void removeLocationUpdates(PendingIntent r22) {
        l.g(r22, AbstractC0871f.KEY_PENDING_INTENT);
        getLocationManager().removeUpdates(r22);
    }

    @Override // com.mapbox.common.location.BaseDeviceLocationProvider, com.mapbox.common.location.DeviceLocationProvider
    public void requestLocationUpdates(PendingIntent r9) {
        l.g(r9, AbstractC0871f.KEY_PENDING_INTENT);
        LocationRequestAttributes r02 = extractAttributesFromRequest();
        Criteria r12 = r02.component1();
        long r42 = r02.component2();
        float r6 = r02.component3();
        if (r12 != null) goto L5;
    L4:
        String r32 = "passive";
    L9:
        getLocationManager().requestLocationUpdates(r32, r42, r6, r9);
        return;
    L5:
        String r22 = getLocationManager().getBestProvider(r12, true);
        if (r22 == null) goto L8;
        r32 = r22;
        goto L9
    L8:
        MapboxCommonLogger.INSTANCE.logW$common_release(TAG, "Provider not found for criteria [" + r12 + "]. Using PASSIVE_PROVIDER");
        goto L4
    }

    public String toString() {
        return "AndroidDeviceLocationProvider(" + getPersistentId() + "): [providerName: " + this.locationProviderName + ", request: " + getRequest() + ']';
    }
}
