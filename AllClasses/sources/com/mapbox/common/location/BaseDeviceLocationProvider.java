package com.mapbox.common.location;

import K2.h;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.mapbox.common.Cancelable;
import com.mapbox.common.MapboxCommonLogger;
import com.mapbox.common.location.DeviceLocationProvider;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import o5.C1510j;
import o5.C1514n;
import o5.InterfaceC1505e;

/* loaded from: classes.dex */
public abstract class BaseDeviceLocationProvider extends BaseLocationProvider implements DeviceLocationProvider {
    private static final Companion Companion = null;

    @Deprecated
    private static final String TAG = "DeviceLocationProvider";
    private final Context context;
    private DeviceLocationProviderMode currentMode;
    private final InterfaceC1505e locationUpdatePendingIntent$delegate;
    private final LocationProviderRequest request;
    public DeviceLocationProviderState state;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    public enum DeviceLocationProviderMode extends Enum<DeviceLocationProviderMode> {
        private static final /* synthetic */ DeviceLocationProviderMode[] $VALUES = null;
        public static final DeviceLocationProviderMode CALLBACK = null;
        public static final DeviceLocationProviderMode NONE = null;
        public static final DeviceLocationProviderMode PENDING_INTENT = null;

        private static final /* synthetic */ DeviceLocationProviderMode[] $values() {
            return new DeviceLocationProviderMode[]{NONE, CALLBACK, PENDING_INTENT};
        }

        static {
            NONE = new DeviceLocationProviderMode("NONE", 0);
            CALLBACK = new DeviceLocationProviderMode("CALLBACK", 1);
            PENDING_INTENT = new DeviceLocationProviderMode("PENDING_INTENT", 2);
            $VALUES = $values();
        }

        DeviceLocationProviderMode(String r12, int r22) {
        }

        public static DeviceLocationProviderMode valueOf(String r12) {
            return (DeviceLocationProviderMode) Enum.valueOf(DeviceLocationProviderMode.class, r12);
        }

        public static DeviceLocationProviderMode[] values() {
            return (DeviceLocationProviderMode[]) $VALUES.clone();
        }
    }

    public enum DeviceLocationProviderState extends Enum<DeviceLocationProviderState> {
        private static final /* synthetic */ DeviceLocationProviderState[] $VALUES = null;
        public static final DeviceLocationProviderState STARTED = null;
        public static final DeviceLocationProviderState STARTING = null;
        public static final DeviceLocationProviderState STOPPED = null;
        public static final DeviceLocationProviderState STOPPING = null;

        private static final /* synthetic */ DeviceLocationProviderState[] $values() {
            return new DeviceLocationProviderState[]{STOPPED, STOPPING, STARTED, STARTING};
        }

        static {
            STOPPED = new DeviceLocationProviderState("STOPPED", 0);
            STOPPING = new DeviceLocationProviderState("STOPPING", 1);
            STARTED = new DeviceLocationProviderState("STARTED", 2);
            STARTING = new DeviceLocationProviderState("STARTING", 3);
            $VALUES = $values();
        }

        DeviceLocationProviderState(String r12, int r22) {
        }

        public static DeviceLocationProviderState valueOf(String r12) {
            return (DeviceLocationProviderState) Enum.valueOf(DeviceLocationProviderState.class, r12);
        }

        public static DeviceLocationProviderState[] values() {
            return (DeviceLocationProviderState[]) $VALUES.clone();
        }
    }

    public final class LocationCancelable implements Cancelable {
        private final AtomicBoolean isCanceled;
        final /* synthetic */ BaseDeviceLocationProvider this$0;

        public LocationCancelable(BaseDeviceLocationProvider r22) {
            this.this$0 = r22;
            this.isCanceled = new AtomicBoolean(false);
        }

        @Override // com.mapbox.common.Cancelable
        public void cancel() {
            this.isCanceled.set(true);
        }

