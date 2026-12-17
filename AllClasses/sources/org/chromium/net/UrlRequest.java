package org.chromium.net;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import org.chromium.net.RequestFinishedInfo;

/* loaded from: classes.dex */
public abstract class UrlRequest {

    public static abstract class Builder {
        public static final int REQUEST_PRIORITY_HIGHEST = 4;
        public static final int REQUEST_PRIORITY_IDLE = 0;
        public static final int REQUEST_PRIORITY_LOW = 2;
        public static final int REQUEST_PRIORITY_LOWEST = 1;
        public static final int REQUEST_PRIORITY_MEDIUM = 3;

        public Builder() {
        }

        public abstract Builder addHeader(String r12, String r22);

        public Builder addRequestAnnotation(Object r12) {
            return this;
        }

        public abstract Builder allowDirectExecutor();

        public Builder bindToNetwork(long r12) {
            return this;
        }

        public abstract UrlRequest build();

        public abstract Builder disableCache();

        public abstract Builder setHttpMethod(String r12);

        public abstract Builder setPriority(int r12);

        public Builder setRequestFinishedListener(RequestFinishedInfo.Listener r12) {
            return this;
        }

        public Builder setTrafficStatsTag(int r12) {
            return this;
        }

        public Builder setTrafficStatsUid(int r12) {
            return this;
        }

        public abstract Builder setUploadDataProvider(UploadDataProvider r12, Executor r22);
    }

    public static abstract class Callback {
        public Callback() {
        }

        public void onCanceled(UrlRequest r12, UrlResponseInfo r22) {
        }

        public abstract void onFailed(UrlRequest r12, UrlResponseInfo r22, CronetException r32);

        public abstract void onReadCompleted(UrlRequest r12, UrlResponseInfo r22, ByteBuffer r32);

        public abstract void onRedirectReceived(UrlRequest r12, UrlResponseInfo r22, String r32);

        public abstract void onResponseStarted(UrlRequest r12, UrlResponseInfo r22);

        public abstract void onSucceeded(UrlRequest r12, UrlResponseInfo r22);
    }

    public static class Status {
        public static final int CONNECTING = 10;
        public static final int DOWNLOADING_PAC_FILE = 5;
        public static final int ESTABLISHING_PROXY_TUNNEL = 8;
        public static final int IDLE = 0;
        public static final int INVALID = -1;
        public static final int READING_RESPONSE = 14;
        public static final int RESOLVING_HOST = 9;
        public static final int RESOLVING_HOST_IN_PAC_FILE = 7;
        public static final int RESOLVING_PROXY_FOR_URL = 6;
        public static final int SENDING_REQUEST = 12;
        public static final int SSL_HANDSHAKE = 11;
        public static final int WAITING_FOR_AVAILABLE_SOCKET = 2;
        public static final int WAITING_FOR_CACHE = 4;
        public static final int WAITING_FOR_DELEGATE = 3;
        public static final int WAITING_FOR_RESPONSE = 13;
        public static final int WAITING_FOR_STALLED_SOCKET_POOL = 1;

        private Status() {
        }
    }

    public static abstract class StatusListener {
        public StatusListener() {
        }

        public abstract void onStatus(int r12);
    }

    public UrlRequest() {
    }

    public abstract void cancel();

    public abstract void followRedirect();

    public abstract void getStatus(StatusListener r12);

    public abstract boolean isDone();

    public abstract void read(ByteBuffer r12);

    public abstract void start();
}
