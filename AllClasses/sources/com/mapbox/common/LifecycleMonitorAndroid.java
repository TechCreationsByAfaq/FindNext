package com.mapbox.common;

import B3.RunnableC0081f;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class LifecycleMonitorAndroid implements LifecycleMonitorInterface {
    public static final Companion Companion = null;
    public static final String TAG = "LifecycleMonitor";
    private final Context context;
    private LifecycleService lifecycleService;
    private final LifecycleMonitorAndroid$lifecycleServiceCallback$1 lifecycleServiceCallback;
    private final LifecycleMonitorAndroid$lifecycleServiceConnection$1 lifecycleServiceConnection;
    private MonitorState monitorState;
    private HashMap<LifecycleObserver, Handler> observers;
    private HashMap<GetLifecycleStateCallback, Handler> pendingLifecycleStateCallbacks;
    private HashMap<GetLifecycleMonitoringStateCallback, Handler> pendingMonitoringStateCallbacks;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final LifecycleMonitorInterface create() {
            return new LifecycleMonitorAndroid(MapboxSDKCommon.INSTANCE.getContext(), null);
        }

        private Companion() {
        }
    }

    public enum MonitorState extends Enum<MonitorState> {
        private static final /* synthetic */ MonitorState[] $VALUES = null;
        public static final MonitorState STARTED = null;
        public static final MonitorState STARTING = null;
        public static final MonitorState STOPPED = null;
        public static final MonitorState STOPPING = null;

        private static final /* synthetic */ MonitorState[] $values() {
            return new MonitorState[]{STARTING, STARTED, STOPPING, STOPPED};
        }

        static {
            STARTING = new MonitorState("STARTING", 0);
            STARTED = new MonitorState("STARTED", 1);
            STOPPING = new MonitorState("STOPPING", 2);
            STOPPED = new MonitorState("STOPPED", 3);
            $VALUES = $values();
        }

        MonitorState(String r12, int r22) {
        }

        public static MonitorState valueOf(String r12) {
            return (MonitorState) Enum.valueOf(MonitorState.class, r12);
        }

        public static MonitorState[] values() {
            return (MonitorState[]) $VALUES.clone();
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r02 = new int[MonitorState.values().length];
            r02[MonitorState.STOPPING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r02[MonitorState.STOPPED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r02[MonitorState.STARTING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r02[MonitorState.STARTED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            $EnumSwitchMapping$0 = r02;
        }
    }

    /* renamed from: com.mapbox.common.LifecycleMonitorAndroid$getLifecycleState$1, reason: invalid class name */
    public static final class AnonymousClass1 extends m implements B5.c {
        final /* synthetic */ GetLifecycleStateCallback $callback;

        public AnonymousClass1(GetLifecycleStateCallback r12) {
            this.$callback = r12;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((LifecycleState) r12);
            return C1514n.f14137a;
        }

        public final void invoke(LifecycleState r22) {
            l.g(r22, "state");
            this.$callback.run(ExpectedFactory.createValue(r22));
        }
    }

    static {
        Companion = new Companion(null);
    }

    public /* synthetic */ LifecycleMonitorAndroid(Context r12, f r22) {
        this(r12);
    }

    public static /* synthetic */ void a(Map.Entry r02, Expected r12) {
        notifyPendingCallbacks$lambda$14$lambda$12$lambda$11(r02, r12);
    }

    public static final /* synthetic */ LifecycleService access$getLifecycleService$p(LifecycleMonitorAndroid r02) {
        return r02.lifecycleService;
    }

    public static final /* synthetic */ LifecycleMonitorAndroid$lifecycleServiceCallback$1 access$getLifecycleServiceCallback$p(LifecycleMonitorAndroid r02) {
        return r02.lifecycleServiceCallback;
    }

    public static final /* synthetic */ void access$setLifecycleService$p(LifecycleMonitorAndroid r02, LifecycleService r12) {
        r02.lifecycleService = r12;
    }

    public static final /* synthetic */ void access$updateLifecycleState(LifecycleMonitorAndroid r02, LifecycleState r12) {
        r02.updateLifecycleState(r12);
    }

    public static /* synthetic */ void b(Map.Entry r02, LifecycleState r12) {
        notifyObservers$lambda$8$lambda$6$lambda$5(r02, r12);
    }

    public static /* synthetic */ void c(Map.Entry r02, LifecycleMonitoringState r12, String r22) {
        notifyObservers$lambda$4$lambda$2$lambda$1(r02, r12, r22);
    }

    public static final LifecycleMonitorInterface create() {
        return Companion.create();
    }

    public static /* synthetic */ void d(Map.Entry r02, Expected r12) {
        notifyPendingCallbacks$lambda$20$lambda$18$lambda$17(r02, r12);
    }

    private final synchronized void notifyObservers(LifecycleMonitoringState r6, String r7) {
        monitor-enter(this);
        Iterator<Map.Entry<LifecycleObserver, Handler>> r02 = this.observers.entrySet().iterator();     // Catch: Throwable -> L9
    L4:
        if (r02.hasNext() == false) goto L13;
        Map.Entry<LifecycleObserver, Handler> r12 = r02.next();     // Catch: Throwable -> L9
        Handler r22 = r12.getValue();     // Catch: Throwable -> L9
        if (r22 != null) goto L8;
        r12.getKey().onMonitoringStateChanged(r6, r7);     // Catch: Throwable -> L9
        goto L4
    L8:
        r22.post(new C3.a(r12, r6, r7, 2));     // Catch: Throwable -> L9
        goto L4
    L13:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private static final void notifyObservers$lambda$4$lambda$2$lambda$1(Map.Entry r12, LifecycleMonitoringState r22, String r32) {
        l.g(r12, "$observer");
        l.g(r22, "$state");
        ((LifecycleObserver) r12.getKey()).onMonitoringStateChanged(r22, r32);
    }

    private static final void notifyObservers$lambda$8$lambda$6$lambda$5(Map.Entry r12, LifecycleState r22) {
        l.g(r12, "$observer");
        l.g(r22, "$state");
        ((LifecycleObserver) r12.getKey()).onLifecycleStateChanged(r22);
    }

    private final synchronized void notifyPendingCallbacks(LifecycleMonitoringState r52, String r6) {
        monitor-enter(this);
        if (r6 != null) goto L22;
        Expected<String, LifecycleMonitoringState> r62 = null;
    L8:
        if (r62 != null) goto L10;
        r62 = ExpectedFactory.createValue(r52);     // Catch: Throwable -> L5
        l.f(r62, "run {\n            Expect…ateValue(state)\n        }");     // Catch: Throwable -> L5
    L10:
        Iterator<Map.Entry<GetLifecycleMonitoringStateCallback, Handler>> r53 = this.pendingMonitoringStateCallbacks.entrySet().iterator();     // Catch: Throwable -> L5
    L12:
        if (r53.hasNext() == false) goto L17;
        Map.Entry<GetLifecycleMonitoringStateCallback, Handler> r02 = r53.next();     // Catch: Throwable -> L5
        Handler r12 = r02.getValue();     // Catch: Throwable -> L5
        if (r12 != null) goto L15;
        r02.getKey().run(r62);     // Catch: Throwable -> L5
        goto L12
    L15:
        r12.post(new b(r02, r62, 1));     // Catch: Throwable -> L5
        goto L12
    L17:
        this.pendingMonitoringStateCallbacks.clear();     // Catch: Throwable -> L5
        monitor-exit(this);
        return;
    L5:
        th = move-exception;
        throw th;
    L22:
        r62 = ExpectedFactory.createError(r6);     // Catch: Throwable -> L5
        goto L8
    }

    public static /* synthetic */ void notifyPendingCallbacks$default(LifecycleMonitorAndroid r02, LifecycleState r12, String r22, int r32, Object r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = null;
    L5:
        r02.notifyPendingCallbacks(r12, r22);
    }

    private static final void notifyPendingCallbacks$lambda$14$lambda$12$lambda$11(Map.Entry r12, Expected r22) {
        l.g(r12, "$callback");
        l.g(r22, "$result");
        ((GetLifecycleMonitoringStateCallback) r12.getKey()).run(r22);
    }

    private static final void notifyPendingCallbacks$lambda$20$lambda$18$lambda$17(Map.Entry r12, Expected r22) {
        l.g(r12, "$callback");
        l.g(r22, "$result");
        ((GetLifecycleStateCallback) r12.getKey()).run(r22);
    }

    private final synchronized void updateLifecycleState(LifecycleState r32) {
        monitor-enter(this);
        notifyPendingCallbacks$default(this, r32, null, 2, null);     // Catch: Throwable -> L7
        notifyObservers(r32);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private final synchronized void updateMonitorState(MonitorState r22, String r32) {
        monitor-enter(this);
        this.monitorState = r22;     // Catch: Throwable -> L6
        if (r32 == null) goto L8;
        notifyPendingCallbacks(LifecycleState.UNKNOWN, r32);     // Catch: Throwable -> L6
    L8:
        int r23 = WhenMappings.$EnumSwitchMapping$0[r22.ordinal()];     // Catch: Throwable -> L6
        if (r23 != 2) goto L11;
        LifecycleMonitoringState r24 = LifecycleMonitoringState.STOPPED;     // Catch: Throwable -> L6
        notifyPendingCallbacks(r24, r32);     // Catch: Throwable -> L6
        notifyObservers(r24, r32);     // Catch: Throwable -> L6
    L19:
        monitor-exit(this);
        return;
    L11:
        if (r23 != 4) goto L19;
        LifecycleMonitoringState r25 = LifecycleMonitoringState.STARTED;     // Catch: Throwable -> L6
        notifyPendingCallbacks(r25, r32);     // Catch: Throwable -> L6
        notifyObservers(r25, r32);     // Catch: Throwable -> L6
        if (this.observers.isEmpty() == false) goto L19;
        if (this.pendingLifecycleStateCallbacks.isEmpty() == false) goto L19;
        stop();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void updateMonitorState$default(LifecycleMonitorAndroid r02, MonitorState r12, String r22, int r32, Object r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = null;
    L5:
        r02.updateMonitorState(r12, r22);
    }

    @Override // com.mapbox.common.LifecycleMonitorInterface
    public synchronized void getLifecycleState(GetLifecycleStateCallback r42) {
        monitor-enter(this);
        l.g(r42, "callback");     // Catch: Throwable -> L15
        MonitorState r02 = this.monitorState;     // Catch: Throwable -> L15
        int r03 = WhenMappings.$EnumSwitchMapping$0[r02.ordinal()];     // Catch: Throwable -> L15
        if (r03 != 1) goto L6;
    L17:
        HashMap<GetLifecycleStateCallback, Handler> r04 = this.pendingLifecycleStateCallbacks;     // Catch: Throwable -> L15
        Looper r12 = Looper.myLooper();     // Catch: Throwable -> L15
        if (r12 == null) goto L20;
        Handler r22 = new Handler(r12);     // Catch: Throwable -> L15
    L21:
        r04.put(r42, r22);     // Catch: Throwable -> L15
        if (this.monitorState == MonitorState.STARTING) goto L24;
        start();     // Catch: Throwable -> L15
    L24:
        monitor-exit(this);
        return;
    L20:
        r22 = null;
        goto L21
    L6:
        if (r03 == 2) goto L17;
        if (r03 == 3) goto L17;
        if (r03 != 4) goto L24;
        LifecycleService r05 = this.lifecycleService;     // Catch: Throwable -> L15
        if (r05 == null) goto L24;
        r05.getLifecycleState(Looper.myLooper(), new AnonymousClass1(r42));     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.LifecycleMonitorInterface
    public synchronized void getMonitoringState(GetLifecycleMonitoringStateCallback r42) {
        monitor-enter(this);
        l.g(r42, "callback");     // Catch: Throwable -> L13
        MonitorState r02 = this.monitorState;     // Catch: Throwable -> L13
        int r03 = WhenMappings.$EnumSwitchMapping$0[r02.ordinal()];     // Catch: Throwable -> L13
        if (r03 != 1) goto L6;
    L16:
        HashMap<GetLifecycleMonitoringStateCallback, Handler> r04 = this.pendingMonitoringStateCallbacks;     // Catch: Throwable -> L13
        Looper r12 = Looper.myLooper();     // Catch: Throwable -> L13
        if (r12 == null) goto L19;
        Handler r22 = new Handler(r12);     // Catch: Throwable -> L13
    L20:
        r04.put(r42, r22);     // Catch: Throwable -> L13
    L21:
        monitor-exit(this);
        return;
    L19:
        r22 = null;
        goto L20
    L6:
        if (r03 != 2) goto L8;
        r42.run(ExpectedFactory.createValue(LifecycleMonitoringState.STOPPED));     // Catch: Throwable -> L13
        goto L21
    L8:
        if (r03 == 3) goto L16;
        if (r03 != 4) goto L21;
        r42.run(ExpectedFactory.createValue(LifecycleMonitoringState.STARTED));     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.LifecycleMonitorInterface
    public synchronized void registerObserver(LifecycleObserver r42) {
        monitor-enter(this);
        l.g(r42, "observer");     // Catch: Throwable -> L6
        HashMap<LifecycleObserver, Handler> r02 = this.observers;     // Catch: Throwable -> L6
        Looper r12 = Looper.myLooper();     // Catch: Throwable -> L6
        if (r12 == null) goto L8;
        Handler r22 = new Handler(r12);     // Catch: Throwable -> L6
    L9:
        r02.put(r42, r22);     // Catch: Throwable -> L6
        if (this.monitorState == MonitorState.STARTED) goto L12;
        start();     // Catch: Throwable -> L6
    L12:
        monitor-exit(this);
        return;
    L8:
        r22 = null;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void start() {
        monitor-enter(this);
        MonitorState r02 = this.monitorState;     // Catch: Throwable -> L13
        MonitorState r12 = MonitorState.STARTING;     // Catch: Throwable -> L13
        if (r02 != r12) goto L6;
    L17:
        monitor-exit(this);
        return;
    L6:
        if (r02 == MonitorState.STARTED) goto L17;
        updateMonitorState$default(this, r12, null, 2, null);     // Catch: Throwable -> L13
        Intent r03 = new Intent(this.context, LifecycleService.class);     // Catch: Throwable -> L13
        if (this.context.bindService(r03, this.lifecycleServiceConnection, 1) == true) goto L15;
        Log.error("Failed to bind lifecycle service", TAG);     // Catch: Throwable -> L13
        updateMonitorState(MonitorState.STOPPED, "Cannot start service");     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L15:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public final synchronized void stop() {
        monitor-enter(this);
        MonitorState r02 = this.monitorState;     // Catch: Throwable -> L11
        MonitorState r12 = MonitorState.STOPPING;     // Catch: Throwable -> L11
        if (r02 != r12) goto L6;
    L16:
        monitor-exit(this);
        return;
    L6:
        if (r02 == MonitorState.STOPPED) goto L16;
        updateMonitorState$default(this, r12, null, 2, null);     // Catch: Throwable -> L11
        LifecycleService r03 = this.lifecycleService;     // Catch: Throwable -> L11
        if (r03 == null) goto L13;
        this.context.unbindService(this.lifecycleServiceConnection);     // Catch: Throwable -> L11
        r03.stopSelf();     // Catch: Throwable -> L11
    L13:
        this.lifecycleServiceConnection.onServiceDisconnected(null);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.LifecycleMonitorInterface
    public synchronized void unregisterObserver(LifecycleObserver r22) {
        monitor-enter(this);
        l.g(r22, "observer");     // Catch: Throwable -> L7
        this.observers.remove(r22);     // Catch: Throwable -> L7
        if (this.observers.isEmpty() == false) goto L9;
        stop();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.mapbox.common.LifecycleMonitorAndroid$lifecycleServiceCallback$1] */
    private LifecycleMonitorAndroid(Context r12) {
        this.context = r12;
        this.monitorState = MonitorState.STOPPED;
        this.observers = new HashMap();
        this.pendingLifecycleStateCallbacks = new HashMap();
        this.pendingMonitoringStateCallbacks = new HashMap();
        this.lifecycleServiceCallback = new LifecycleMonitorAndroid$lifecycleServiceCallback$1(this);
        this.lifecycleServiceConnection = new LifecycleMonitorAndroid$lifecycleServiceConnection$1(this);
    }

    private final synchronized void notifyObservers(LifecycleState r6) {
        monitor-enter(this);
        Iterator<Map.Entry<LifecycleObserver, Handler>> r02 = this.observers.entrySet().iterator();     // Catch: Throwable -> L9
    L4:
        if (r02.hasNext() == false) goto L13;
        Map.Entry<LifecycleObserver, Handler> r12 = r02.next();     // Catch: Throwable -> L9
        Handler r22 = r12.getValue();     // Catch: Throwable -> L9
        if (r22 != null) goto L8;
        r12.getKey().onLifecycleStateChanged(r6);     // Catch: Throwable -> L9
        goto L4
    L8:
        r22.post(new RunnableC0081f(9, r12, r6));     // Catch: Throwable -> L9
        goto L4
    L13:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private final synchronized void notifyPendingCallbacks(LifecycleState r52, String r6) {
        monitor-enter(this);
        if (r6 != null) goto L22;
        Expected<String, LifecycleState> r62 = null;
    L8:
        if (r62 != null) goto L10;
        r62 = ExpectedFactory.createValue(r52);     // Catch: Throwable -> L5
        l.f(r62, "run {\n            Expect…ateValue(state)\n        }");     // Catch: Throwable -> L5
    L10:
        Iterator<Map.Entry<GetLifecycleStateCallback, Handler>> r53 = this.pendingLifecycleStateCallbacks.entrySet().iterator();     // Catch: Throwable -> L5
    L12:
        if (r53.hasNext() == false) goto L17;
        Map.Entry<GetLifecycleStateCallback, Handler> r02 = r53.next();     // Catch: Throwable -> L5
        Handler r12 = r02.getValue();     // Catch: Throwable -> L5
        if (r12 != null) goto L15;
        r02.getKey().run(r62);     // Catch: Throwable -> L5
        goto L12
    L15:
        r12.post(new b(r02, r62, 0));     // Catch: Throwable -> L5
        goto L12
    L17:
        this.pendingLifecycleStateCallbacks.clear();     // Catch: Throwable -> L5
        monitor-exit(this);
        return;
    L5:
        th = move-exception;
        throw th;
    L22:
        r62 = ExpectedFactory.createError(r6);     // Catch: Throwable -> L5
        goto L8
    }
}
