package com.mapbox.common.location;

import android.app.Activity;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class FailedTask<T> extends Task<T> {
    private final Exception exception;

    public FailedTask(Exception r22) {
        l.g(r22, "exception");
        this.exception = r22;
    }

    @Override // com.google.android.gms.tasks.Task
    public Task<T> addOnCanceledListener(OnCanceledListener r22) {
        l.g(r22, "p0");
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public Task<T> addOnFailureListener(OnFailureListener r22) {
        l.g(r22, "listener");
        r22.onFailure(this.exception);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public Task<T> addOnSuccessListener(Activity r22, OnSuccessListener<? super T> r32) {
        l.g(r22, "p0");
        l.g(r32, "p1");
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public Exception getException() {
        return this.exception;
    }

    @Override // com.google.android.gms.tasks.Task
    public T getResult() {
        throw new RuntimeExecutionException(this.exception);
    }

    @Override // com.google.android.gms.tasks.Task
    public boolean isCanceled() {
        return false;
    }

    @Override // com.google.android.gms.tasks.Task
    public boolean isComplete() {
        return true;
    }

    @Override // com.google.android.gms.tasks.Task
    public boolean isSuccessful() {
        return false;
    }

    @Override // com.google.android.gms.tasks.Task
    public Task<T> addOnFailureListener(Executor r22, OnFailureListener r32) {
        l.g(r22, "p0");
        l.g(r32, "p1");
        throw new A5.a("Please use addOnFailureListener(listener: OnFailureListener)");
    }

    @Override // com.google.android.gms.tasks.Task
    public Task<T> addOnSuccessListener(OnSuccessListener<? super T> r22) {
        l.g(r22, "p0");
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public <X extends Throwable> T getResult(Class<X> r22) {
        l.g(r22, "exceptionType");
        if (r22.isInstance(this.exception) == false) goto L7;
        throw this.exception;
    L7:
        throw new RuntimeExecutionException(this.exception);
    }

    @Override // com.google.android.gms.tasks.Task
    public Task<T> addOnSuccessListener(Executor r22, OnSuccessListener<? super T> r32) {
        l.g(r22, "p0");
        l.g(r32, "p1");
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public Task<T> addOnFailureListener(Activity r22, OnFailureListener r32) {
        l.g(r22, "p0");
        l.g(r32, "p1");
        throw new A5.a("Please use addOnFailureListener(listener: OnFailureListener)");
    }
}
