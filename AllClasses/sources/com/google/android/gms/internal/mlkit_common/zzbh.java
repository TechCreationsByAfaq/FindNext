package com.google.android.gms.internal.mlkit_common;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class zzbh extends zzaj implements ExecutorService {
    public zzbh() {
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long r22, TimeUnit r42) {
        return zzb().awaitTermination(r22, r42);
    }

    public void execute(Runnable r22) {
        zzb().execute(r22);
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection r22) {
        return zzb().invokeAll(r22);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection r22) {
        return zzb().invokeAny(r22);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return zzb().isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return zzb().isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        zzb().shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        return zzb().shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable r22) {
        return zzb().submit(r22);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzaj
    public /* bridge */ /* synthetic */ Object zza() {
        throw null;
    }

    public abstract ExecutorService zzb();

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection r22, long r32, TimeUnit r52) {
        return zzb().invokeAll(r22, r32, r52);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection r22, long r32, TimeUnit r52) {
        return zzb().invokeAny(r22, r32, r52);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable r22, Object r32) {
        return zzb().submit(r22, r32);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Callable r22) {
        return zzb().submit(r22);
    }
}
