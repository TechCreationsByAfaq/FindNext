package com.mapbox.common.location;

import A.AbstractC0028w;
import K5.m;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.os.Build;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.bindgen.Value;
import com.mapbox.common.MapboxCommonLogger;
import com.mapbox.common.MapboxSDKCommon;
import com.mapbox.common.SettingsService;
import com.mapbox.common.SettingsServiceFactory;
import com.mapbox.common.SettingsServiceStorageType;
import com.mapbox.common.location.ExtendedLocationProviderParameters;
import com.mapbox.common.location.LocationService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import m1.AbstractC1357e;
import m1.AbstractC1363k;
import o5.C1507g;

/* loaded from: classes.dex */
public final class LocationServiceImpl implements LocationService {
    public static final Companion Companion = null;
    public static final String ERROR_MESSAGE_FAILED_TO_GET_LAST_LOCATION = "failed to get last known location";
    public static final String ERROR_MESSAGE_GOOGLE_PLAY_NOT_AVAILABLE = "Google Play Location Services are not available on this device";
    public static final String ERROR_MESSAGE_LAST_LOCATION_NOT_AVAILABLE = "no last known location available";
    private static final LocationServiceImpl INSTANCE = null;
    public static final String TAG = "LocationService";
    private final Context context;
    private final LocationManager locationManager;
    private LocationModeChangedBroadcastReceiver locationModeChangedReceiver;
    private CopyOnWriteArrayList<C1507g> locationProviders;
    private final HashSet<LocationServiceObserver> observers;
    private DeviceLocationProviderFactory userDefinedFactory;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final LocationService createPlatformLocationService() {
            return LocationServiceImpl.access$getINSTANCE$cp();
        }

