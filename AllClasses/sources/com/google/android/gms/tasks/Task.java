package com.google.android.gms.tasks;

import android.app.Activity;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class Task<TResult> {
    public Task() {
    }

    public Task<TResult> addOnCanceledListener(Activity r12, OnCanceledListener r22) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    public Task<TResult> addOnCompleteListener(Activity r12, OnCompleteListener<TResult> r22) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public abstract Task<TResult> addOnFailureListener(Activity r12, OnFailureListener r22);

    public abstract Task<TResult> addOnFailureListener(OnFailureListener r12);

    public abstract Task<TResult> addOnFailureListener(Executor r12, OnFailureListener r22);

    public abstract Task<TResult> addOnSuccessListener(Activity r12, OnSuccessListener<? super TResult> r22);

    public abstract Task<TResult> addOnSuccessListener(OnSuccessListener<? super TResult> r12);

    public abstract Task<TResult> addOnSuccessListener(Executor r12, OnSuccessListener<? super TResult> r22);

    public <TContinuationResult> Task<TContinuationResult> continueWith(Continuation<TResult, TContinuationResult> r22) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public <TContinuationResult> Task<TContinuationResult> continueWithTask(Continuation<TResult, Task<TContinuationResult>> r22) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    public abstract Exception getException();

    public abstract TResult getResult();

    public abstract <X extends Throwable> TResult getResult(Class<X> r12);

    public abstract boolean isCanceled();

    public abstract boolean isComplete();

    public abstract boolean isSuccessful();

    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(SuccessContinuation<TResult, TContinuationResult> r22) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    public Task<TResult> addOnCanceledListener(OnCanceledListener r22) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    public Task<TResult> addOnCompleteListener(OnCompleteListener<TResult> r22) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public <TContinuationResult> Task<TContinuationResult> continueWith(Executor r12, Continuation<TResult, TContinuationResult> r22) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public <TContinuationResult> Task<TContinuationResult> continueWithTask(Executor r12, Continuation<TResult, Task<TContinuationResult>> r22) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(Executor r12, SuccessContinuation<TResult, TContinuationResult> r22) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    public Task<TResult> addOnCanceledListener(Executor r12, OnCanceledListener r22) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    public Task<TResult> addOnCompleteListener(Executor r12, OnCompleteListener<TResult> r22) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }
}
