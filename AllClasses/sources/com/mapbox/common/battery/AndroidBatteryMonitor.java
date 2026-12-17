package com.mapbox.common.battery;

import B3.RunnableC0081f;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.BatteryChargingStatusCallback;
import com.mapbox.common.BatteryMonitorInterface;
import com.mapbox.common.BatteryMonitorObserver;
import com.mapbox.common.MapboxSDKCommon;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class AndroidBatteryMonitor implements BatteryMonitorInterface {
    private static final int BATTERY_STATUS_UNPLUGGED = 0;
    public static final Companion Companion = null;
    private static final String NO_BATTERY_INFO_ERROR = "Unknown battery status";
    private final BroadcastReceiver broadcastReceiver;
    private Expected<String, Boolean> chargingState;
    private final Context context;
    private final IntentFilter intentFilter;
    private final Map<BatteryMonitorObserver, Handler> observers;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public static /* synthetic */ void a(BatteryMonitorObserver r02, boolean r12) {
            notify$lambda$0(r02, r12);
        }

        public static final /* synthetic */ boolean access$equals(Companion r02, Expected r12, Expected r22) {
            return r02.equals(r12, r22);
        }

        public static final /* synthetic */ Expected access$getState(Companion r02, Intent r12) {
            return r02.getState(r12);
        }

        public static final /* synthetic */ void access$notify(Companion r02, BatteryMonitorObserver r12, Expected r22) {
            r02.notify(r12, r22);
        }

        public static /* synthetic */ void b(BatteryMonitorObserver r02, String r12) {
            notify$lambda$1(r02, r12);
        }

        private final boolean equals(Expected<?, ?> r32, Expected<?, ?> r42) {
            if (r32 == null) goto L16;
            if (r42 == null) goto L16;
            if (r32.isValue() == false) goto L12;
            if (r42.isValue() == true) goto L17;
            return false;
        L17:
            return l.c(r32.getValue(), r42.getValue());
        L12:
            if (r42.isError() == true) goto L18;
            return false;
        L18:
            return l.c(r32.getError(), r42.getError());
        L16:
            return l.c(r32, r42);
        }

        private final Expected<String, Boolean> getState(Intent r32) {
            if (r32 != null) goto L4;
        L11:
            Expected<String, Boolean> r33 = ExpectedFactory.createError(AndroidBatteryMonitor.NO_BATTERY_INFO_ERROR);
            l.f(r33, "{\n                Expect…INFO_ERROR)\n            }");
            return r33;
        L4:
            if (r32.hasExtra("plugged") == false) goto L11;
            if (r32.getIntExtra("plugged", -1) == 0) goto L9;
            boolean r34 = true;
        L10:
            Expected<String, Boolean> r35 = ExpectedFactory.createValue(Boolean.valueOf(r34));
            l.f(r35, "{\n                val is…isCharging)\n            }");
            return r35;
        L9:
            r34 = false;
            goto L10
        }

        private final void notify(final BatteryMonitorObserver r32, Expected<String, Boolean> r42) {
            final int r12 = 0;
            Expected<String, Boolean> r43 = r42.onValue(new a(r32, r12));
            final int r13 = 1;
            r43.onError(new a(r32, r13));
        }

        private static final void notify$lambda$0(BatteryMonitorObserver r12, boolean r22) {
            l.g(r12, "$this_notify");
            r12.onBatteryChargingStatusChanged(r22);
        }

        private static final void notify$lambda$1(BatteryMonitorObserver r12, String r22) {
            l.g(r12, "$this_notify");
            l.g(r22, "it");
            r12.onBatteryStatusError(r22);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final BatteryMonitorInterface create() {
            return new AndroidBatteryMonitor(MapboxSDKCommon.INSTANCE.getContext(), null, 2, 0 == true ? 1 : 0);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public AndroidBatteryMonitor(Context r22, String r32) {
        l.g(r22, "context");
        l.g(r32, "intentBatteryActionName");
        this.context = r22;
        this.observers = new LinkedHashMap();
        this.intentFilter = new IntentFilter(r32);
        this.broadcastReceiver = new AndroidBatteryMonitor$broadcastReceiver$1(this);
    }

    public static /* synthetic */ void a(BatteryMonitorObserver r02, Expected r12) {
        notifyObservers$lambda$2$lambda$1(r02, r12);
    }

    public static final /* synthetic */ void access$onNewIntent(AndroidBatteryMonitor r02, Intent r12) {
        r02.onNewIntent(r12);
    }

    public static final BatteryMonitorInterface create() {
        return Companion.create();
    }

    private final void notifyObservers(Expected<String, Boolean> r6) {
        Iterator<Map.Entry<BatteryMonitorObserver, Handler>> r02 = this.observers.entrySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L9;
        Map.Entry<BatteryMonitorObserver, Handler> r12 = r02.next();
        BatteryMonitorObserver r22 = r12.getKey();
        Handler r13 = r12.getValue();
        if (r13 != null) goto L7;
        Companion.access$notify(Companion, r22, r6);
        goto L4
    L7:
        r13.post(new RunnableC0081f(11, r22, r6));
        goto L4
    }

    private static final void notifyObservers$lambda$2$lambda$1(BatteryMonitorObserver r12, Expected r22) {
        l.g(r12, "$observer");
        l.g(r22, "$state");
        Companion.access$notify(Companion, r12, r22);
    }

    private final synchronized void onNewIntent(Intent r32) {
        monitor-enter(this);
        Companion r02 = Companion;     // Catch: Throwable -> L7
        Expected<String, Boolean> r33 = Companion.access$getState(r02, r32);     // Catch: Throwable -> L7
        if (Companion.access$equals(r02, r33, this.chargingState) == true) goto L9;
        this.chargingState = r33;     // Catch: Throwable -> L7
        notifyObservers(r33);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.BatteryMonitorInterface
    public synchronized void getBatteryChargingStatus(BatteryChargingStatusCallback r42) {
        monitor-enter(this);
        l.g(r42, "callback");     // Catch: Throwable -> L6
        Intent r02 = this.context.registerReceiver(null, this.intentFilter);     // Catch: Throwable -> L6
        r42.run(Companion.access$getState(Companion, r02));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.BatteryMonitorInterface
    public synchronized void registerObserver(BatteryMonitorObserver r42) {
        monitor-enter(this);
        l.g(r42, "observer");     // Catch: Throwable -> L6
        Map<BatteryMonitorObserver, Handler> r02 = this.observers;     // Catch: Throwable -> L6
        Looper r12 = Looper.myLooper();     // Catch: Throwable -> L6
        if (r12 == null) goto L8;
        Handler r22 = new Handler(r12);     // Catch: Throwable -> L6
    L9:
        r02.put(r42, r22);     // Catch: Throwable -> L6
        if (this.observers.size() != 1) goto L12;
        this.context.registerReceiver(this.broadcastReceiver, this.intentFilter);     // Catch: Throwable -> L6
    L12:
        monitor-exit(this);
        return;
    L8:
        r22 = null;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.BatteryMonitorInterface
    public synchronized void unregisterObserver(BatteryMonitorObserver r22) {
        monitor-enter(this);
        l.g(r22, "observer");     // Catch: Throwable -> L7
        this.observers.remove(r22);     // Catch: Throwable -> L7
        if (this.observers.isEmpty() == false) goto L9;
        this.context.unregisterReceiver(this.broadcastReceiver);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public /* synthetic */ AndroidBatteryMonitor(Context r12, String r22, int r32, f r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = "android.intent.action.BATTERY_CHANGED";
    L5:
        this(r12, r22);
    }
}
