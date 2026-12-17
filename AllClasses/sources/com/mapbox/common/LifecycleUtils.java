package com.mapbox.common;

import B3.RunnableC0081f;
import K2.h;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.f;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.l;
import o5.C1510j;
import o5.C1514n;
import o5.InterfaceC1501a;

/* loaded from: classes.dex */
public final class LifecycleUtils {
    public static final LifecycleUtils INSTANCE = null;
    private static final String TAG = "LifecycleUtils";
    private static ExecutorService threadPool;

    static {
        INSTANCE = new LifecycleUtils();
        ExecutorService r02 = Executors.newFixedThreadPool(1);
        l.f(r02, "newFixedThreadPool(1)");
        threadPool = r02;
    }

    private LifecycleUtils() {
    }

    public static /* synthetic */ void a(Context r02, Looper r12, B5.c r22) {
        getLifecycleState$lambda$24(r02, r12, r22);
    }

    public static /* synthetic */ void b(B5.c r02) {
        getLifecycleState$lambda$24$lambda$23$lambda$22$lambda$21(r02);
    }

    public static /* synthetic */ void c(B5.c r02, LifecycleState r12) {
        getLifecycleState$lambda$24$lambda$20$lambda$19$lambda$18(r02, r12);
    }

    public static /* synthetic */ void d(Context r02, Looper r12, B5.c r22) {
        hasServiceRunningInForeground$lambda$15(r02, r12, r22);
    }

    public static /* synthetic */ void e(B5.c r02) {
        getLifecycleState$lambda$24$lambda$20$lambda$17$lambda$16(r02);
    }

    public static /* synthetic */ void f(B5.c r02, boolean r12) {
        hasServiceRunningInForeground$lambda$15$lambda$14$lambda$13(r02, r12);
    }

    private final LifecycleState getAppStateLollipopAndHigher(Context r52) {
        ActivityManager r53 = (ActivityManager) r52.getSystemService("activity");
        if (r53 == null) goto L21;
        LifecycleState r02 = LifecycleState.BACKGROUND;
        Iterator<ActivityManager.AppTask> r54 = r53.getAppTasks().iterator();
    L6:
        if (r54.hasNext() == false) goto L19;
        if (r54.next().getTaskInfo().id == (-1)) goto L13;
        r02 = LifecycleState.FOREGROUND;     // Catch: Throwable -> L11
    L13:
        Object r12 = C1514n.f14137a;     // Catch: Throwable -> L11
    L16:
        Throwable r13 = C1510j.a(r12);
        if (r13 == null) goto L6;
        Log.error("Failed to get task properties: " + r13, TAG);
    L11:
        th = move-exception;
        r12 = h.s(th);
        goto L16
    L19:
        return r02;
    L21:
        return LifecycleState.UNKNOWN;
    }

