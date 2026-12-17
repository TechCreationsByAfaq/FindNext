package com.mapbox.common;

import D3.i;
import K2.h;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import kotlin.jvm.internal.l;
import o5.C1509i;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class BaseMapboxInitializerKt {
    public static final /* synthetic */ String access$gatherSystemInfo(InitializerData r02, Context r12, Throwable r22) {
        return gatherSystemInfo(r02, r12, r22);
    }

    public static final /* synthetic */ boolean access$skipFurtherInitialization(Class r02) {
        return skipFurtherInitialization(r02);
    }

    private static final String gatherSystemInfo(InitializerData r7, Context r8, Throwable r9) {
        Object r02 = null;
    L9:
        th = move-exception;
        Object r12 = h.s(th);
    L45:
        PackageManager r22 = r8.getPackageManager();     // Catch: Throwable -> L22
        if (r22 == null) goto L26;
        ApplicationInfo r82 = r22.getApplicationInfo(r8.getPackageName(), 0);     // Catch: Throwable -> L22
        if (r82 == null) goto L26;
        String[] r83 = new File(r82.nativeLibraryDir).list();     // Catch: Throwable -> L22
        if (r83 == null) goto L24;
        Object r84 = AbstractC1544j.h0(63, r83);     // Catch: Throwable -> L22
        if (r84 == null) goto L24;
    L28:
        StringBuilder r23 = new StringBuilder("Failed to initialize: Attempt=");
        r23.append(r7.getCurrentInitAttempt());
        r23.append(", exception=[");
        r23.append(r9.getClass().getSimpleName());
        r23.append("], initializer called ");
        r23.append(SystemClock.elapsedRealtime() - r7.getFirstInitElapsedTimeMs());
        r23.append(" ms ago, exception.message=[");
        r23.append(r9.getMessage());
        r23.append("], exception.cause=[");
        Throwable r72 = r9.getCause();
        if (r72 == null) goto L31;
        String r73 = r72.getClass().getSimpleName();
    L32:
        r23.append(r73);
        r23.append("], exception.cause.message=[");
        Throwable r74 = r9.getCause();
        if (r74 == null) goto L35;
        String r75 = r74.getMessage();
    L36:
        r23.append(r75);
        r23.append("], extractedNativeLibs=[");
        if ((r84 instanceof C1509i) == false) goto L39;
        r84 = null;
    L39:
        r23.append((String) r84);
        r23.append("], isInstantApp=[");
        if ((r12 instanceof C1509i) == true) goto L43;
        r02 = r12;
    L43:
        r23.append(r02);
        r23.append("], isMainThread=[");
        r23.append(l.c(Looper.myLooper(), Looper.getMainLooper()));
        r23.append(']');
        return r23.toString();
    L35:
        r75 = null;
        goto L36
    L31:
        r73 = null;
    L24:
        r84 = "";
    L26:
        r84 = null;
    L22:
        th = move-exception;
        r84 = h.s(th);
        goto L28
    L4:
        if (Build.VERSION.SDK_INT < 26) goto L11;
        PackageManager r13 = r8.getPackageManager();     // Catch: Throwable -> L9
        if (r13 == null) goto L11;
        r12 = Boolean.valueOf(i.w(r13));     // Catch: Throwable -> L9
    L11:
        r12 = null;
        goto L45
    }

    private static final boolean skipFurtherInitialization(Class<?> r32) {
        InitializerData r33 = BaseMapboxInitializer.Companion.getInitializersMap().get(r32);
        if (r33 != null) goto L5;
        return false;
    L5:
        if (r33.getState() != InitializerState.SUCCESS) goto L7;
    L8:
        return true;
    L7:
        if (r33.getState() == InitializerState.IN_PROGRESS) goto L8;
        return false;
    }
}
