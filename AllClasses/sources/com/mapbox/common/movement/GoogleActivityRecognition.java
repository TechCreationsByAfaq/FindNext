package com.mapbox.common.movement;

import B5.c;
import Q2.C0447b;
import Q2.C0448c;
import Q2.C0449d;
import Q2.C0450e;
import Q2.C0452g;
import android.app.PendingIntent;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.google.android.gms.location.ActivityRecognitionResult;
import com.google.android.gms.tasks.Task;
import com.google.gson.internal.b;
import com.mapbox.common.MapboxCommonLogger;
import com.mapbox.common.MovementInfo;
import com.mapbox.common.MovementMode;
import com.mapbox.common.MovementModeProvider;
import com.mapbox.common.location.GoogleDeviceLocationProviderKt;
import com.mapbox.common.location.LocationServiceUtils;
import com.mapbox.common.location.a;
import com.mapbox.common.movement.ActivityRecognitionClient;
import g1.AbstractC1126h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import o5.C1507g;
import o5.InterfaceC1505e;
import p5.AbstractC1557w;

/* loaded from: classes.dex */
public final class GoogleActivityRecognition implements ActivityRecognitionClient {
    private static final long ACTIVITY_DETECTION_INTERVAL_MILLIS = 1000;
    public static final String ACTIVITY_UPDATES_ACTION = "com.mapbox.common.movement.action.ACTIVITY_RECOGNITION_UPDATES";
    private static final int ACTIVITY_UPDATES_CODE = 1000;
    public static final Companion Companion = null;
    public static final String GOOGLE_ACTIVITY_RECOGNITION_CLIENT = "com.google.android.gms.location.ActivityRecognitionClient";
    public static final String TAG = "ActivityRecognitionObserver";
    private static final int TRANSITION_API_CONFIDENCE_SCORE = 85;
    private static final InterfaceC1505e TRANSITION_API_MONITORING_TYPES$delegate = null;
    private static boolean googlePlayActivityRecognitionBundled;
    private final ProxyGoogleActivityRecognitionClient activityClient;
    private final IntentFilter activityUpdatesIntentFilter;
    private final InterfaceC1505e activityUpdatesPendingIntent$delegate;
    private final GoogleActivityRecognition$broadcast$1 broadcast;
    private final Context context;
    private boolean isSubscribed;
    private final Mode mode;
    private final CopyOnWriteArrayList<ActivityRecognitionClient.Observer> observers;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public static /* synthetic */ void a(String r02, Exception r12) {
            withLogs$lambda$7(r02, r12);
        }

        public static final /* synthetic */ List access$getTRANSITION_API_MONITORING_TYPES(Companion r02) {
            return r02.getTRANSITION_API_MONITORING_TYPES();
        }

        public static final /* synthetic */ Task access$withLogs(Companion r02, Task r12, String r22) {
            return r02.withLogs(r12, r22);
        }

        public static /* synthetic */ void b(c r02, Object r12) {
            withLogs$lambda$6(r02, r12);
        }

        private final MovementMode fromGmsType(int r22) {
            if (r22 == 0) goto L20;
            if (r22 == 1) goto L26;
            if (r22 == 2) goto L25;
            if (r22 == 3) goto L24;
            if (r22 == 7) goto L23;
            if (r22 == 8) goto L22;
            return null;
        L22:
            return MovementMode.RUNNING;
        L23:
            return MovementMode.WALKING;
        L24:
            return MovementMode.STATIONARY;
        L25:
            return MovementMode.ON_FOOT;
        L26:
            return MovementMode.CYCLING;
        L20:
            return MovementMode.IN_VEHICLE;
        }

        public static /* synthetic */ void getACTIVITY_UPDATES_ACTION$annotations() {
        }

        public static /* synthetic */ void getGooglePlayActivityRecognitionBundled$common_release$annotations() {
        }

