package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.i;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* loaded from: classes.dex */
final /* synthetic */ class zzbq implements Continuation {
    private final /* synthetic */ TaskCompletionSource zza;

    public /* synthetic */ zzbq(TaskCompletionSource r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task r32) {
        i r02 = zzbi.zzb;
        TaskCompletionSource r03 = this.zza;
        if (r32.isSuccessful() == false) goto L5;
        r03.trySetResult((Location) r32.getResult());
        return null;
    L5:
        Exception r33 = r32.getException();
        Objects.requireNonNull(r33);
        r03.trySetException(r33);
        return null;
    }
}
