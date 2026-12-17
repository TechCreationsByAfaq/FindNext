package com.mapbox.common.movement;

import B5.a;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class GoogleActivityRecognition$activityUpdatesPendingIntent$2 extends m implements a {
    final /* synthetic */ GoogleActivityRecognition this$0;

    public GoogleActivityRecognition$activityUpdatesPendingIntent$2(GoogleActivityRecognition r12) {
        this.this$0 = r12;
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // B5.a
    public final PendingIntent invoke() {
        if (Build.VERSION.SDK_INT < 31) goto L5;
        int r02 = 167772160;
    L6:
        Intent r12 = new Intent(GoogleActivityRecognition.ACTIVITY_UPDATES_ACTION);
        r12.setPackage(GoogleActivityRecognition.access$getContext$p(this.this$0).getPackageName());
        return PendingIntent.getBroadcast(GoogleActivityRecognition.access$getContext$p(this.this$0), 1000, r12, r02);
    L5:
        r02 = 134217728;
        goto L6
    }
}
