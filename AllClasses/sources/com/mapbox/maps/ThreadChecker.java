package com.mapbox.maps;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Looper;
import com.mapbox.common.MapboxSDKCommon;
import com.mapbox.maps.exception.WorkerThreadException;

/* loaded from: classes.dex */
public final class ThreadChecker {
    private static final String DEBUG_FIELD = "DEBUG";
    private static final String DEBUG_LOOKUP_FAILED = "Unable to lookup build config of application.";
    public static final ThreadChecker INSTANCE = null;
    private static final String METADATA_KEY = "com.mapbox.maps.ThreadChecker";
    private static final String METADATA_LOOKUP_FAILED = "No boolean metadata found for key com.mapbox.maps.ThreadChecker";
    private static final String TAG = "ThreadChecker";
    private static final boolean debug = false;
    private static final boolean enabled = false;

    static {
        ThreadChecker r02 = new ThreadChecker();
        INSTANCE = r02;
        enabled = r02.resolveEnabledState();
        debug = r02.resolveDebugState();
    }

    private ThreadChecker() {
    }

    private final boolean isMainThread() {
        return kotlin.jvm.internal.l.c(Thread.currentThread(), Looper.getMainLooper().getThread());
    }

    private final boolean resolveDebugState() {
        return Class.forName(MapboxSDKCommon.INSTANCE.getContext().getApplicationInfo().packageName + ".BuildConfig").getField(DEBUG_FIELD).getBoolean(null);
    L4:
        e = move-exception;
        MapboxLogger.logI(TAG, "Unable to lookup build config of application. " + e.getLocalizedMessage());
        return false;
    }

    private final boolean resolveEnabledState() {
        Context r12 = MapboxSDKCommon.INSTANCE.getContext();     // Catch: Exception -> L7
        PackageManager r22 = r12.getPackageManager();     // Catch: Exception -> L7
        kotlin.jvm.internal.l.f(r22, "context.packageManager");     // Catch: Exception -> L7
        ApplicationInfo r13 = r22.getApplicationInfo(r12.getPackageName(), 128);     // Catch: Exception -> L7
        kotlin.jvm.internal.l.f(r13, "packageManager.getApplic…ger.GET_META_DATA\n      )");     // Catch: Exception -> L7
        Bundle r14 = r13.metaData;     // Catch: Exception -> L7
        if (r14.containsKey(METADATA_KEY) == false) goto L9;
        return r14.getBoolean(METADATA_KEY);
    L9:
        return true;
    L7:
        e = move-exception;
        MapboxLogger.logI(TAG, "No boolean metadata found for key com.mapbox.maps.ThreadChecker " + e.getLocalizedMessage());
        goto L9
    }

    public final void throwIfNotMainThread() {
        if (((!enabled) | (!debug)) == false) goto L6;
        return;
    L6:
        if (isMainThread() == false) goto L9;
        return;
    L9:
        throw new WorkerThreadException();
    }
}
