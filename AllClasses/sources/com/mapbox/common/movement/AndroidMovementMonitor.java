package com.mapbox.common.movement;

import B3.RunnableC0081f;
import android.os.Handler;
import android.os.Looper;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.MapboxSDKCommon;
import com.mapbox.common.MovementInfo;
import com.mapbox.common.MovementInfoCallback;
import com.mapbox.common.MovementModeObserver;
import com.mapbox.common.MovementModeProvider;
import com.mapbox.common.MovementMonitorInterface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class AndroidMovementMonitor implements MovementMonitorInterface {
    public static final Companion Companion = null;
    private static final String NO_MOVEMENT_INFO_ERROR = "Movement is not available";
    private final ActivityRecognitionClient activityRecognition;
    private final Map<MovementModeObserver, Handler> observers;
    private MovementInfo sdkMovementInfo;
    private MovementInfo systemMovementInfo;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final MovementMonitorInterface create() {
            if (GoogleActivityRecognition.Companion.isAvailable$common_release() == false) goto L5;
            ActivityRecognitionClient r02 = new GoogleActivityRecognition(MapboxSDKCommon.INSTANCE.getContext(), null, 2, null);
        L7:
            return new AndroidMovementMonitor(r02);
        L5:
            r02 = StubActivityRecognition.INSTANCE;
            goto L7
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public AndroidMovementMonitor(ActivityRecognitionClient r22) {
        l.g(r22, "activityRecognition");
        this.activityRecognition = r22;
        this.observers = new LinkedHashMap();
        r22.addObserver(new AnonymousClass1(this));
    }

    public static /* synthetic */ void a(MovementModeObserver r02, MovementInfo r12) {
        notifyObservers$lambda$2$lambda$1(r02, r12);
    }

    public static final /* synthetic */ void access$onPlatformMovementInfoAvailable(AndroidMovementMonitor r02, MovementInfo r12) {
        r02.onPlatformMovementInfoAvailable(r12);
    }

    public static final MovementMonitorInterface create() {
        return Companion.create();
    }

    private final void notifyObservers(MovementInfo r6) {
        Iterator<Map.Entry<MovementModeObserver, Handler>> r02 = this.observers.entrySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L11;
        Map.Entry<MovementModeObserver, Handler> r12 = r02.next();
        MovementModeObserver r22 = r12.getKey();
        Handler r13 = r12.getValue();
        if (r13 == null) goto L10;
        if (l.c(r13.getLooper(), Looper.myLooper()) == true) goto L10;
        r13.post(new RunnableC0081f(12, r22, r6));
    L10:
        r22.onMovementModeChanged(r6);
        goto L4
    }

    private static final void notifyObservers$lambda$2$lambda$1(MovementModeObserver r12, MovementInfo r22) {
        l.g(r12, "$observer");
        l.g(r22, "$movementInfo");
        r12.onMovementModeChanged(r22);
    }

    private final synchronized void onPlatformMovementInfoAvailable(MovementInfo r12) {
        monitor-enter(this);
        this.systemMovementInfo = r12;     // Catch: Throwable -> L6
        notifyObservers(r12);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.MovementMonitorInterface
    public synchronized void getMovementInfo(MovementInfoCallback r32) {
        monitor-enter(this);
        l.g(r32, "callback");     // Catch: Throwable -> L6
        MovementInfo r02 = this.systemMovementInfo;     // Catch: Throwable -> L6
        if (r02 != null) goto L8;
        r02 = this.sdkMovementInfo;     // Catch: Throwable -> L6
    L8:
        if (r02 == null) goto L10;
        Expected<String, MovementInfo> r03 = ExpectedFactory.createValue(r02);     // Catch: Throwable -> L6
        l.f(r03, "{\n            ExpectedFa…mentInfo>(info)\n        }");     // Catch: Throwable -> L6
    L11:
        r32.run(r03);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L10:
        r03 = ExpectedFactory.createError(NO_MOVEMENT_INFO_ERROR);     // Catch: Throwable -> L6
        l.f(r03, "{\n            ExpectedFa…ENT_INFO_ERROR)\n        }");     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.MovementMonitorInterface
    public synchronized void registerObserver(MovementModeObserver r42) {
        monitor-enter(this);
        l.g(r42, "observer");     // Catch: Throwable -> L6
        Map<MovementModeObserver, Handler> r02 = this.observers;     // Catch: Throwable -> L6
        Looper r12 = Looper.myLooper();     // Catch: Throwable -> L6
        if (r12 == null) goto L8;
        Handler r22 = new Handler(r12);     // Catch: Throwable -> L6
    L9:
        r02.put(r42, r22);     // Catch: Throwable -> L6
        if (this.observers.size() != 1) goto L12;
        this.activityRecognition.start();     // Catch: Throwable -> L6
    L12:
        monitor-exit(this);
        return;
    L8:
        r22 = null;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.MovementMonitorInterface
    public synchronized void setMovementInfo(MovementInfo r42) {
        monitor-enter(this);
        l.g(r42, "movementInfo");     // Catch: Throwable -> L7
        if (this.activityRecognition.isPlatformActivityRecognitionAvailable() == true) goto L9;
        this.sdkMovementInfo = new MovementInfo(r42.getMovementMode(), MovementModeProvider.SDK);     // Catch: Throwable -> L7
        notifyObservers(r42);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.MovementMonitorInterface
    public synchronized void unregisterObserver(MovementModeObserver r22) {
        monitor-enter(this);
        l.g(r22, "observer");     // Catch: Throwable -> L7
        this.observers.remove(r22);     // Catch: Throwable -> L7
        if (this.observers.isEmpty() == false) goto L9;
        this.activityRecognition.stop();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
