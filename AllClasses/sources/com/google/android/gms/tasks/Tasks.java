package com.google.android.gms.tasks;

import android.os.Looper;
import com.google.android.gms.common.internal.I;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class Tasks {
    private Tasks() {
    }

    public static <TResult> TResult await(Task<TResult> r22) {
        if (Looper.getMainLooper() == Looper.myLooper()) goto L18;
        Looper r02 = Looper.myLooper();
        if (r02 != null) goto L7;
    L11:
        I.h(r22, "Task must not be null");
        if (r22.isComplete() == true) goto L14;
        zzad r03 = new zzad(null);
        zzb(r22, r03);
        r03.zza();
        return (TResult) zza(r22);
    L14:
        return (TResult) zza(r22);
    L7:
        if (Objects.equals(r02.getThread().getName(), "GoogleApiHandler") == false) goto L11;
        throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
    L18:
        throw new IllegalStateException("Must not be called on the main application thread");
    }

    @Deprecated
    public static <TResult> Task<TResult> call(Callable<TResult> r12) {
        return call(TaskExecutors.MAIN_THREAD, r12);
    }

    public static <TResult> Task<TResult> forCanceled() {
        zzw r02 = new zzw();
        r02.zzc();
        return r02;
    }

    public static <TResult> Task<TResult> forException(Exception r12) {
        zzw r02 = new zzw();
        r02.zza(r12);
        return r02;
    }

    public static <TResult> Task<TResult> forResult(TResult r12) {
        zzw r02 = new zzw();
        r02.zzb(r12);
        return r02;
    }

    public static Task<Void> whenAll(Collection<? extends Task<?>> r32) {
        if (r32 == null) goto L20;
        if (r32.isEmpty() == true) goto L20;
        Iterator<? extends Task<?>> r02 = r32.iterator();
    L8:
        if (r02.hasNext() == false) goto L14;
        if (r02.next() != null) goto L8;
        throw new NullPointerException("null tasks are not accepted");
    L14:
        zzw r03 = new zzw();
        zzaf r12 = new zzaf(r32.size(), r03);
        Iterator<? extends Task<?>> r33 = r32.iterator();
    L16:
        if (r33.hasNext() == false) goto L18;
        zzb(r33.next(), r12);
        goto L16
    L18:
        return r03;
    L20:
        return forResult(null);
    }

    public static Task<List<Task<?>>> whenAllComplete(Collection<? extends Task<?>> r12) {
        return whenAllComplete(TaskExecutors.MAIN_THREAD, r12);
    }

    public static <TResult> Task<List<TResult>> whenAllSuccess(Collection<? extends Task> r12) {
        return whenAllSuccess(TaskExecutors.MAIN_THREAD, r12);
    }

    public static <T> Task<T> withTimeout(Task<T> r42, long r52, TimeUnit r7) {
        I.h(r42, "Task must not be null");
        if (r52 <= 0) goto L5;
        boolean r02 = true;
    L6:
        I.a("Timeout must be positive", r02);
        I.h(r7, "TimeUnit must not be null");
        final zzb r03 = new zzb();
        final TaskCompletionSource r12 = new TaskCompletionSource(r03);
        final com.google.android.gms.internal.tasks.zza r22 = new com.google.android.gms.internal.tasks.zza(Looper.getMainLooper());
        r22.postDelayed(new zzx(r12), r7.toMillis(r52));
        r42.addOnCompleteListener(new zzy(r22, r12, r03));
        return r12.getTask();
    L5:
        r02 = false;
        goto L6
    }

    private static Object zza(Task r12) {
        if (r12.isSuccessful() == false) goto L7;
        return r12.getResult();
    L7:
        if (r12.isCanceled() == false) goto L11;
        throw new CancellationException("Task is already canceled");
    L11:
        throw new ExecutionException(r12.getException());
    }

    private static void zzb(Task r12, zzae r22) {
        Executor r02 = TaskExecutors.zza;
        r12.addOnSuccessListener(r02, r22);
        r12.addOnFailureListener(r02, r22);
        r12.addOnCanceledListener(r02, r22);
    }

    @Deprecated
    public static <TResult> Task<TResult> call(Executor r22, Callable<TResult> r32) {
        I.h(r22, "Executor must not be null");
        I.h(r32, "Callback must not be null");
        zzw r02 = new zzw();
        r22.execute(new zzz(r02, r32));
        return r02;
    }

    public static Task<List<Task<?>>> whenAllComplete(Executor r22, Collection<? extends Task<?>> r32) {
        if (r32 == null) goto L9;
        if (r32.isEmpty() == true) goto L9;
        return whenAll(r32).continueWithTask(r22, new zzab(r32));
    L9:
        return forResult(Collections.emptyList());
    }

    public static <TResult> Task<List<TResult>> whenAllSuccess(Executor r22, Collection<? extends Task> r32) {
        if (r32 == null) goto L9;
        if (r32.isEmpty() == true) goto L9;
        return (Task<List<TResult>>) whenAll(r32).continueWith(r22, new zzaa(r32));
    L9:
        return forResult(Collections.emptyList());
    }

    public static Task<List<Task<?>>> whenAllComplete(Executor r12, Task<?>... r22) {
        if (r22 == null) goto L9;
        if (r22.length == 0) goto L9;
        return whenAllComplete(r12, Arrays.asList(r22));
    L9:
        return forResult(Collections.emptyList());
    }

    public static <TResult> Task<List<TResult>> whenAllSuccess(Executor r12, Task... r22) {
        if (r22 == null) goto L9;
        if (r22.length == 0) goto L9;
        return whenAllSuccess(r12, Arrays.asList(r22));
    L9:
        return forResult(Collections.emptyList());
    }

    public static Task<List<Task<?>>> whenAllComplete(Task<?>... r12) {
        if (r12 == null) goto L9;
        if (r12.length == 0) goto L9;
        return whenAllComplete(Arrays.asList(r12));
    L9:
        return forResult(Collections.emptyList());
    }

    public static <TResult> Task<List<TResult>> whenAllSuccess(Task... r12) {
        if (r12 == null) goto L9;
        if (r12.length == 0) goto L9;
        return whenAllSuccess(Arrays.asList(r12));
    L9:
        return forResult(Collections.emptyList());
    }

    public static Task<Void> whenAll(Task<?>... r12) {
        if (r12 == null) goto L9;
        if (r12.length == 0) goto L9;
        return whenAll(Arrays.asList(r12));
    L9:
        return forResult(null);
    }

    public static <TResult> TResult await(Task<TResult> r22, long r32, TimeUnit r52) {
        if (Looper.getMainLooper() == Looper.myLooper()) goto L22;
        Looper r02 = Looper.myLooper();
        if (r02 != null) goto L7;
    L11:
        I.h(r22, "Task must not be null");
        I.h(r52, "TimeUnit must not be null");
        if (r22.isComplete() == true) goto L14;
        zzad r03 = new zzad(null);
        zzb(r22, r03);
        if (r03.zzb(r32, r52) == false) goto L20;
        return (TResult) zza(r22);
    L20:
        throw new TimeoutException("Timed out waiting for Task");
    L14:
        return (TResult) zza(r22);
    L7:
        if (Objects.equals(r02.getThread().getName(), "GoogleApiHandler") == false) goto L11;
        throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
    L22:
        throw new IllegalStateException("Must not be called on the main application thread");
    }
}
