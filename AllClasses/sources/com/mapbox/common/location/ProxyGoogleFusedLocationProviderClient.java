package com.mapbox.common.location;

import Q2.o;
import Q2.r;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC0871f;
import com.google.android.gms.internal.location.zzbi;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import com.mapbox.common.FeatureTelemetryCounter;
import com.mapbox.common.MapboxCommonLogger;
import com.mapbox.common.movement.GoogleActivityRecognition;
import java.lang.reflect.Method;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import o5.InterfaceC1505e;

/* loaded from: classes.dex */
public final class ProxyGoogleFusedLocationProviderClient {
    public static final Companion Companion = null;
    private static final String GOOGLE_FUSED_LOCATION_PROVIDER_CLIENT = "com.google.android.gms.location.FusedLocationProviderClient";
    private static final InterfaceC1505e available$delegate = null;
    private static Method getLastLocation;
    public static Method removeLocationUpdatesCallback;
    public static Method removeLocationUpdatesPendingIntent;
    public static Method requestLocationUpdatesCallback;
    public static Method requestLocationUpdatesPendingIntent;
    private Object googleFusedLocationProviderClient;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public static /* synthetic */ void getRemoveLocationUpdatesCallback$annotations() {
        }

        public static /* synthetic */ void getRemoveLocationUpdatesPendingIntent$annotations() {
        }

        public static /* synthetic */ void getRequestLocationUpdatesCallback$annotations() {
        }

        public static /* synthetic */ void getRequestLocationUpdatesPendingIntent$annotations() {
        }

        public final boolean getAvailable$common_release() {
            return ((Boolean) ProxyGoogleFusedLocationProviderClient.access$getAvailable$delegate$cp().getValue()).booleanValue();
        }

        public final Method getRemoveLocationUpdatesCallback() {
            Method r02 = ProxyGoogleFusedLocationProviderClient.removeLocationUpdatesCallback;
            if (r02 == null) goto L5;
            return r02;
        L5:
            l.l("removeLocationUpdatesCallback");
            throw null;
        }

        public final Method getRemoveLocationUpdatesPendingIntent() {
            Method r02 = ProxyGoogleFusedLocationProviderClient.removeLocationUpdatesPendingIntent;
            if (r02 == null) goto L5;
            return r02;
        L5:
            l.l("removeLocationUpdatesPendingIntent");
            throw null;
        }

        public final Method getRequestLocationUpdatesCallback() {
            Method r02 = ProxyGoogleFusedLocationProviderClient.requestLocationUpdatesCallback;
            if (r02 == null) goto L5;
            return r02;
        L5:
            l.l("requestLocationUpdatesCallback");
            throw null;
        }

        public final Method getRequestLocationUpdatesPendingIntent() {
            Method r02 = ProxyGoogleFusedLocationProviderClient.requestLocationUpdatesPendingIntent;
            if (r02 == null) goto L5;
            return r02;
        L5:
            l.l("requestLocationUpdatesPendingIntent");
            throw null;
        }

        public final void setRemoveLocationUpdatesCallback(Method r22) {
            l.g(r22, "<set-?>");
            ProxyGoogleFusedLocationProviderClient.removeLocationUpdatesCallback = r22;
        }

        public final void setRemoveLocationUpdatesPendingIntent(Method r22) {
            l.g(r22, "<set-?>");
            ProxyGoogleFusedLocationProviderClient.removeLocationUpdatesPendingIntent = r22;
        }

        public final void setRequestLocationUpdatesCallback(Method r22) {
            l.g(r22, "<set-?>");
            ProxyGoogleFusedLocationProviderClient.requestLocationUpdatesCallback = r22;
        }

        public final void setRequestLocationUpdatesPendingIntent(Method r22) {
            l.g(r22, "<set-?>");
            ProxyGoogleFusedLocationProviderClient.requestLocationUpdatesPendingIntent = r22;
        }

