package com.google.android.gms.location;

import Q2.C0449d;
import Q2.v;
import android.app.PendingIntent;
import com.google.android.gms.common.api.internal.C0842b;
import com.google.android.gms.common.api.q;
import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
public interface ActivityRecognitionClient extends q {
    @Override // com.google.android.gms.common.api.q
    /* synthetic */ C0842b getApiKey();

    Task<Void> removeActivityTransitionUpdates(PendingIntent r12);

    Task<Void> removeActivityUpdates(PendingIntent r12);

    Task<Void> removeSleepSegmentUpdates(PendingIntent r12);

    Task<Void> requestActivityTransitionUpdates(C0449d r12, PendingIntent r22);

    Task<Void> requestActivityUpdates(long r12, PendingIntent r32);

    Task<Void> requestSleepSegmentUpdates(PendingIntent r12, v r22);
}