        private final List<C0447b> getTRANSITION_API_MONITORING_TYPES() {
            return (List) GoogleActivityRecognition.access$getTRANSITION_API_MONITORING_TYPES$delegate$cp().getValue();
        }

        private final MovementInfo toMovementInfo(C0450e r6, MovementModeProvider r7) {
            if (r6 == null) goto L24;
            List r62 = r6.f5777a;
            if (r62 == null) goto L25;
            ArrayList r12 = new ArrayList();
            Iterator r63 = r62.iterator();
        L8:
            if (r63.hasNext() == false) goto L18;
            C0448c r22 = (C0448c) r63.next();
            if (r22.f5770b == 0) goto L12;
        L11:
            C1507g r42 = null;
        L15:
            if (r42 == null) goto L8;
            r12.add(r42);
            goto L8
        L12:
            MovementMode r23 = GoogleActivityRecognition.Companion.fromGmsType(r22.f5769a);
            if (r23 == null) goto L11;
            r42 = new C1507g(r23, Integer.valueOf(GoogleActivityRecognition.TRANSITION_API_CONFIDENCE_SCORE));
            goto L15
        L18:
            return new MovementInfo(new HashMap(AbstractC1557w.c0(r12)), r7);
        L25:
            return null;
        L24:
            return null;
        }

        public static /* synthetic */ MovementInfo toMovementInfo$default(Companion r02, C0450e r12, MovementModeProvider r22, int r32, Object r42) {
            if ((r32 & 1) == 0) goto L6;
            r22 = MovementModeProvider.SYSTEM;
        L6:
            return r02.toMovementInfo(r12, r22);
        }

        private final <T> Task<T> withLogs(Task<T> r42, String r52) {
            Task<T> r43 = r42.addOnSuccessListener(new a(new GoogleActivityRecognition$Companion$withLogs$1(r52), 5)).addOnFailureListener(new b(r52, 6));
            l.f(r43, "name: String): Task<T> {…lure: $it\")\n            }");
            return r43;
        }

        private static final void withLogs$lambda$6(c r12, Object r22) {
            l.g(r12, "$tmp0");
            r12.invoke(r22);
        }

        private static final void withLogs$lambda$7(String r22, Exception r32) {
            l.g(r22, "$name");
            l.g(r32, "it");
            MapboxCommonLogger.INSTANCE.logD$common_release(GoogleActivityRecognition.TAG, r22 + " failure: " + r32);
        }

        public final boolean getGooglePlayActivityRecognitionBundled$common_release() {
            return GoogleActivityRecognition.access$getGooglePlayActivityRecognitionBundled$cp();
        }

        public final boolean isAvailable$common_release() {
            if (LocationServiceUtils.getGooglePlayServicesBundled() == true) goto L5;
        L11:
            return false;
        L5:
            if (getGooglePlayActivityRecognitionBundled$common_release() == false) goto L11;
            if (ProxyGoogleActivityRecognitionClient.Companion.getAvailable$common_release() == false) goto L11;
            if (GoogleDeviceLocationProviderKt.getGooglePlayServicesHelper().isGooglePlayServicesReady() == false) goto L11;
            return true;
        }

        public final void setGooglePlayActivityRecognitionBundled$common_release(boolean r12) {
            GoogleActivityRecognition.access$setGooglePlayActivityRecognitionBundled$cp(r12);
        }

        private Companion() {
        }

        public static /* synthetic */ MovementInfo toMovementInfo$default(Companion r02, ActivityRecognitionResult r12, MovementModeProvider r22, int r32, Object r42) {
            if ((r32 & 1) == 0) goto L6;
            r22 = MovementModeProvider.SYSTEM;
        L6:
            return r02.toMovementInfo(r12, r22);
        }

