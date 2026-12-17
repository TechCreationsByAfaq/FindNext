package org.chromium.net;

import java.nio.ByteBuffer;
import org.chromium.net.UrlResponseInfo;

/* loaded from: classes.dex */
public abstract class BidirectionalStream {

    public static abstract class Builder {
        public static final int STREAM_PRIORITY_HIGHEST = 4;
        public static final int STREAM_PRIORITY_IDLE = 0;
        public static final int STREAM_PRIORITY_LOW = 2;
        public static final int STREAM_PRIORITY_LOWEST = 1;
        public static final int STREAM_PRIORITY_MEDIUM = 3;

        public Builder() {
        }

        public abstract Builder addHeader(String r12, String r22);

        public Builder addRequestAnnotation(Object r12) {
            return this;
        }

        public Builder bindToNetwork(long r12) {
            return this;
        }

        public abstract BidirectionalStream build();

        public abstract Builder delayRequestHeadersUntilFirstFlush(boolean r12);

        public abstract Builder setHttpMethod(String r12);

        public abstract Builder setPriority(int r12);

        public Builder setTrafficStatsTag(int r12) {
            return this;
        }

        public Builder setTrafficStatsUid(int r12) {
            return this;
        }
    }

    public static abstract class Callback {
        public Callback() {
        }

        public void onCanceled(BidirectionalStream r12, UrlResponseInfo r22) {
        }

        public abstract void onFailed(BidirectionalStream r12, UrlResponseInfo r22, CronetException r32);

        public abstract void onReadCompleted(BidirectionalStream r12, UrlResponseInfo r22, ByteBuffer r32, boolean r42);

        public abstract void onResponseHeadersReceived(BidirectionalStream r12, UrlResponseInfo r22);

        public void onResponseTrailersReceived(BidirectionalStream r12, UrlResponseInfo r22, UrlResponseInfo.HeaderBlock r32) {
        }

        public abstract void onStreamReady(BidirectionalStream r12);

        public abstract void onSucceeded(BidirectionalStream r12, UrlResponseInfo r22);

        public abstract void onWriteCompleted(BidirectionalStream r12, UrlResponseInfo r22, ByteBuffer r32, boolean r42);
    }

    public BidirectionalStream() {
    }

    public abstract void cancel();

    public abstract void flush();

    public abstract boolean isDone();

    public abstract void read(ByteBuffer r12);

    public abstract void start();

    public abstract void write(ByteBuffer r12, boolean r22);
}
