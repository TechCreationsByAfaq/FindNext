package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public abstract class CancellationToken {
    public CancellationToken() {
    }

    public abstract boolean isCancellationRequested();

    public abstract CancellationToken onCanceledRequested(OnTokenCanceledListener r12);
}
