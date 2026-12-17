package org.chromium.net;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class NetworkQualityThroughputListener {
    private final Executor mExecutor;

    public NetworkQualityThroughputListener(Executor r22) {
        if (r22 == null) goto L7;
        this.mExecutor = r22;
        return;
    L7:
        throw new IllegalStateException("Executor must not be null");
    }

    public Executor getExecutor() {
        return this.mExecutor;
    }

    public abstract void onThroughputObservation(int r12, long r22, int r42);
}
