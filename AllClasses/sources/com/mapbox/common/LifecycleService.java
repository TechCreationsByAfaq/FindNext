package com.mapbox.common;

import K2.h;
import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1510j;
import o5.C1514n;
import o5.InterfaceC1501a;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class LifecycleService extends Service {
    public static final Companion Companion = null;
    public static final String TAG = "LifecycleService";
    private final Binder binder;
    private final LifecycleService$callback$1 callback;
    private LifecycleState currentLifecycleState;
    private Callback lifecycleCallback;
    private final HashMap<WeakReference<Activity>, ActivityState> registeredActivities;

    public enum ActivityState extends Enum<ActivityState> {
        private static final /* synthetic */ ActivityState[] $VALUES = null;
        public static final ActivityState Created = null;
        public static final ActivityState Destroyed = null;
        public static final ActivityState Paused = null;
        public static final ActivityState Resumed = null;
        public static final ActivityState SaveInstanceState = null;
        public static final ActivityState Started = null;
        public static final ActivityState Stopped = null;
        public static final ActivityState Unknown = null;

        private static final /* synthetic */ ActivityState[] $values() {
            return new ActivityState[]{Unknown, Created, Started, Resumed, Paused, Stopped, SaveInstanceState, Destroyed};
        }

        static {
            Unknown = new ActivityState("Unknown", 0);
            Created = new ActivityState("Created", 1);
            Started = new ActivityState("Started", 2);
            Resumed = new ActivityState("Resumed", 3);
            Paused = new ActivityState("Paused", 4);
            Stopped = new ActivityState("Stopped", 5);
            SaveInstanceState = new ActivityState("SaveInstanceState", 6);
            Destroyed = new ActivityState("Destroyed", 7);
            $VALUES = $values();
        }

        ActivityState(String r12, int r22) {
        }

        public static ActivityState valueOf(String r12) {
            return (ActivityState) Enum.valueOf(ActivityState.class, r12);
        }

        public static ActivityState[] values() {
            return (ActivityState[]) $VALUES.clone();
        }
    }

    public final class Binder extends android.os.Binder {
        final /* synthetic */ LifecycleService this$0;

        public Binder(LifecycleService r12) {
            this.this$0 = r12;
        }

        public final LifecycleService getService() {
            return this.this$0;
        }
    }

    public interface Callback {
        void onLifecycleStateChanged(LifecycleState r12);
    }

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r02 = new int[ActivityState.values().length];
            r02[ActivityState.Unknown.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L23:
            r02[ActivityState.Created.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L35:
            r02[ActivityState.Started.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L25:
            r02[ActivityState.Resumed.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L27:
            r02[ActivityState.Paused.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
        L21:
            r02[ActivityState.Stopped.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
        L29:
            r02[ActivityState.SaveInstanceState.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
        L31:
            r02[ActivityState.Destroyed.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
        L11:
            $EnumSwitchMapping$0 = r02;
        }
    }

    /* renamed from: com.mapbox.common.LifecycleService$getLifecycleState$2, reason: invalid class name */
    public static final class AnonymousClass2 extends m implements B5.c {
        final /* synthetic */ B5.c $callback;
        final /* synthetic */ LifecycleService this$0;

        public AnonymousClass2(LifecycleService r12, B5.c r22) {
            this.this$0 = r12;
            this.$callback = r22;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((LifecycleState) r12);
            return C1514n.f14137a;
        }

        public final void invoke(LifecycleState r22) {
            l.g(r22, "state");
            LifecycleService.access$updateLifecycleState(this.this$0, r22);
            this.$callback.invoke(r22);
        }
    }

    /* renamed from: com.mapbox.common.LifecycleService$onCreate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends m implements B5.c {
        final /* synthetic */ LifecycleService this$0;

        public AnonymousClass1(LifecycleService r12) {
            this.this$0 = r12;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((LifecycleState) r12);
            return C1514n.f14137a;
        }

        public final void invoke(LifecycleState r22) {
            l.g(r22, "state");
            LifecycleService.access$setCurrentLifecycleState$p(this.this$0, r22);
        }
    }

    /* renamed from: com.mapbox.common.LifecycleService$registerActivityWithState$2, reason: invalid class name and case insensitive filesystem */
    public static final class C09372 extends m implements B5.c {
        final /* synthetic */ LifecycleService this$0;

        public C09372(LifecycleService r12) {
            this.this$0 = r12;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((LifecycleState) r12);
            return C1514n.f14137a;
        }

        public final void invoke(LifecycleState r22) {
            l.g(r22, "state");
            LifecycleService.access$updateLifecycleState(this.this$0, r22);
        }
    }

    /* renamed from: com.mapbox.common.LifecycleService$setCallback$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09381 extends m implements B5.c {
        final /* synthetic */ Callback $observer;

        public C09381(Callback r12) {
            this.$observer = r12;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((LifecycleState) r12);
            return C1514n.f14137a;
        }

        public final void invoke(LifecycleState r22) {
            l.g(r22, "state");
            Callback r02 = this.$observer;
            if (r02 == null) goto L6;
            r02.onLifecycleStateChanged(r22);
            return;
        }
    }

    /* renamed from: com.mapbox.common.LifecycleService$unregisterActivity$3, reason: invalid class name */
    public static final class AnonymousClass3 extends m implements B5.c {
        final /* synthetic */ LifecycleService this$0;

        public AnonymousClass3(LifecycleService r12) {
            this.this$0 = r12;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((LifecycleState) r12);
            return C1514n.f14137a;
        }

        public final void invoke(LifecycleState r22) {
            l.g(r22, "state");
            LifecycleService.access$updateLifecycleState(this.this$0, r22);
        }
    }

    static {
        Companion = new Companion(null);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.mapbox.common.LifecycleService$callback$1] */
    public LifecycleService() {
        this.registeredActivities = new HashMap();
        this.binder = new Binder(this);
        this.currentLifecycleState = LifecycleState.UNKNOWN;
        this.callback = new LifecycleService$callback$1(this);
    }

    public static /* synthetic */ void a(B5.c r02) {
        getLifecycleState$lambda$6$lambda$5(r02);
    }

    public static final /* synthetic */ HashMap access$getRegisteredActivities$p(LifecycleService r02) {
        return r02.registeredActivities;
    }

    public static final /* synthetic */ void access$registerActivityWithState(LifecycleService r02, Activity r12, ActivityState r22) {
        r02.registerActivityWithState(r12, r22);
    }

    public static final /* synthetic */ void access$setCurrentLifecycleState$p(LifecycleService r02, LifecycleState r12) {
        r02.currentLifecycleState = r12;
    }

    public static final /* synthetic */ LifecycleState access$toLifecycleState(LifecycleService r02, ActivityState r12) {
        return r02.toLifecycleState(r12);
    }

    public static final /* synthetic */ void access$unregisterActivity(LifecycleService r02, Activity r12) {
        r02.unregisterActivity(r12);
    }

    public static final /* synthetic */ void access$updateLifecycleState(LifecycleService r02, LifecycleState r12) {
        r02.updateLifecycleState(r12);
    }

    public static /* synthetic */ void b(B5.c r02) {
        getLifecycleState$lambda$10$lambda$9$lambda$8(r02);
    }

    private static final void getLifecycleState$lambda$10$lambda$9$lambda$8(B5.c r12) {
        l.g(r12, "$callback");
        r12.invoke(LifecycleState.UNKNOWN);
    }

    private static final void getLifecycleState$lambda$6$lambda$5(B5.c r12) {
        l.g(r12, "$callback");
        r12.invoke(LifecycleState.FOREGROUND);
    }

    private final synchronized void registerActivityWithState(Activity r52, ActivityState r6) {
        monitor-enter(this);
        HashMap<WeakReference<Activity>, ActivityState> r02 = this.registeredActivities;     // Catch: Throwable -> L9
        LinkedHashMap r12 = new LinkedHashMap();     // Catch: Throwable -> L9
        Iterator<Map.Entry<WeakReference<Activity>, ActivityState>> r03 = r02.entrySet().iterator();     // Catch: Throwable -> L9
    L5:
        if (r03.hasNext() == false) goto L12;
        Map.Entry<WeakReference<Activity>, ActivityState> r22 = r03.next();     // Catch: Throwable -> L9
        if (l.c(r22.getKey().get(), r52) == false) goto L5;
        r12.put(r22.getKey(), r22.getValue());     // Catch: Throwable -> L9
        goto L5
    L12:
        if (r12.isEmpty() == false) goto L14;
        this.registeredActivities.put(new WeakReference(r52), r6);     // Catch: Throwable -> L9
    L18:
        getLifecycleState(null, new C09372(this));     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L14:
        Iterator r53 = r12.entrySet().iterator();     // Catch: Throwable -> L9
    L16:
        if (r53.hasNext() == false) goto L18;
        Map.Entry r04 = (Map.Entry) r53.next();     // Catch: Throwable -> L9
        this.registeredActivities.put(r04.getKey(), r6);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    private final LifecycleState toLifecycleState(ActivityState r22) {
        switch(WhenMappings.$EnumSwitchMapping$0[r22.ordinal()]) {
            case 1: goto L14;
            case 2: goto L21;
            case 3: goto L20;
            case 4: goto L19;
            case 5: goto L18;
            case 6: goto L17;
            case 7: goto L16;
            case 8: goto L15;
            default: goto L5;
        };
    L5:
        throw new I0.f();
    L15:
        return LifecycleState.BACKGROUND;
    L16:
        return LifecycleState.BACKGROUND;
    L17:
        return LifecycleState.MOVING_BACKGROUND;
    L18:
        return LifecycleState.INACTIVE;
    L19:
        return LifecycleState.FOREGROUND;
    L20:
        return LifecycleState.MOVING_FOREGROUND;
    L21:
        return LifecycleState.MOVING_FOREGROUND;
    L14:
        return LifecycleState.UNKNOWN;
    }

    private final synchronized void unregisterActivity(Activity r6) {
        monitor-enter(this);
        HashMap<WeakReference<Activity>, ActivityState> r02 = this.registeredActivities;     // Catch: Throwable -> L11
        LinkedHashMap r12 = new LinkedHashMap();     // Catch: Throwable -> L11
        Iterator<Map.Entry<WeakReference<Activity>, ActivityState>> r03 = r02.entrySet().iterator();     // Catch: Throwable -> L11
    L5:
        if (r03.hasNext() == false) goto L14;
        Map.Entry<WeakReference<Activity>, ActivityState> r22 = r03.next();     // Catch: Throwable -> L11
        WeakReference<Activity> r32 = r22.getKey();     // Catch: Throwable -> L11
        if (r32.get() == null) goto L13;
        if (l.c(r32.get(), r6) == false) goto L5;
    L13:
        r12.put(r22.getKey(), r22.getValue());     // Catch: Throwable -> L11
        goto L5
    L14:
        Iterator r62 = r12.entrySet().iterator();     // Catch: Throwable -> L11
    L16:
        if (r62.hasNext() == false) goto L18;
        Map.Entry r04 = (Map.Entry) r62.next();     // Catch: Throwable -> L11
        this.registeredActivities.remove(r04.getKey());     // Catch: Throwable -> L11
        goto L16
    L18:
        getLifecycleState(null, new AnonymousClass3(this));     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private final synchronized void updateLifecycleState(LifecycleState r22) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.currentLifecycleState != r22) goto L7;
        monitor-exit(this);
        return;
    L7:
        this.currentLifecycleState = r22;     // Catch: Throwable -> L11
        Callback r02 = this.lifecycleCallback;     // Catch: Throwable -> L11
        if (r02 == null) goto L13;
        r02.onLifecycleStateChanged(r22);     // Catch: Throwable -> L11
    L13:
        monitor-exit(this);
    }

    @InterfaceC1501a
    public final LifecycleState getLifecycleState() {
        CountDownLatch r02 = new CountDownLatch(1);
        getLifecycleState(null, new LifecycleService$lifecycleState$1(r02));
        r02.await();
        return this.currentLifecycleState;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r12) {
        return this.binder;
    }

    @Override // android.app.Service
    public void onCreate() {
        LifecycleUtils.INSTANCE.getLifecycleState(this, null, new AnonymousClass1(this));
        Application r02 = getApplication();
        if (r02 == null) goto L6;
        r02.registerActivityLifecycleCallbacks(this.callback);
        return;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.currentLifecycleState = LifecycleState.UNKNOWN;
        this.registeredActivities.clear();
        Application r02 = getApplication();
        if (r02 == null) goto L6;
        r02.unregisterActivityLifecycleCallbacks(this.callback);
        return;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public void onTrimMemory(int r22) {
        if (r22 != 10) goto L5;
    L11:
        Log.debug(f5.f.q(r22, "Got onTrimMemory in LifecycleService: "), TAG);
        MemoryMonitorFactory.getOrCreate().notifySystemMemoryWarningReceived();
        return;
    L5:
        if (r22 == 15) goto L11;
        if (r22 == 40) goto L11;
        if (r22 == 60) goto L11;
    }

    public final synchronized void setCallback(Callback r22) {
        monitor-enter(this);
        this.lifecycleCallback = r22;     // Catch: Throwable -> L6
        getLifecycleState(null, new C09381(r22));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void getLifecycleState(Looper r52, B5.c r6) {
        l.g(r6, "callback");
        Collection<ActivityState> r02 = this.registeredActivities.values();
        l.f(r02, "registeredActivities.values");
        Collection<ActivityState> r03 = r02;
        ArrayList r12 = new ArrayList(AbstractC1547m.i0(r03));
        Iterator<T> r04 = r03.iterator();
    L4:
        if (r04.hasNext() == false) goto L6;
        ActivityState r22 = (ActivityState) r04.next();
        l.f(r22, "it");
        r12.add(toLifecycleState(r22));
        goto L4
    L6:
        LifecycleState r05 = LifecycleState.FOREGROUND;
        if (r12.contains(r05) == false) goto L13;
        updateLifecycleState(r05);
        if (r52 == null) goto L11;
        new Handler(r52).post(new c(r6, 0));
        return;
    L11:
        r6.invoke(r05);
        return;
    L13:
        Context r06 = getApplicationContext();
        if (r12.isEmpty() == false) goto L28;
        LifecycleUtils r13 = LifecycleUtils.INSTANCE;
        l.f(r06, "appContext");
        r13.getLifecycleState(r06, r52, new AnonymousClass2(this, r6));
        return;
    L28:
        LifecycleUtils r14 = LifecycleUtils.INSTANCE;     // Catch: Throwable -> L19
        l.f(r06, "appContext");     // Catch: Throwable -> L19
        r14.hasServiceRunningInForeground(r06, r52, new LifecycleService$getLifecycleState$3$1(this, r6));     // Catch: Throwable -> L19
        Object r07 = C1514n.f14137a;     // Catch: Throwable -> L19
    L21:
        Throwable r08 = C1510j.a(r07);
        if (r08 == null) goto L32;
        Log.error("Failed to get application state: " + r08, TAG);
        if (r52 == null) goto L26;
        new Handler(r52).post(new c(r6, 1));
        return;
    L26:
        r6.invoke(LifecycleState.UNKNOWN);
        return;
    L32:
        return;
    L19:
        th = move-exception;
        r07 = h.s(th);
        goto L21
    }
}
