package org.chromium.net;

/* loaded from: classes.dex */
public abstract class QuicException extends NetworkException {
    public QuicException(String r12, Throwable r22) {
        super(r12, r22);
    }

    public abstract int getQuicDetailedErrorCode();
}
