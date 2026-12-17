package com.mapbox.common.module.cronet;

import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpRequestErrorType;
import com.mapbox.common.Scheduler;
import com.mapbox.common.Task;
import com.mapbox.common.module.RequestDetail;
import com.mapbox.common.module.cronet.UrlCallback;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import org.chromium.net.UrlRequest;

/* loaded from: classes.dex */
public final class CronetRequestDetail implements RequestDetail, UrlCallback.StatusCallback, Task {
    public static final Companion Companion = null;
    public static final long DEFAULT_READ_TIMEOUT = 60;
    private final UrlCallback callback;
    private final UrlRequest request;
    private final Scheduler scheduler;
    private CronetTimeout timeout;
    private long timeoutSeconds;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public CronetRequestDetail(UrlRequest r22, UrlCallback r32, long r42, Scheduler r6) {
        l.g(r22, "request");
        l.g(r32, "callback");
        l.g(r6, "scheduler");
        this.request = r22;
        this.callback = r32;
        this.timeoutSeconds = r42;
        this.scheduler = r6;
        if (r42 > 0) goto L6;
        this.timeoutSeconds = 60;
        return;
    }

    private final CronetTimeout createTimeout(long r32) {
        return new CronetTimeout(this.scheduler, r32, this);
    }

    @Override // com.mapbox.common.module.RequestDetail
    public void cancel(HttpRequestError r22) {
        if (r22 == null) goto L4;
        this.callback.setCancelReason(r22);
    L4:
        this.request.cancel();
    }

    @Override // com.mapbox.common.module.cronet.UrlCallback.StatusCallback
    public void onDone() {
        CronetTimeout r02 = this.timeout;
        if (r02 == null) goto L6;
        r02.cancel();
        return;
    L6:
        l.l("timeout");
        throw null;
    }

    @Override // com.mapbox.common.module.cronet.UrlCallback.StatusCallback
    public void onRead() {
        CronetTimeout r02 = this.timeout;
        if (r02 == null) goto L6;
        r02.resetDeadline();
        return;
    L6:
        l.l("timeout");
        throw null;
    }

    @Override // com.mapbox.common.Task
    public void run() {
        if (this.request.isDone() == true) goto L6;
        cancel(new HttpRequestError(HttpRequestErrorType.REQUEST_TIMED_OUT, "Request timed out (" + this.timeoutSeconds + " seconds)"));
        return;
    }

    @Override // com.mapbox.common.module.RequestDetail
    public void start() {
        CronetTimeout r02 = createTimeout(this.timeoutSeconds);
        this.timeout = r02;
        if (r02 == null) goto L6;
        r02.start();
        this.callback.getStatus(this);
        this.request.start();
        return;
    L6:
        l.l("timeout");
        throw null;
    }
}
