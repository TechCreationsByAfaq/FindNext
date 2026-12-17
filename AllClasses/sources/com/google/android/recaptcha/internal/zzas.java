package com.google.android.recaptcha.internal;

import L5.I;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class zzas {
    public static final Task zza(I r22) {
        TaskCompletionSource r12 = new TaskCompletionSource(new CancellationTokenSource().getToken());
        r22.invokeOnCompletion(new zzar(r12, r22));
        return r12.getTask();
    }
}
