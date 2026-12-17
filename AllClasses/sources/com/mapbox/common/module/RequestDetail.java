package com.mapbox.common.module;

import com.mapbox.common.HttpRequestError;

/* loaded from: classes.dex */
public interface RequestDetail {

    public static final class DefaultImpls {
        public static /* synthetic */ void cancel$default(RequestDetail r02, HttpRequestError r12, int r22, Object r32) {
            if (r32 != null) goto L9;
            if ((r22 & 1) == 0) goto L6;
            r12 = null;
        L6:
            r02.cancel(r12);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
    }

    void cancel(HttpRequestError r12);

    void start();
}
