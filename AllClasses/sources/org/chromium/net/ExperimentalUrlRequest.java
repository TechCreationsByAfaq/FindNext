package org.chromium.net;

import java.util.concurrent.Executor;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlRequest;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExperimentalUrlRequest extends UrlRequest {

    @Deprecated
    public static abstract class Builder extends UrlRequest.Builder {
        public static final int DEFAULT_IDEMPOTENCY = 0;
        public static final int IDEMPOTENT = 1;
        public static final int NOT_IDEMPOTENT = 2;

        public Builder() {
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder addHeader(String r12, String r22);

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder addHeader(String r12, String r22) {
            return addHeader(r12, r22);
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public Builder addRequestAnnotation(Object r12) {
            return this;
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder allowDirectExecutor();

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder allowDirectExecutor() {
            return allowDirectExecutor();
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract ExperimentalUrlRequest build();

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest build() {
            return build();
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder disableCache();

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder disableCache() {
            return disableCache();
        }

        public Builder disableConnectionMigration() {
            return this;
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder setHttpMethod(String r12);

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder setHttpMethod(String r12) {
            return setHttpMethod(r12);
        }

        public Builder setIdempotency(int r12) {
            return this;
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder setPriority(int r12);

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder setPriority(int r12) {
            return setPriority(r12);
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public Builder setRequestFinishedListener(RequestFinishedInfo.Listener r12) {
            return this;
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public Builder setTrafficStatsTag(int r12) {
            return this;
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public Builder setTrafficStatsUid(int r12) {
            return this;
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder setUploadDataProvider(UploadDataProvider r12, Executor r22);

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder setUploadDataProvider(UploadDataProvider r12, Executor r22) {
            return setUploadDataProvider(r12, r22);
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder addRequestAnnotation(Object r12) {
            return addRequestAnnotation(r12);
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder setRequestFinishedListener(RequestFinishedInfo.Listener r12) {
            return setRequestFinishedListener(r12);
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder setTrafficStatsTag(int r12) {
            return setTrafficStatsTag(r12);
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder setTrafficStatsUid(int r12) {
            return setTrafficStatsUid(r12);
        }
    }

    public ExperimentalUrlRequest() {
    }
}
