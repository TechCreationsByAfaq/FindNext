package com.mapbox.common.movement;

import I2.b;
import Q2.C0449d;
import android.app.PendingIntent;
import android.content.Context;
import com.google.android.gms.common.internal.AbstractC0871f;
import com.google.android.gms.location.ActivityRecognition;
import com.google.android.gms.tasks.Task;
import com.mapbox.common.location.FailedTask;
import com.mapbox.common.location.IncompatibleGooglePlayServicesActivityRecognitionVersion;
import java.lang.reflect.Method;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import o5.InterfaceC1505e;

/* loaded from: classes.dex */
public final class ProxyGoogleActivityRecognitionClient {
    public static final Companion Companion = null;
    private static final InterfaceC1505e available$delegate = null;
    private static Method removeActivityTransitionUpdates;
    private static Method removeActivityUpdates;
    private static Method requestActivityTransitionUpdates;
    private static Method requestActivityUpdates;
    private final Object googleActivityRecognitionClient;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final boolean getAvailable$common_release() {
            return ((Boolean) ProxyGoogleActivityRecognitionClient.access$getAvailable$delegate$cp().getValue()).booleanValue();
        }

        public final void verifyAndCacheMethods$common_release() {
            Companion r7 = ProxyGoogleActivityRecognitionClient.Companion;     // Catch: SecurityException -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
            Method r72 = com.google.android.gms.location.ActivityRecognitionClient.class.getMethod("requestActivityTransitionUpdates", new Class[]{C0449d.class, PendingIntent.class});     // Catch: SecurityException -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
            l.f(r72, "getMethod(\n            \"…t::class.java\n          )");     // Catch: SecurityException -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
            ProxyGoogleActivityRecognitionClient.access$setRequestActivityTransitionUpdates$cp(r72);     // Catch: SecurityException -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
            Method r02 = com.google.android.gms.location.ActivityRecognitionClient.class.getMethod("requestActivityUpdates", new Class[]{Long.TYPE, PendingIntent.class});     // Catch: SecurityException -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
            l.f(r02, "getMethod(\n            \"…::class.java,\n          )");     // Catch: SecurityException -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
            ProxyGoogleActivityRecognitionClient.access$setRequestActivityUpdates$cp(r02);     // Catch: SecurityException -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
            Method r03 = com.google.android.gms.location.ActivityRecognitionClient.class.getMethod("removeActivityTransitionUpdates", new Class[]{PendingIntent.class});     // Catch: SecurityException -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
            l.f(r03, "getMethod(\n            \"…::class.java,\n          )");     // Catch: SecurityException -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
            ProxyGoogleActivityRecognitionClient.access$setRemoveActivityTransitionUpdates$cp(r03);     // Catch: SecurityException -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
            Method r04 = com.google.android.gms.location.ActivityRecognitionClient.class.getMethod("removeActivityUpdates", new Class[]{PendingIntent.class});     // Catch: SecurityException -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
            l.f(r04, "getMethod(\n            \"…t::class.java\n          )");     // Catch: SecurityException -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
            ProxyGoogleActivityRecognitionClient.access$setRemoveActivityUpdates$cp(r04);     // Catch: SecurityException -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
            return;
        L9:
            e = move-exception;
            throw new IncompatibleGooglePlayServicesActivityRecognitionVersion(e);
        L7:
            e = move-exception;
            throw new IncompatibleGooglePlayServicesActivityRecognitionVersion(e);
        L5:
            e = move-exception;
            throw new IncompatibleGooglePlayServicesActivityRecognitionVersion(e);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        available$delegate = b.L(ProxyGoogleActivityRecognitionClient$Companion$available$2.INSTANCE);
    }

    public ProxyGoogleActivityRecognitionClient(Context r22) {
        l.g(r22, "context");
        com.google.android.gms.location.ActivityRecognitionClient r23 = ActivityRecognition.getClient(r22);
        l.f(r23, "getClient(context)");
        this.googleActivityRecognitionClient = r23;
    }

