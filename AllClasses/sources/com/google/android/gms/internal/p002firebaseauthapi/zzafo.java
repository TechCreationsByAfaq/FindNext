package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class zzafo {
    zzaeo zza;
    Executor zzb;

    public zzafo() {
    }

    public final <ResultT> Task<ResultT> zza(final zzafq<ResultT> r42) {
        final TaskCompletionSource r02 = new TaskCompletionSource();
        this.zzb.execute(new zzafr(this, r42, r02));
        return r02.getTask();
    }
}