        public final boolean verifyAndCacheMethods$common_release() {
        L10:
            e = move-exception;
            MapboxCommonLogger.INSTANCE.logW$common_release(GoogleActivityRecognition.TAG, "Required class not found: " + e.getMessage());
            return false;
        L8:
            e = move-exception;
            MapboxCommonLogger.INSTANCE.logW$common_release(GoogleActivityRecognition.TAG, "Required method not found: " + e.getMessage());
            throw new IncompatibleGooglePlayServicesLocationVersion();
        L6:
            e = move-exception;
            MapboxCommonLogger.INSTANCE.logW$common_release(GoogleActivityRecognition.TAG, "Required method not accessible: " + e.getMessage());
            throw new IncompatibleGooglePlayServicesLocationVersion();
        L4:
            if (FusedLocationProviderClient.class.isInterface() == false) goto L12;
            FeatureTelemetryCounter.create("common/location/googlePlay21").increment();     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
        L13:
            Companion r12 = ProxyGoogleFusedLocationProviderClient.Companion;     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            Method r13 = FusedLocationProviderClient.class.getMethod("requestLocationUpdates", new Class[]{LocationRequest.class, o.class, Looper.class});     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            l.f(r13, "getMethod(\n             …ss.java\n                )");     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            r12.setRequestLocationUpdatesCallback(r13);     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            Method r02 = FusedLocationProviderClient.class.getMethod("requestLocationUpdates", new Class[]{LocationRequest.class, PendingIntent.class});     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            l.f(r02, "getMethod(\n             …s.java,\n                )");     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            r12.setRequestLocationUpdatesPendingIntent(r02);     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            Method r03 = FusedLocationProviderClient.class.getMethod("removeLocationUpdates", new Class[]{o.class});     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            l.f(r03, "getMethod(\n             …s.java,\n                )");     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            r12.setRemoveLocationUpdatesCallback(r03);     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            Method r04 = FusedLocationProviderClient.class.getMethod("removeLocationUpdates", new Class[]{PendingIntent.class});     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            l.f(r04, "getMethod(\n             …ss.java\n                )");     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            r12.setRemoveLocationUpdatesPendingIntent(r04);     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            Method r05 = FusedLocationProviderClient.class.getMethod("getLastLocation", new Class[0]);     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            l.f(r05, "getMethod(\"getLastLocation\")");     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            ProxyGoogleFusedLocationProviderClient.access$setGetLastLocation$cp(r05);     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
        L23:
            return true;
        L12:
            FeatureTelemetryCounter.create("common/location/googlePlay18to20").increment();     // Catch: SecurityException -> L6 NoSuchMethodException -> L8 ClassNotFoundException -> L10
            goto L13
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        available$delegate = I2.b.L(ProxyGoogleFusedLocationProviderClient$Companion$available$2.INSTANCE);
    }

    public ProxyGoogleFusedLocationProviderClient(Context r22) {
        l.g(r22, "context");
        int r02 = r.f5820a;
        this.googleFusedLocationProviderClient = new zzbi(r22);
    }

    public static final /* synthetic */ InterfaceC1505e access$getAvailable$delegate$cp() {
        return available$delegate;
    }

    public static final /* synthetic */ void access$setGetLastLocation$cp(Method r02) {
        getLastLocation = r02;
    }

    public static /* synthetic */ void getGoogleFusedLocationProviderClient$annotations() {
    }

    public final Object getGoogleFusedLocationProviderClient() {
        return this.googleFusedLocationProviderClient;
    }

    public final Task<android.location.Location> getLastLocation() {
        Method r02 = getLastLocation;     // Catch: Exception -> L5
        if (r02 != null) goto L12;
        l.l("getLastLocation");     // Catch: Exception -> L5
        throw null;     // Catch: Exception -> L5
    L12:
        return (Task) r02.invoke(this.googleFusedLocationProviderClient, new Object[0]);
    L5:
        e = move-exception;
        return new FailedTask(e);
    }

    public final Task<Void> removeLocationUpdates(o r52) {
        l.g(r52, "callback");
        return (Task) Companion.getRemoveLocationUpdatesCallback().invoke(this.googleFusedLocationProviderClient, new Object[]{r52});
    L5:
        e = move-exception;
        return new FailedTask(e);
    }

    public final Task<Void> requestLocationUpdates(LocationRequest r52, o r6, Looper r7) {
        l.g(r52, "request");
        l.g(r6, "callback");
        return (Task) Companion.getRequestLocationUpdatesCallback().invoke(this.googleFusedLocationProviderClient, new Object[]{r52, r6, r7});
    L5:
        e = move-exception;
        return new FailedTask(e);
    }

    public final void setGoogleFusedLocationProviderClient(Object r22) {
        l.g(r22, "<set-?>");
        this.googleFusedLocationProviderClient = r22;
    }

    public final Task<Void> removeLocationUpdates(PendingIntent r52) {
        l.g(r52, AbstractC0871f.KEY_PENDING_INTENT);
        return (Task) Companion.getRemoveLocationUpdatesPendingIntent().invoke(this.googleFusedLocationProviderClient, new Object[]{r52});
    L5:
        e = move-exception;
        return new FailedTask(e);
    }

    public final Task<Void> requestLocationUpdates(LocationRequest r52, PendingIntent r6) {
        l.g(r52, "request");
        l.g(r6, AbstractC0871f.KEY_PENDING_INTENT);
        return (Task) Companion.getRequestLocationUpdatesPendingIntent().invoke(this.googleFusedLocationProviderClient, new Object[]{r52, r6});
    L5:
        e = move-exception;
        return new FailedTask(e);
    }
}