    private final LifecycleState getAppStatePreLollipop(Context r8) {
        ActivityManager r02 = (ActivityManager) r8.getSystemService("activity");
        if (r02 == null) goto L32;
        String r82 = r8.getApplicationContext().getPackageName();
        LifecycleState r12 = LifecycleState.UNKNOWN;
        List<ActivityManager.RunningTaskInfo> r03 = r02.getRunningTasks(32);
        Iterator<ActivityManager.RunningTaskInfo> r32 = r03.iterator();
    L6:
        if (r32.hasNext() == false) goto L26;
        ActivityManager.RunningTaskInfo r42 = r32.next();
        if (r42 != null) goto L33;
    L21:
        Object r43 = null;
    L22:
        Throwable r44 = C1510j.a(r43);
        if (r44 == null) goto L6;
        Log.error("Failed to get task properties: " + r44, TAG);
        goto L6
    L33:
        ComponentName r45 = X5.a.b(r42);     // Catch: Throwable -> L16
        if (r45 == null) goto L21;
        String r46 = r45.getPackageName();     // Catch: Throwable -> L16
        if (r46 == null) goto L21;
        if (r46.equals(r82) == false) goto L18;
        r12 = LifecycleState.FOREGROUND;     // Catch: Throwable -> L16
    L18:
        r43 = C1514n.f14137a;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        r43 = h.s(th);
        goto L22
    L26:
        if (r03.size() < 32) goto L28;
        return r12;
    L28:
        if (r12 == LifecycleState.UNKNOWN) goto L30;
        return r12;
    L30:
        return LifecycleState.BACKGROUND;
    L32:
        return LifecycleState.UNKNOWN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [com.mapbox.common.LifecycleState] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    private final LifecycleState getAppStateQAndHigher(Context r52) {
        ActivityManager r53 = (ActivityManager) r52.getSystemService("activity");
        if (r53 == null) goto L23;
        ?? r54 = r53.getAppTasks().iterator();
    L6:
        if (r54.hasNext() == false) goto L21;
        ActivityManager.AppTask r12 = (ActivityManager.AppTask) r54.next();
        Log.info("Task: " + r12.getTaskInfo(), TAG);     // Catch: Throwable -> L12
        if (X5.a.i(r12.getTaskInfo()) == false) goto L14;
        r54 = LifecycleState.FOREGROUND;     // Catch: Throwable -> L12
        return r54;
    L14:
        Object r13 = C1514n.f14137a;     // Catch: Throwable -> L12
        r54 = r54;
    L17:
        Throwable r14 = C1510j.a(r13);
        if (r14 == null) goto L6;
        Log.error("Failed to get task properties: " + r14, TAG);
    L12:
        th = move-exception;
        r13 = h.s(th);
        r54 = r54;
        goto L17
    L21:
        return LifecycleState.BACKGROUND;
    L23:
        return LifecycleState.UNKNOWN;
    }

    private static final void getLifecycleState$lambda$24(Context r32, Looper r42, B5.c r52) {
        l.g(r32, "$context");
        l.g(r52, "$callback");
        LifecycleUtils r02 = INSTANCE;
        boolean r12 = r02.hasServiceRunningInForeground(r32);     // Catch: Throwable -> L8
        Object r22 = C1514n.f14137a;
        if (r12 == false) goto L11;
        if (r42 == null) goto L10;
        r22 = Boolean.valueOf(new Handler(r42).post(new c(r52, 2)));     // Catch: Throwable -> L8
    L24:
    L17:
        Throwable r33 = C1510j.a(r22);
        if (r33 == null) goto L27;
        Log.error("Failed to get application state: " + r33, TAG);
        if (r42 == null) goto L22;
        new Handler(r42).post(new c(r52, 3));
        return;
    L22:
        r52.invoke(LifecycleState.UNKNOWN);
        return;
    L27:
        return;
    L10:
        r52.invoke(LifecycleState.FOREGROUND);     // Catch: Throwable -> L8
        goto L24
    L11:
        LifecycleState r34 = r02.getAppLifecycleStateFromActivityManager(r32);     // Catch: Throwable -> L8
        if (r42 == null) goto L14;
        r22 = Boolean.valueOf(new Handler(r42).post(new RunnableC0081f(10, r52, r34)));     // Catch: Throwable -> L8
        goto L24
    L14:
        r52.invoke(r34);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        r22 = h.s(th);
        goto L17
    }

    private static final void getLifecycleState$lambda$24$lambda$20$lambda$17$lambda$16(B5.c r12) {
        l.g(r12, "$callback");
        r12.invoke(LifecycleState.FOREGROUND);
    }

    private static final void getLifecycleState$lambda$24$lambda$20$lambda$19$lambda$18(B5.c r12, LifecycleState r22) {
        l.g(r12, "$callback");
        l.g(r22, "$state");
        r12.invoke(r22);
    }

    private static final void getLifecycleState$lambda$24$lambda$23$lambda$22$lambda$21(B5.c r12) {
        l.g(r12, "$callback");
        r12.invoke(LifecycleState.UNKNOWN);
    }

    private static final void hasServiceRunningInForeground$lambda$15(Context r22, Looper r32, B5.c r42) {
        l.g(r22, "$context");
        l.g(r42, "$callback");
        boolean r23 = INSTANCE.hasServiceRunningInForeground(r22);
        if (r32 == null) goto L5;
        new Handler(r32).post(new e(1, r42, r23));
        return;
    L5:
        r42.invoke(Boolean.valueOf(r23));
    }

    private static final void hasServiceRunningInForeground$lambda$15$lambda$14$lambda$13(B5.c r12, boolean r22) {
        l.g(r12, "$callback");
        r12.invoke(Boolean.valueOf(r22));
    }

    public final LifecycleState getAppLifecycleStateFromActivityManager(int r32, Context r42) {
        l.g(r42, "context");
        if (Build.VERSION.SDK_INT < 29) goto L8;
        if (r32 < 29) goto L8;
        return getAppStateQAndHigher(r42);
    L8:
        if (r32 < 21) goto L12;
        return getAppStateLollipopAndHigher(r42);
    L12:
        return getAppStatePreLollipop(r42);
    }

    @InterfaceC1501a
    public final LifecycleState getLifecycleState(Context r32) {
        l.g(r32, "context");
    L6:
        th = move-exception;
        Throwable r33 = C1510j.a(h.s(th));
        if (r33 == null) goto L14;
        Log.error("Failed to get application state: " + r33, TAG);
    L14:
        return LifecycleState.UNKNOWN;
    L4:
        if (hasServiceRunningInForeground(r32) == false) goto L9;
        return LifecycleState.FOREGROUND;
    L9:
        return getAppLifecycleStateFromActivityManager(r32);
    }

    @InterfaceC1501a
    public final boolean hasServiceRunningInForeground(Context r52) {
        l.g(r52, "context");
        ActivityManager r02 = (ActivityManager) r52.getSystemService("activity");
        String r53 = r52.getPackageName();
        if (r02 == null) goto L28;
        List<ActivityManager.RunningServiceInfo> r03 = r02.getRunningServices(f.API_PRIORITY_OTHER);
        if (r03 != null) goto L7;
        return false;
    L7:
        if (r03.isEmpty() == true) goto L30;
        Iterator<T> r04 = r03.iterator();
    L11:
        if (r04.hasNext() == false) goto L31;
        ActivityManager.RunningServiceInfo r22 = (ActivityManager.RunningServiceInfo) r04.next();
        if (r22 == null) goto L11;
        if (l.c(r22.service.getPackageName(), r53) == false) goto L11;
        if (r22.foreground == false) goto L11;
        return true;
    L31:
        return false;
    L30:
        return false;
    L28:
        return false;
    }

    public final LifecycleState getAppLifecycleStateFromActivityManager(Context r22) {
        l.g(r22, "context");
        return getAppLifecycleStateFromActivityManager(Build.VERSION.SDK_INT, r22);
    }

    public final void hasServiceRunningInForeground(Context r42, Looper r52, B5.c r6) {
        l.g(r42, "context");
        l.g(r6, "callback");
        threadPool.submit(new d(r42, r52, r6, 0));
    }

    public final void getLifecycleState(Context r42, Looper r52, B5.c r6) {
        l.g(r42, "context");
        l.g(r6, "callback");
        threadPool.submit(new d(r42, r52, r6, 1));
    }
}
