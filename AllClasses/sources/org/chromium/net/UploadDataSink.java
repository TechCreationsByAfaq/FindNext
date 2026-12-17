package org.chromium.net;

/* loaded from: classes.dex */
public abstract class UploadDataSink {
    public UploadDataSink() {
    }

    public abstract void onReadError(Exception r12);

    public abstract void onReadSucceeded(boolean r12);

    public abstract void onRewindError(Exception r12);

    public abstract void onRewindSucceeded();
}