        private Companion() {
        }
    }

    public static abstract class DeviceLocationProviderParams {

        public static final class Custom extends DeviceLocationProviderParams {
            private final WeakReference<DeviceLocationProviderFactory> factory;
            private final LocationProviderRequest request;

            public Custom(WeakReference<DeviceLocationProviderFactory> r22, LocationProviderRequest r32) {
                l.g(r22, "factory");
                super(null);
                this.factory = r22;
                this.request = r32;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Custom copy$default(Custom r02, WeakReference r12, LocationProviderRequest r22, int r32, Object r42) {
                if ((r32 & 1) == 0) goto L6;
                r12 = r02.factory;
            L6:
                if ((r32 & 2) == 0) goto L9;
                r22 = r02.request;
            L9:
                return r02.copy(r12, r22);
            }

            public final WeakReference<DeviceLocationProviderFactory> component1() {
                return this.factory;
            }

            public final LocationProviderRequest component2() {
                return this.request;
            }

            public final Custom copy(WeakReference<DeviceLocationProviderFactory> r22, LocationProviderRequest r32) {
                l.g(r22, "factory");
                return new Custom(r22, r32);
            }

            public boolean equals(Object r52) {
                if (this != r52) goto L6;
                return true;
            L6:
                if ((r52 instanceof Custom) == true) goto L8;
                return false;
            L8:
                Custom r53 = (Custom) r52;
                if (l.c(this.factory, r53.factory) == true) goto L12;
                return false;
            L12:
                if (l.c(this.request, r53.request) == true) goto L14;
                return false;
            L14:
                return true;
            }

            public final WeakReference<DeviceLocationProviderFactory> getFactory() {
                return this.factory;
            }

            public final LocationProviderRequest getRequest() {
                return this.request;
            }

            public int hashCode() {
                int r02 = this.factory.hashCode() * 31;
                LocationProviderRequest r12 = this.request;
                if (r12 != null) goto L5;
                int r13 = 0;
            L7:
                return r02 + r13;
            L5:
                r13 = r12.hashCode();
                goto L7
            }

            public String toString() {
                return "Custom(factory=" + this.factory + ", request=" + this.request + ')';
            }
        }

        public static final class Default extends DeviceLocationProviderParams {
            private final String name;
            private final LocationProviderRequest request;
            private final DeviceLocationProviderType type;

            public Default(DeviceLocationProviderType r22, LocationProviderRequest r32, String r42) {
                l.g(r22, "type");
                super(null);
                this.type = r22;
                this.request = r32;
                this.name = r42;
            }

            public static /* synthetic */ Default copy$default(Default r02, DeviceLocationProviderType r12, LocationProviderRequest r22, String r32, int r42, Object r52) {
                if ((r42 & 1) == 0) goto L6;
                r12 = r02.type;
            L6:
                if ((r42 & 2) == 0) goto L9;
                r22 = r02.request;
            L9:
                if ((r42 & 4) == 0) goto L12;
                r32 = r02.name;
            L12:
                return r02.copy(r12, r22, r32);
            }

            public final DeviceLocationProviderType component1() {
                return this.type;
            }

            public final LocationProviderRequest component2() {
                return this.request;
            }

            public final String component3() {
                return this.name;
            }

            public final Default copy(DeviceLocationProviderType r22, LocationProviderRequest r32, String r42) {
                l.g(r22, "type");
                return new Default(r22, r32, r42);
            }

            public boolean equals(Object r52) {
                if (this != r52) goto L6;
                return true;
            L6:
                if ((r52 instanceof Default) == true) goto L8;
                return false;
            L8:
                Default r53 = (Default) r52;
                if (this.type == r53.type) goto L12;
                return false;
            L12:
                if (l.c(this.request, r53.request) == true) goto L15;
                return false;
            L15:
                if (l.c(this.name, r53.name) == true) goto L17;
                return false;
            L17:
                return true;
            }

            public final String getName() {
                return this.name;
            }

            public final LocationProviderRequest getRequest() {
                return this.request;
            }

            public final DeviceLocationProviderType getType() {
                return this.type;
            }

            public int hashCode() {
                int r02 = this.type.hashCode() * 31;
                LocationProviderRequest r12 = this.request;
                int r22 = 0;
                if (r12 != null) goto L5;
                int r13 = 0;
            L6:
                int r03 = (r02 + r13) * 31;
                String r14 = this.name;
                if (r14 == null) goto L11;
                r22 = r14.hashCode();
            L11:
                return r03 + r22;
            L5:
                r13 = r12.hashCode();
                goto L6
            }

            public String toString() {
                StringBuilder r02 = new StringBuilder("Default(type=");
                r02.append(this.type);
                r02.append(", request=");
                r02.append(this.request);
                r02.append(", name=");
                return AbstractC0028w.q(r02, this.name, ')');
            }
        }

        public /* synthetic */ DeviceLocationProviderParams(f r12) {
            this();
        }

        private DeviceLocationProviderParams() {
        }
    }

    public final class LocationModeChangedBroadcastReceiver extends BroadcastReceiver {
        final /* synthetic */ LocationServiceImpl this$0;

        public LocationModeChangedBroadcastReceiver(LocationServiceImpl r12) {
            this.this$0 = r12;
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context r32, Intent r42) {
            monitor-enter(this);
            if (r42 != null) goto L20;
        L18:
            monitor-exit(this);
            return;
        L20:
            String r33 = r42.getAction();     // Catch: Throwable -> L15
            if (r33 == null) goto L18;
            LocationServiceImpl r43 = this.this$0;     // Catch: Throwable -> L15
            if (r33.hashCode() != (-511271086)) goto L18;
            if (r33.equals("android.location.MODE_CHANGED") == false) goto L18;
            Iterator r34 = LocationServiceImpl.access$getObservers$p(r43).iterator();     // Catch: Throwable -> L15
        L12:
            if (r34.hasNext() == false) goto L18;
            ((LocationServiceObserver) r34.next()).onAvailabilityChanged(r43.isAvailable());     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        }
    }

    static {
        Companion = new Companion(null);
        INSTANCE = new LocationServiceImpl(MapboxSDKCommon.INSTANCE.getContext());
    }

    private LocationServiceImpl(Context r32) {
        this.context = r32.getApplicationContext();
        Object r02 = r32.getSystemService("location");
        l.e(r02, "null cannot be cast to non-null type android.location.LocationManager");
        this.locationManager = (LocationManager) r02;
        this.observers = new HashSet();
        this.locationProviders = new CopyOnWriteArrayList();
        registerModeChangedReceiver(r32);
    }

    public static final /* synthetic */ LocationServiceImpl access$getINSTANCE$cp() {
        return INSTANCE;
    }

    public static final /* synthetic */ HashSet access$getObservers$p(LocationServiceImpl r02) {
        return r02.observers;
    }

    public static final LocationService createPlatformLocationService() {
        return Companion.createPlatformLocationService();
    }

    private final boolean isLocationProviderRequestCompatible(DeviceLocationProviderParams r52, DeviceLocationProviderType r6, LocationProviderRequest r7, boolean r8, boolean r9, String r10) {
        if ((r52 instanceof DeviceLocationProviderParams.Custom) == false) goto L18;
        if (r9 == true) goto L6;
        return false;
    L6:
        DeviceLocationProviderParams.Custom r53 = (DeviceLocationProviderParams.Custom) r52;
        DeviceLocationProviderFactory r62 = r53.getFactory().get();
        DeviceLocationProviderFactory r82 = this.userDefinedFactory;
        if (r82 == null) goto L16;
        if (r62 == null) goto L16;
        if (r62.equals(r82) == false) goto L16;
        if (r7 != null) goto L15;
        return true;
    L15:
        return r7.equals(r53.getRequest());
    L16:
        return false;
    L18:
        if ((r52 instanceof DeviceLocationProviderParams.Default) == false) goto L56;
        if (r9 == true) goto L21;
    L23:
        DeviceLocationProviderParams.Default r54 = (DeviceLocationProviderParams.Default) r52;
        if (r6 == r54.getType()) goto L40;
        DeviceLocationProviderType r92 = r54.getType();
        DeviceLocationProviderType r02 = DeviceLocationProviderType.GOOGLE_PLAY_SERVICES;
        if (r92 == r02) goto L28;
    L30:
        DeviceLocationProviderType r93 = r54.getType();
        DeviceLocationProviderType r32 = DeviceLocationProviderType.ANDROID;
        if (r93 != r32) goto L35;
        if (r6 != r02) goto L35;
        return false;
    L35:
        if (r54.getType() != r32) goto L40;
        if (r6 != DeviceLocationProviderType.BEST) goto L40;
        if (r8 == false) goto L40;
        return false;
    L28:
        if (r6 != DeviceLocationProviderType.ANDROID) goto L30;
        return false;
    L40:
        if (r10 != null) goto L42;
    L45:
        boolean r63 = true;
    L46:
        if (r7 != null) goto L50;
        if (r63 == false) goto L50;
        return true;
    L50:
        if (Objects.equals(r7, r54.getRequest()) == false) goto L54;
        if (r63 == false) goto L54;
        return true;
    L54:
        return false;
    L42:
        if (l.c(r54.getName(), r10) == true) goto L45;
        r63 = false;
        goto L46
    L21:
        if (this.userDefinedFactory == null) goto L23;
        return false;
    L56:
        throw new I0.f();
    }

    private final void registerModeChangedReceiver(Context r32) {
        this.locationModeChangedReceiver = new LocationModeChangedBroadcastReceiver(this);
        IntentFilter r02 = new IntentFilter("android.location.MODE_CHANGED");
        LocationModeChangedBroadcastReceiver r12 = this.locationModeChangedReceiver;
        if (r12 == null) goto L6;
        r32.registerReceiver(r12, r02);
        return;
    L6:
        l.l("locationModeChangedReceiver");
        throw null;
    }

    @Override // com.mapbox.common.location.LocationService
    public AccuracyAuthorization getAccuracyAuthorization() {
        Context r02 = this.context;
        l.f(r02, "context");
        return LocationServiceUtils.getAccuracyAuthorization(r02);
    }

    @Override // com.mapbox.common.location.LocationService
    public Expected<LocationError, DeviceLocationProvider> getDeviceLocationProvider(LocationProviderRequest r7) {
        return LocationService.DefaultImpls.getDeviceLocationProvider$default(this, DeviceLocationProviderType.BEST, r7, false, 4, null);
    }

    public final CopyOnWriteArrayList<C1507g> getLocationProviders$common_release() {
        return this.locationProviders;
    }

    @Override // com.mapbox.common.location.LocationService
    public PermissionStatus getPermissionStatus() {
        Context r02 = this.context;
        l.f(r02, "context");
        return LocationServiceUtils.getPermissionStatus(r02);
    }

    @Override // com.mapbox.common.location.LocationService
    public boolean isAvailable() {
        LocationManager r02 = this.locationManager;
        int r12 = AbstractC1363k.f13407a;
        if (Build.VERSION.SDK_INT < 28) goto L6;
        return AbstractC1357e.c(r02);
    L6:
        if (r02.isProviderEnabled("network") == false) goto L8;
    L11:
        return true;
    L8:
        if (r02.isProviderEnabled("gps") == true) goto L11;
        return false;
    }

    @Override // com.mapbox.common.location.LocationService
    public synchronized void registerObserver(LocationServiceObserver r22) {
        monitor-enter(this);
        l.g(r22, "observer");     // Catch: Throwable -> L6
        this.observers.add(r22);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void resetLocationServices$common_release() {
        this.locationProviders.clear();
    }

    public final void setLocationProviders$common_release(CopyOnWriteArrayList<C1507g> r22) {
        l.g(r22, "<set-?>");
        this.locationProviders = r22;
    }

    @Override // com.mapbox.common.location.LocationService
    public synchronized void setUserDefinedDeviceLocationProviderFactory(DeviceLocationProviderFactory r6) {
        monitor-enter(this);
        this.userDefinedFactory = r6;     // Catch: Throwable -> L6
        SettingsService r62 = SettingsServiceFactory.getInstance(SettingsServiceStorageType.NON_PERSISTENT);     // Catch: Throwable -> L6
        long r12 = 0;
        Long r32 = m.k0(String.valueOf(r62.get("com.mapbox.common.internal.location_service.userdefinedfactory_changed", Value.valueOf(0)).getValue()));     // Catch: Throwable -> L6
        if (r32 == null) goto L8;
        r12 = r32.longValue();     // Catch: Throwable -> L6
    L8:
        r62.set("com.mapbox.common.internal.location_service.userdefinedfactory_changed", Value.valueOf(r12 + 1));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.location.LocationService
    public synchronized void unregisterObserver(LocationServiceObserver r22) {
        monitor-enter(this);
        l.g(r22, "observer");     // Catch: Throwable -> L6
        this.observers.remove(r22);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.location.LocationService
    public Expected<LocationError, DeviceLocationProvider> getDeviceLocationProvider(DeviceLocationProviderType r22, LocationProviderRequest r32, boolean r42) {
        l.g(r22, "type");
        ExtendedLocationProviderParameters r23 = new ExtendedLocationProviderParameters.Builder().deviceLocationProviderType(r22).allowUserDefined(Boolean.valueOf(r42)).build();
        l.f(r23, "Builder().\n            d…allowUserDefined).build()");
        return getDeviceLocationProvider(r23, r32);
    }

    @Override // com.mapbox.common.location.LocationService
    public Expected<LocationError, DeviceLocationProvider> getDeviceLocationProvider(ExtendedLocationProviderParameters r13, LocationProviderRequest r14) {
        l.g(r13, "extendedParameters");
        boolean r02 = GoogleDeviceLocationProvider.Companion.isAvailable();     // Catch: IncompatibleGooglePlayServicesLocationVersion -> L5
    L6:
        DeviceLocationProviderType r12 = r13.getDeviceLocationProviderType();
        if (r12 != null) goto L9;
        r12 = DeviceLocationProviderType.BEST;
    L9:
        DeviceLocationProviderType r8 = r12;
        l.f(r8, "extendedParameters.devic…LocationProviderType.BEST");
        Boolean r15 = r13.getAllowUserDefined();
        if (r15 != null) goto L12;
        r15 = Boolean.TRUE;
    L12:
        boolean r9 = r15.booleanValue();
        if (r8 != DeviceLocationProviderType.ANDROID) goto L15;
        String r132 = r13.getLocationProviderName();
    L16:
        CopyOnWriteArrayList<C1507g> r16 = this.locationProviders;
        ArrayList r22 = new ArrayList();
        Iterator<T> r17 = r16.iterator();
    L18:
        if (r17.hasNext() == false) goto L22;
        Object r32 = r17.next();
        if (((WeakReference) ((C1507g) r32).f14127b).get() == null) goto L18;
        r22.add(r32);
        goto L18
    L22:
        CopyOnWriteArrayList<C1507g> r18 = new CopyOnWriteArrayList(r22);
        this.locationProviders = r18;
        Iterator<C1507g> r10 = r18.iterator();
    L24:
        if (r10.hasNext() == false) goto L32;
        C1507g r19 = r10.next();
        DeviceLocationProvider r11 = (DeviceLocationProvider) ((WeakReference) r19.f14127b).get();
        if (r11 == null) goto L24;
        if (isLocationProviderRequestCompatible((DeviceLocationProviderParams) r19.f14126a, r8, r14, r02, r9, r132) == false) goto L24;
        Expected<LocationError, DeviceLocationProvider> r133 = ExpectedFactory.createValue(r11);
        l.f(r133, "createValue(provider)");
        return r133;
    L32:
        DeviceLocationProviderFactory r03 = this.userDefinedFactory;
        if (r03 == null) goto L39;
        if (r9 == false) goto L39;
        Expected<LocationError, DeviceLocationProvider> r134 = r03.build(r14);
        l.f(r134, "factory.build(request)");
        if (r134.isValue() == false) goto L38;
        this.locationProviders.add(new C1507g(new DeviceLocationProviderParams.Custom(new WeakReference(r03), r14), new WeakReference(r134.getValue())));
    L38:
        return r134;
    L39:
        Context r04 = this.context;
        l.f(r04, "context");
        Expected<LocationError, DeviceLocationProvider> r05 = getDeviceLocationProvider(r04, r8, r14, r132);
        if (r05.isValue() == true) goto L42;
    L46:
        return r05;
    L42:
        if ((r05.getValue() instanceof GoogleDeviceLocationProvider) == false) goto L44;
        DeviceLocationProviderType r110 = DeviceLocationProviderType.GOOGLE_PLAY_SERVICES;
    L45:
        this.locationProviders.add(new C1507g(new DeviceLocationProviderParams.Default(r110, r14, r132), new WeakReference(r05.getValue())));
        goto L46
    L44:
        r110 = DeviceLocationProviderType.ANDROID;
        goto L45
    L15:
        r132 = null;
    L5:
        r02 = false;
        goto L6
    }

    private final Expected<LocationError, DeviceLocationProvider> getDeviceLocationProvider(Context r52, DeviceLocationProviderType r6, LocationProviderRequest r7, String r8) {
        boolean r12 = GoogleDeviceLocationProvider.Companion.isAvailable();     // Catch: IncompatibleGooglePlayServicesLocationVersion -> L5
    L6:
        if (r6 != null) goto L8;
        r6 = DeviceLocationProviderType.BEST;
    L8:
        DeviceLocationProviderType r22 = DeviceLocationProviderType.BEST;
        if (r6 != r22) goto L11;
    L12:
        if (r12 == false) goto L15;
        Expected<LocationError, DeviceLocationProvider> r53 = ExpectedFactory.createValue(new GoogleDeviceLocationProvider(r52, r7));
        l.f(r53, "createValue(GoogleDevice…ovider(context, request))");
        return r53;
    L15:
        if (r6 != r22) goto L17;
    L21:
        Expected<LocationError, DeviceLocationProvider> r54 = ExpectedFactory.createValue(new AndroidDeviceLocationProvider(r52, r7, r8));
        l.f(r54, "createValue(AndroidDevic…t, locationProviderName))");
        return r54;
    L17:
        if (r6 == DeviceLocationProviderType.ANDROID) goto L21;
        LocationError r55 = new LocationError(LocationErrorCode.NOT_AVAILABLE, ERROR_MESSAGE_GOOGLE_PLAY_NOT_AVAILABLE);
        MapboxCommonLogger.INSTANCE.logE$common_release(TAG, "Failed to get device location provider: " + r55.getMessage());
        Expected<LocationError, DeviceLocationProvider> r56 = ExpectedFactory.createError(r55);
        l.f(r56, "createError(error)");
        return r56;
    L11:
        if (r6 != DeviceLocationProviderType.GOOGLE_PLAY_SERVICES) goto L15;
    L5:
        MapboxCommonLogger.INSTANCE.logW$common_release(TAG, "Skipping incompatible Google Play Services location version");
        r12 = false;
        goto L6
    }
}
