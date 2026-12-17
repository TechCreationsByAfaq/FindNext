package com.google.android.recaptcha.internal;

import B5.c;
import L5.I;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
final class zzar extends m implements c {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ I zzb;

    public zzar(TaskCompletionSource r12, I r22) {
        this.zza = r12;
        this.zzb = r22;
        super(1);
    }

    @Override // B5.c
    public final /* bridge */ /* synthetic */ Object invoke(Object r32) {
        Throwable r33 = (Throwable) r32;
        if ((r33 instanceof CancellationException) == false) goto L5;
        this.zza.setException((Exception) r33);
    L16:
        return C1514n.f14137a;
    L5:
        Throwable r34 = this.zzb.getCompletionExceptionOrNull();
        if (r34 != null) goto L8;
        this.zza.setResult(this.zzb.getCompleted());
        goto L16
    L8:
        TaskCompletionSource r02 = this.zza;
        if ((r34 instanceof Exception) == false) goto L11;
        Exception r12 = (Exception) r34;
    L12:
        if (r12 != null) goto L14;
        r12 = new RuntimeExecutionException(r34);
    L14:
        r02.setException(r12);
        goto L16
    L11:
        r12 = null;
        goto L12
    }
}