    public static final /* synthetic */ InterfaceC1505e access$getAvailable$delegate$cp() {
        return available$delegate;
    }

    public static final /* synthetic */ void access$setRemoveActivityTransitionUpdates$cp(Method r02) {
        removeActivityTransitionUpdates = r02;
    }

    public static final /* synthetic */ void access$setRemoveActivityUpdates$cp(Method r02) {
        removeActivityUpdates = r02;
    }

    public static final /* synthetic */ void access$setRequestActivityTransitionUpdates$cp(Method r02) {
        requestActivityTransitionUpdates = r02;
    }

    public static final /* synthetic */ void access$setRequestActivityUpdates$cp(Method r02) {
        requestActivityUpdates = r02;
    }

    public final Task<Void> removeActivityTransitionUpdates(PendingIntent r52) {
        l.g(r52, AbstractC0871f.KEY_PENDING_INTENT);
        Method r02 = removeActivityTransitionUpdates;     // Catch: Exception -> L6
        if (r02 == null) goto L8;
        Object r53 = r02.invoke(this.googleActivityRecognitionClient, new Object[]{r52});     // Catch: Exception -> L6
        l.e(r53, "null cannot be cast to non-null type com.google.android.gms.tasks.Task<java.lang.Void>");     // Catch: Exception -> L6
        return (Task) r53;
    L8:
        l.l("removeActivityTransitionUpdates");     // Catch: Exception -> L6
        throw null;     // Catch: Exception -> L6
    L6:
        e = move-exception;
        return new FailedTask(e);
    }

    public final Task<Void> removeActivityUpdates(PendingIntent r52) {
        l.g(r52, AbstractC0871f.KEY_PENDING_INTENT);
        Method r02 = removeActivityUpdates;     // Catch: Exception -> L6
        if (r02 == null) goto L8;
        Object r53 = r02.invoke(this.googleActivityRecognitionClient, new Object[]{r52});     // Catch: Exception -> L6
        l.e(r53, "null cannot be cast to non-null type com.google.android.gms.tasks.Task<java.lang.Void>");     // Catch: Exception -> L6
        return (Task) r53;
    L8:
        l.l("removeActivityUpdates");     // Catch: Exception -> L6
        throw null;     // Catch: Exception -> L6
    L6:
        e = move-exception;
        return new FailedTask(e);
    }

    public final Task<Void> requestActivityTransitionUpdates(C0449d r52, PendingIntent r6) {
        l.g(r52, "activityTransitionRequest");
        l.g(r6, AbstractC0871f.KEY_PENDING_INTENT);
        Method r02 = requestActivityTransitionUpdates;     // Catch: Exception -> L6
        if (r02 == null) goto L8;
        Object r53 = r02.invoke(this.googleActivityRecognitionClient, new Object[]{r52, r6});     // Catch: Exception -> L6
        l.e(r53, "null cannot be cast to non-null type com.google.android.gms.tasks.Task<java.lang.Void>");     // Catch: Exception -> L6
        return (Task) r53;
    L8:
        l.l("requestActivityTransitionUpdates");     // Catch: Exception -> L6
        throw null;     // Catch: Exception -> L6
    L6:
        e = move-exception;
        return new FailedTask(e);
    }

    public final Task<Void> requestActivityUpdates(long r42, PendingIntent r6) {
        l.g(r6, "callbackIntent");
        Method r02 = requestActivityUpdates;     // Catch: Exception -> L6
        if (r02 == null) goto L8;
        Object r43 = r02.invoke(this.googleActivityRecognitionClient, new Object[]{Long.valueOf(r42), r6});     // Catch: Exception -> L6
        l.e(r43, "null cannot be cast to non-null type com.google.android.gms.tasks.Task<java.lang.Void>");     // Catch: Exception -> L6
        return (Task) r43;
    L8:
        l.l("requestActivityUpdates");     // Catch: Exception -> L6
        throw null;     // Catch: Exception -> L6
    L6:
        e = move-exception;
        return new FailedTask(e);
    }
}