        public final void invokeIfNotCanceled(B5.a r32) {
            l.g(r32, "cb");
            if (this.isCanceled.get() == false) goto L6;
            MapboxCommonLogger.INSTANCE.logW$common_release(LocationServiceImpl.TAG, "Operation to get last location was canceled");
            return;
        L6:
            r32.invoke();
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r02 = new int[DeviceLocationProviderState.values().length];
            r02[DeviceLocationProviderState.STARTING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r02[DeviceLocationProviderState.STARTED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r02[DeviceLocationProviderState.STOPPED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r02[DeviceLocationProviderState.STOPPING.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            $EnumSwitchMapping$0 = r02;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public BaseDeviceLocationProvider(Context r22, LocationProviderRequest r32) {
        l.g(r22, "context");
        this.context = r22;
        this.request = r32;
        this.state = DeviceLocationProviderState.STOPPED;
        this.locationUpdatePendingIntent$delegate = I2.b.L(new BaseDeviceLocationProvider$locationUpdatePendingIntent$2(this));
        this.currentMode = DeviceLocationProviderMode.NONE;
    }

    public static /* synthetic */ void getPersistentId$annotations() {
    }

    public static /* synthetic */ void getState$annotations() {
    }

    @Override // com.mapbox.common.location.BaseLocationProvider, com.mapbox.common.location.LocationProvider
    public synchronized void addLocationObserver(LocationObserver r22) {
        monitor-enter(this);
        l.g(r22, "observer");     // Catch: Throwable -> L6
        super.addLocationObserver(r22);     // Catch: Throwable -> L6
        start();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public abstract void doStart();

    public abstract void doStop();

    public abstract List<Location> extractResult(Intent r12);

    public final Context getContext() {
        return this.context;
    }

    public final DeviceLocationProviderMode getCurrentMode() {
        return this.currentMode;
    }

    public final PendingIntent getLocationUpdatePendingIntent() {
        Object r02 = this.locationUpdatePendingIntent$delegate.getValue();
        l.f(r02, "<get-locationUpdatePendingIntent>(...)");
        return (PendingIntent) r02;
    }

    public String getName() {
        return DeviceLocationProvider.DefaultImpls.getName(this);
    }

    public abstract int getPersistentId();

    public final LocationProviderRequest getRequest() {
        return this.request;
    }

    @Override // com.mapbox.common.location.BaseLocationProvider
    public synchronized void notifyLocationUpdate(List<? extends Location> r32) {
        monitor-enter(this);
        l.g(r32, "locations");     // Catch: Throwable -> L7
        if (this.state != DeviceLocationProviderState.STARTED) goto L9;
        super.notifyLocationUpdate(r32);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.location.BaseLocationProvider, com.mapbox.common.location.LocationProvider
    public synchronized void removeLocationObserver(LocationObserver r22) {
        monitor-enter(this);
        l.g(r22, "observer");     // Catch: Throwable -> L7
        super.removeLocationObserver(r22);     // Catch: Throwable -> L7
        if (getObservers().isEmpty() == false) goto L9;
        stop();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public abstract void removeLocationUpdates(PendingIntent r12);

    public abstract void requestLocationUpdates(PendingIntent r12);

    public final void setCurrentMode(DeviceLocationProviderMode r22) {
        l.g(r22, "<set-?>");
        this.currentMode = r22;
    }

    public final void start() {
        MapboxCommonLogger r32 = MapboxCommonLogger.INSTANCE;     // Catch: Throwable -> L13
        r32.logD$common_release(TAG, "Start called for " + this + ", state=" + this.state);     // Catch: Throwable -> L13
        int r22 = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];     // Catch: Throwable -> L13
        if (r22 != 1) goto L6;
    L15:
        r32.logW$common_release(TAG, "Skipping request to start: state == " + this.state);     // Catch: Throwable -> L13
    L16:
        Object r12 = C1514n.f14137a;     // Catch: Throwable -> L13
    L19:
        Throwable r13 = C1510j.a(r12);
        if (r13 == null) goto L25;
        MapboxCommonLogger.INSTANCE.logE$common_release(TAG, "Failed to start: state=" + this.state + ' ' + r13);
        this.state = DeviceLocationProviderState.STOPPED;
        return;
    L25:
        return;
    L6:
        if (r22 == 2) goto L15;
        if (r22 != 3) goto L10;
    L12:
        this.state = DeviceLocationProviderState.STARTING;     // Catch: Throwable -> L13
        doStart();     // Catch: Throwable -> L13
        goto L16
    L10:
        if (r22 == 4) goto L12;
    L13:
        th = move-exception;
        r12 = h.s(th);
        goto L19
    }

    public final synchronized void stop() {
        monitor-enter(this);
        MapboxCommonLogger r32 = MapboxCommonLogger.INSTANCE;     // Catch: Throwable -> L14
        r32.logD$common_release(TAG, "Stop called for " + this + " state=" + this.state);     // Catch: Throwable -> L14
        int r22 = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];     // Catch: Throwable -> L14
        if (r22 != 1) goto L7;
    L16:
        this.state = DeviceLocationProviderState.STOPPING;     // Catch: Throwable -> L14
        doStop();     // Catch: Throwable -> L14
    L17:
        Object r12 = C1514n.f14137a;     // Catch: Throwable -> L14
    L20:
        Throwable r13 = C1510j.a(r12);     // Catch: Throwable -> L24
        if (r13 == null) goto L26;
        MapboxCommonLogger.INSTANCE.logE$common_release(TAG, "Failed to stop: state=" + this.state + ' ' + r13);     // Catch: Throwable -> L24
    L26:
        monitor-exit(this);
        return;
    L7:
        if (r22 == 2) goto L16;
        if (r22 != 3) goto L11;
    L13:
        r32.logW$common_release(TAG, "Skipping request to stop: state == " + this.state);     // Catch: Throwable -> L14
        goto L17
    L11:
        if (r22 == 4) goto L13;
    L24:
        th = move-exception;
        throw th;
    L14:
        th = move-exception;
        r12 = h.s(th);     // Catch: Throwable -> L24
        goto L20
    }

    @Override // com.mapbox.common.location.BaseLocationProvider, com.mapbox.common.location.LocationProvider
    public synchronized void addLocationObserver(LocationObserver r22, Looper r32) {
        monitor-enter(this);
        l.g(r22, "observer");     // Catch: Throwable -> L6
        l.g(r32, "looper");     // Catch: Throwable -> L6
        super.addLocationObserver(r22, r32);     // Catch: Throwable -> L6
        start();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
