package com.google.android.gms.tasks;

import android.app.Activity;
import com.google.android.gms.common.internal.I;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class zzw<TResult> extends Task<TResult> {
    private final Object zza;
    private final zzr zzb;
    private boolean zzc;
    private volatile boolean zzd;
    private Object zze;
    private Exception zzf;

    public zzw() {
        this.zza = new Object();
        this.zzb = new zzr();
    }

    private final void zzf() {
        I.i("Task is not yet complete", this.zzc);
    }

    private final void zzg() {
        if (this.zzd == true) goto L6;
        return;
    L6:
        throw new CancellationException("Task is already canceled.");
    }

    private final void zzh() {
        if (this.zzc == true) goto L6;
        return;
    L6:
        throw DuplicateTaskCompletionException.of(this);
    }

    private final void zzi() {
        Object r02 = this.zza;
        monitor-enter(r02);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == true) goto L10;
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L10:
        monitor-exit(r02);     // Catch: Throwable -> L8
        this.zzb.zzb(this);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> addOnCanceledListener(Activity r32, OnCanceledListener r42) {
        zzh r02 = new zzh(TaskExecutors.MAIN_THREAD, r42);
        this.zzb.zza(r02);
        zzv.zza(r32).zzb(r02);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> addOnCompleteListener(Activity r32, OnCompleteListener<TResult> r42) {
        zzj r02 = new zzj(TaskExecutors.MAIN_THREAD, r42);
        this.zzb.zza(r02);
        zzv.zza(r32).zzb(r02);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> addOnFailureListener(Activity r32, OnFailureListener r42) {
        zzl r02 = new zzl(TaskExecutors.MAIN_THREAD, r42);
        this.zzb.zza(r02);
        zzv.zza(r32).zzb(r02);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> addOnSuccessListener(Activity r32, OnSuccessListener<? super TResult> r42) {
        zzn r02 = new zzn(TaskExecutors.MAIN_THREAD, r42);
        this.zzb.zza(r02);
        zzv.zza(r32).zzb(r02);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWith(Continuation<TResult, TContinuationResult> r22) {
        return continueWith(TaskExecutors.MAIN_THREAD, r22);
    }

    @Override // com.google.android.gms.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Continuation<TResult, Task<TContinuationResult>> r22) {
        return continueWithTask(TaskExecutors.MAIN_THREAD, r22);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception getException() {
        Object r02 = this.zza;
        monitor-enter(r02);
        Exception r12 = this.zzf;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.Task
    public final TResult getResult() {
        Object r02 = this.zza;
        monitor-enter(r02);
        zzf();     // Catch: Throwable -> L9
        zzg();     // Catch: Throwable -> L9
        Exception r12 = this.zzf;     // Catch: Throwable -> L9
        if (r12 != null) goto L12;
        TResult r13 = (TResult) this.zze;
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r13;
    L12:
        throw new RuntimeExecutionException(r12);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isCanceled() {
        return this.zzd;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isComplete() {
        Object r02 = this.zza;
        monitor-enter(r02);
        boolean r12 = this.zzc;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isSuccessful() {
        Object r02 = this.zza;
        monitor-enter(r02);
        boolean r22 = false;
        if (this.zzc == true) goto L7;
    L13:
        monitor-exit(r02);     // Catch: Throwable -> L11
        return r22;
    L7:
        if (this.zzd == true) goto L13;
        if (this.zzf != null) goto L13;
        r22 = true;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(SuccessContinuation<TResult, TContinuationResult> r42) {
        Executor r02 = TaskExecutors.MAIN_THREAD;
        zzw r12 = new zzw();
        zzp r22 = new zzp(r02, r42, r12);
        this.zzb.zza(r22);
        zzi();
        return r12;
    }

    public final void zza(Exception r32) {
        I.h(r32, "Exception must not be null");
        Object r02 = this.zza;
        monitor-enter(r02);
        zzh();     // Catch: Throwable -> L8
        this.zzc = true;     // Catch: Throwable -> L8
        this.zzf = r32;     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        this.zzb.zzb(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void zzb(Object r32) {
        Object r02 = this.zza;
        monitor-enter(r02);
        zzh();     // Catch: Throwable -> L8
        this.zzc = true;     // Catch: Throwable -> L8
        this.zze = r32;     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        this.zzb.zzb(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final boolean zzc() {
        Object r02 = this.zza;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == false) goto L11;
        monitor-exit(r02);     // Catch: Throwable -> L9
        return false;
    L11:
        this.zzc = true;     // Catch: Throwable -> L9
        this.zzd = true;     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        this.zzb.zzb(this);
        return true;
    }

    public final boolean zzd(Exception r32) {
        I.h(r32, "Exception must not be null");
        Object r02 = this.zza;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == false) goto L11;
        monitor-exit(r02);     // Catch: Throwable -> L9
        return false;
    L11:
        this.zzc = true;     // Catch: Throwable -> L9
        this.zzf = r32;     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        this.zzb.zzb(this);
        return true;
    }

    public final boolean zze(Object r32) {
        Object r02 = this.zza;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == false) goto L11;
        monitor-exit(r02);     // Catch: Throwable -> L9
        return false;
    L11:
        this.zzc = true;     // Catch: Throwable -> L9
        this.zze = r32;     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        this.zzb.zzb(this);
        return true;
    }

    @Override // com.google.android.gms.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWith(Executor r32, Continuation<TResult, TContinuationResult> r42) {
        zzw r02 = new zzw();
        zzd r12 = new zzd(r32, r42, r02);
        this.zzb.zza(r12);
        zzi();
        return r02;
    }

    @Override // com.google.android.gms.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Executor r32, Continuation<TResult, Task<TContinuationResult>> r42) {
        zzw r02 = new zzw();
        zzf r12 = new zzf(r32, r42, r02);
        this.zzb.zza(r12);
        zzi();
        return r02;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> addOnCanceledListener(OnCanceledListener r22) {
        addOnCanceledListener(TaskExecutors.MAIN_THREAD, r22);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> addOnCompleteListener(OnCompleteListener<TResult> r32) {
        zzj r12 = new zzj(TaskExecutors.MAIN_THREAD, r32);
        this.zzb.zza(r12);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> addOnFailureListener(OnFailureListener r22) {
        addOnFailureListener(TaskExecutors.MAIN_THREAD, r22);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> addOnSuccessListener(OnSuccessListener<? super TResult> r22) {
        addOnSuccessListener(TaskExecutors.MAIN_THREAD, r22);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(Executor r32, SuccessContinuation<TResult, TContinuationResult> r42) {
        zzw r02 = new zzw();
        zzp r12 = new zzp(r32, r42, r02);
        this.zzb.zza(r12);
        zzi();
        return r02;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> addOnCanceledListener(Executor r22, OnCanceledListener r32) {
        zzh r02 = new zzh(r22, r32);
        this.zzb.zza(r02);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> addOnFailureListener(Executor r22, OnFailureListener r32) {
        zzl r02 = new zzl(r22, r32);
        this.zzb.zza(r02);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> addOnSuccessListener(Executor r22, OnSuccessListener<? super TResult> r32) {
        zzn r02 = new zzn(r22, r32);
        this.zzb.zza(r02);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> addOnCompleteListener(Executor r22, OnCompleteListener<TResult> r32) {
        zzj r02 = new zzj(r22, r32);
        this.zzb.zza(r02);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final <X extends Throwable> TResult getResult(Class<X> r32) {
        Object r02 = this.zza;
        monitor-enter(r02);
        zzf();     // Catch: Throwable -> L11
        zzg();     // Catch: Throwable -> L11
        if (r32.isInstance(this.zzf) == true) goto L16;
        Exception r33 = this.zzf;     // Catch: Throwable -> L11
        if (r33 != null) goto L14;
        TResult r34 = (TResult) this.zze;
        monitor-exit(r02);     // Catch: Throwable -> L11
        return r34;
    L14:
        throw new RuntimeExecutionException(r33);     // Catch: Throwable -> L11
    L16:
        throw r32.cast(this.zzf);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }
}
