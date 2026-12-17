package com.mapbox.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.mapbox.common.LifecycleMonitorAndroid;
import com.mapbox.common.LifecycleService;

/* loaded from: classes.dex */
public final class LifecycleMonitorAndroid$lifecycleServiceConnection$1 implements ServiceConnection {
    final /* synthetic */ LifecycleMonitorAndroid this$0;

    public LifecycleMonitorAndroid$lifecycleServiceConnection$1(LifecycleMonitorAndroid r12) {
        this.this$0 = r12;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName r32, IBinder r42) {
        if ((r42 instanceof LifecycleService.Binder) == false) goto L9;
        LifecycleMonitorAndroid.access$setLifecycleService$p(this.this$0, ((LifecycleService.Binder) r42).getService());
        LifecycleService r33 = LifecycleMonitorAndroid.access$getLifecycleService$p(this.this$0);
        if (r33 == null) goto L7;
        r33.setCallback(LifecycleMonitorAndroid.access$getLifecycleServiceCallback$p(this.this$0));
    L7:
        LifecycleMonitorAndroid.updateMonitorState$default(this.this$0, LifecycleMonitorAndroid.MonitorState.STARTED, null, 2, null);
        return;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName r42) {
        LifecycleMonitorAndroid.access$setLifecycleService$p(this.this$0, null);
        LifecycleMonitorAndroid.updateMonitorState$default(this.this$0, LifecycleMonitorAndroid.MonitorState.STOPPED, null, 2, null);
    }
}
