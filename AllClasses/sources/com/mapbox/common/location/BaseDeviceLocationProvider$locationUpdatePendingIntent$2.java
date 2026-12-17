package com.mapbox.common.location;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class BaseDeviceLocationProvider$locationUpdatePendingIntent$2 extends m implements B5.a {
    final /* synthetic */ BaseDeviceLocationProvider this$0;

    public BaseDeviceLocationProvider$locationUpdatePendingIntent$2(BaseDeviceLocationProvider r12) {
        this.this$0 = r12;
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // B5.a
    public final PendingIntent invoke() {
        Intent r02 = new Intent(this.this$0.getContext(), LocationUpdatesReceiver.class);
        r02.setAction(LocationUpdatesReceiver.ACTION_PROCESS_LOCATION_UPDATES);
        if (Build.VERSION.SDK_INT < 31) goto L5;
        int r12 = 167772160;
    L6:
        r02.putExtra(LocationUpdatesReceiver.LOCATION_PROVIDER_ID_KEY, this.this$0.getPersistentId());
        return PendingIntent.getBroadcast(this.this$0.getContext(), this.this$0.getPersistentId(), r02, r12);
    L5:
        r12 = 134217728;
        goto L6
    }
}