        private final MovementInfo toMovementInfo(ActivityRecognitionResult r7, MovementModeProvider r8) {
            if (r7 == null) goto L26;
            ArrayList r72 = r7.f10491a;
            if (r72 == null) goto L27;
            ArrayList r12 = new ArrayList();
            Iterator r73 = r72.iterator();
        L8:
            if (r73.hasNext() == false) goto L20;
            C0452g r22 = (C0452g) r73.next();
            Companion r32 = GoogleActivityRecognition.Companion;
            int r42 = r22.f5787a;
            if (r42 > 22) goto L12;
            if (r42 < 0) goto L12;
        L13:
            MovementMode r33 = r32.fromGmsType(r42);
            if (r33 == null) goto L16;
            C1507g r43 = new C1507g(r33, Integer.valueOf(r22.f5788b));
        L17:
            if (r43 == null) goto L8;
            r12.add(r43);
            goto L8
        L16:
            r43 = null;
        L12:
            r42 = 4;
            goto L13
        L20:
            return new MovementInfo(new HashMap(AbstractC1557w.c0(r12)), r8);
        L27:
            return null;
        L26:
            return null;
        }
    }

    public enum Mode extends Enum<Mode> {
        private static final /* synthetic */ Mode[] $VALUES = null;
        public static final Mode SAMPLING_API = null;
        public static final Mode TRANSITION_API = null;

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{TRANSITION_API, SAMPLING_API};
        }

        static {
            TRANSITION_API = new Mode("TRANSITION_API", 0);
            SAMPLING_API = new Mode("SAMPLING_API", 1);
            $VALUES = $values();
        }

        Mode(String r12, int r22) {
        }

        public static Mode valueOf(String r12) {
            return (Mode) Enum.valueOf(Mode.class, r12);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r02 = new int[Mode.values().length];
            r02[Mode.TRANSITION_API.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r02[Mode.SAMPLING_API.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            $EnumSwitchMapping$0 = r02;
        }
    }

    static {
        Companion = new Companion(null);
        TRANSITION_API_MONITORING_TYPES$delegate = I2.b.L(GoogleActivityRecognition$Companion$TRANSITION_API_MONITORING_TYPES$2.INSTANCE);
        googlePlayActivityRecognitionBundled = LocationServiceUtils.isOnClasspath(GOOGLE_ACTIVITY_RECOGNITION_CLIENT);
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.mapbox.common.movement.GoogleActivityRecognition$broadcast$1] */
    public GoogleActivityRecognition(Context r22, Mode r32) {
        l.g(r22, "context");
        l.g(r32, "mode");
        this.context = r22;
        this.mode = r32;
        this.observers = new CopyOnWriteArrayList();
        this.activityClient = new ProxyGoogleActivityRecognitionClient(r22);
        this.activityUpdatesIntentFilter = new IntentFilter(ACTIVITY_UPDATES_ACTION);
        this.activityUpdatesPendingIntent$delegate = I2.b.L(new GoogleActivityRecognition$activityUpdatesPendingIntent$2(this));
        this.broadcast = new GoogleActivityRecognition$broadcast$1(this);
    }

    public static final /* synthetic */ Context access$getContext$p(GoogleActivityRecognition r02) {
        return r02.context;
    }

    public static final /* synthetic */ boolean access$getGooglePlayActivityRecognitionBundled$cp() {
        return googlePlayActivityRecognitionBundled;
    }

    public static final /* synthetic */ Mode access$getMode$p(GoogleActivityRecognition r02) {
        return r02.mode;
    }

    public static final /* synthetic */ CopyOnWriteArrayList access$getObservers$p(GoogleActivityRecognition r02) {
        return r02.observers;
    }

    public static final /* synthetic */ InterfaceC1505e access$getTRANSITION_API_MONITORING_TYPES$delegate$cp() {
        return TRANSITION_API_MONITORING_TYPES$delegate;
    }

    public static final /* synthetic */ void access$setGooglePlayActivityRecognitionBundled$cp(boolean r02) {
        googlePlayActivityRecognitionBundled = r02;
    }

    private final String activityRecognitionPermissionName() {
        if (Build.VERSION.SDK_INT < 29) goto L5;
        return "android.permission.ACTIVITY_RECOGNITION";
    L5:
        return "com.google.android.gms.permission.ACTIVITY_RECOGNITION";
    }

    private final PendingIntent getActivityUpdatesPendingIntent() {
        Object r02 = this.activityUpdatesPendingIntent$delegate.getValue();
        l.f(r02, "<get-activityUpdatesPendingIntent>(...)");
        return (PendingIntent) r02;
    }

    private final boolean hasActivityRecognitionPermission() {
        if (AbstractC1126h.checkSelfPermission(this.context, activityRecognitionPermissionName()) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    public void addObserver(ActivityRecognitionClient.Observer r22) {
        l.g(r22, "observer");
        this.observers.add(r22);
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    public boolean isPlatformActivityRecognitionAvailable() {
        return hasActivityRecognitionPermission();
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    public void removeObserver(ActivityRecognitionClient.Observer r22) {
        l.g(r22, "observer");
        this.observers.remove(r22);
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    public synchronized void start() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.isSubscribed == false) goto L7;
    L19:
        MapboxCommonLogger.INSTANCE.logD$common_release(TAG, "start() skipped. isSubscribed: " + this.isSubscribed + ", has permission: " + hasActivityRecognitionPermission());     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L7:
        if (hasActivityRecognitionPermission() == false) goto L19;
        this.isSubscribed = true;     // Catch: Throwable -> L14
        AbstractC1126h.registerReceiver(this.context, this.broadcast, this.activityUpdatesIntentFilter, 2);     // Catch: Throwable -> L14
        int r12 = WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()];     // Catch: Throwable -> L14
        if (r12 == 1) goto L16;
        if (r12 != 2) goto L17;
        Companion.access$withLogs(Companion, this.activityClient.requestActivityUpdates(ACTIVITY_DETECTION_INTERVAL_MILLIS, getActivityUpdatesPendingIntent()), "requestActivityUpdates");     // Catch: Throwable -> L14
    L17:
        monitor-exit(this);
        return;
    L16:
        Companion r02 = Companion;     // Catch: Throwable -> L14
        Companion.access$withLogs(r02, this.activityClient.requestActivityTransitionUpdates(new C0449d(Companion.access$getTRANSITION_API_MONITORING_TYPES(r02), null, null, null), getActivityUpdatesPendingIntent()), "requestActivityTransitionUpdates");     // Catch: Throwable -> L14
        goto L17
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    public synchronized void stop() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.isSubscribed == true) goto L7;
    L20:
        MapboxCommonLogger.INSTANCE.logD$common_release(TAG, "stop() skipped. isSubscribed: " + this.isSubscribed + ", has permission: " + hasActivityRecognitionPermission());     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L7:
        if (hasActivityRecognitionPermission() == false) goto L20;
        this.isSubscribed = false;     // Catch: Throwable -> L15
        this.context.unregisterReceiver(this.broadcast);     // Catch: Throwable -> L15
        int r02 = WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()];     // Catch: Throwable -> L15
        if (r02 != 1) goto L12;
        Companion.access$withLogs(Companion, this.activityClient.removeActivityTransitionUpdates(getActivityUpdatesPendingIntent()), "removeActivityTransitionUpdates");     // Catch: Throwable -> L15
    L18:
        monitor-exit(this);
        return;
    L12:
        if (r02 != 2) goto L18;
        Companion.access$withLogs(Companion, this.activityClient.removeActivityUpdates(getActivityUpdatesPendingIntent()), "removeActivityUpdates");     // Catch: Throwable -> L15
        goto L18
    }

    public /* synthetic */ GoogleActivityRecognition(Context r12, Mode r22, int r32, f r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = Mode.TRANSITION_API;
    L5:
        this(r12, r22);
    }
}
