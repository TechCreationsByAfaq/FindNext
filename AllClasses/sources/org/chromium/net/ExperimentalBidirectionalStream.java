package org.chromium.net;

import org.chromium.net.BidirectionalStream;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExperimentalBidirectionalStream extends BidirectionalStream {

    @Deprecated
    public static abstract class Builder extends BidirectionalStream.Builder {
        public Builder() {
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder addHeader(String r12, String r22) {
            return addHeader(r12, r22);
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder addHeader(String r12, String r22);

        @Override // org.chromium.net.BidirectionalStream.Builder
        public Builder addRequestAnnotation(Object r12) {
            return this;
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream build() {
            return build();
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract ExperimentalBidirectionalStream build();

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder delayRequestHeadersUntilFirstFlush(boolean r12) {
            return delayRequestHeadersUntilFirstFlush(r12);
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder delayRequestHeadersUntilFirstFlush(boolean r12);

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder setHttpMethod(String r12) {
            return setHttpMethod(r12);
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder setHttpMethod(String r12);

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder setPriority(int r12) {
            return setPriority(r12);
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder setPriority(int r12);

        @Override // org.chromium.net.BidirectionalStream.Builder
        public Builder setTrafficStatsTag(int r12) {
            return this;
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public Builder setTrafficStatsUid(int r12) {
            return this;
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder addRequestAnnotation(Object r12) {
            return addRequestAnnotation(r12);
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder setTrafficStatsTag(int r12) {
            return setTrafficStatsTag(r12);
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder setTrafficStatsUid(int r12) {
            return setTrafficStatsUid(r12);
        }
    }

    public ExperimentalBidirectionalStream() {
    }
}
