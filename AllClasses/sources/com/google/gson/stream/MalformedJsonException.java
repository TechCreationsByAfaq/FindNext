package com.google.gson.stream;

import java.io.IOException;

/* loaded from: classes.dex */
public final class MalformedJsonException extends IOException {
    private static final long serialVersionUID = 1;

    public MalformedJsonException(String r12) {
        super(r12);
    }

    public MalformedJsonException(String r12, Throwable r22) {
        super(r12, r22);
    }

    public MalformedJsonException(Throwable r12) {
        super(r12);
    }
}
