package org.chromium.net;

import java.time.Duration;
import l0.AbstractC1295x;

/* loaded from: classes.dex */
public final class DnsOptions {
    private final Boolean mEnableStaleDns;
    private final Boolean mPersistHostCache;
    private final Long mPersistHostCachePeriodMillis;
    private final Boolean mPreestablishConnectionsToStaleDnsResults;
    private final StaleDnsOptions mStaleDnsOptions;
    private final Boolean mUseBuiltInDnsResolver;

    public static final class Builder {
        private Boolean mEnableStaleDns;
        private Boolean mPersistHostCache;
        private Long mPersistHostCachePeriodMillis;
        private Boolean mPreestablishConnectionsToStaleDnsResults;
        private StaleDnsOptions mStaleDnsOptions;
        private Boolean mUseBuiltInDnsResolver;

        public Builder() {
        }

        public static /* bridge */ /* synthetic */ Boolean a(Builder r02) {
            return r02.mEnableStaleDns;
        }

        public static /* bridge */ /* synthetic */ Boolean b(Builder r02) {
            return r02.mPersistHostCache;
        }

        public static /* bridge */ /* synthetic */ Long c(Builder r02) {
            return r02.mPersistHostCachePeriodMillis;
        }

        public static /* bridge */ /* synthetic */ Boolean d(Builder r02) {
            return r02.mPreestablishConnectionsToStaleDnsResults;
        }

        public static /* bridge */ /* synthetic */ StaleDnsOptions e(Builder r02) {
            return r02.mStaleDnsOptions;
        }

        public static /* bridge */ /* synthetic */ Boolean f(Builder r02) {
            return r02.mUseBuiltInDnsResolver;
        }

        public DnsOptions build() {
            return new DnsOptions(this);
        }

        public Builder enableStaleDns(boolean r12) {
            this.mEnableStaleDns = Boolean.valueOf(r12);
            return this;
        }

        public Builder persistHostCache(boolean r12) {
            this.mPersistHostCache = Boolean.valueOf(r12);
            return this;
        }

        public Builder preestablishConnectionsToStaleDnsResults(boolean r12) {
            this.mPreestablishConnectionsToStaleDnsResults = Boolean.valueOf(r12);
            return this;
        }

        public Builder setPersistDelay(Duration r32) {
            return setPersistHostCachePeriodMillis(AbstractC1295x.a(r32));
        }

        public Builder setPersistHostCachePeriodMillis(long r12) {
            this.mPersistHostCachePeriodMillis = Long.valueOf(r12);
            return this;
        }

        public Builder setStaleDnsOptions(StaleDnsOptions r12) {
            this.mStaleDnsOptions = r12;
            return this;
        }

        public Builder useBuiltInDnsResolver(boolean r12) {
            this.mUseBuiltInDnsResolver = Boolean.valueOf(r12);
            return this;
        }

        public Builder setStaleDnsOptions(StaleDnsOptions.Builder r12) {
            return setStaleDnsOptions(r12.build());
        }
    }

    public @interface Experimental {
    }

    public static class StaleDnsOptions {
        private final Boolean mAllowCrossNetworkUsage;
        private final Long mFreshLookupTimeoutMillis;
        private final Long mMaxExpiredDelayMillis;
        private final Boolean mUseStaleOnNameNotResolved;

        public static final class Builder {
            private Boolean mAllowCrossNetworkUsage;
            private Long mFreshLookupTimeoutMillis;
            private Long mMaxExpiredDelayMillis;
            private Boolean mUseStaleOnNameNotResolved;

            public Builder() {
            }

            public static /* bridge */ /* synthetic */ Boolean a(Builder r02) {
                return r02.mAllowCrossNetworkUsage;
            }

            public static /* bridge */ /* synthetic */ Long b(Builder r02) {
                return r02.mFreshLookupTimeoutMillis;
            }

            public static /* bridge */ /* synthetic */ Long c(Builder r02) {
                return r02.mMaxExpiredDelayMillis;
            }

            public static /* bridge */ /* synthetic */ Boolean d(Builder r02) {
                return r02.mUseStaleOnNameNotResolved;
            }

            public Builder allowCrossNetworkUsage(boolean r12) {
                this.mAllowCrossNetworkUsage = Boolean.valueOf(r12);
                return this;
            }

            public StaleDnsOptions build() {
                return new StaleDnsOptions(this);
            }

            public Builder setFreshLookupTimeout(Duration r32) {
                return setFreshLookupTimeoutMillis(AbstractC1295x.a(r32));
            }

            public Builder setFreshLookupTimeoutMillis(long r12) {
                this.mFreshLookupTimeoutMillis = Long.valueOf(r12);
                return this;
            }

            public Builder setMaxExpiredDelayMillis(long r12) {
                this.mMaxExpiredDelayMillis = Long.valueOf(r12);
                return this;
            }

            public Builder useStaleOnNameNotResolved(boolean r12) {
                this.mUseStaleOnNameNotResolved = Boolean.valueOf(r12);
                return this;
            }

            public Builder setMaxExpiredDelayMillis(Duration r32) {
                return setMaxExpiredDelayMillis(AbstractC1295x.a(r32));
            }
        }

        public StaleDnsOptions(Builder r22) {
            this.mFreshLookupTimeoutMillis = Builder.b(r22);
            this.mMaxExpiredDelayMillis = Builder.c(r22);
            this.mAllowCrossNetworkUsage = Builder.a(r22);
            this.mUseStaleOnNameNotResolved = Builder.d(r22);
        }

        public static Builder builder() {
            return new Builder();
        }

        public Boolean getAllowCrossNetworkUsage() {
            return this.mAllowCrossNetworkUsage;
        }

        public Long getFreshLookupTimeoutMillis() {
            return this.mFreshLookupTimeoutMillis;
        }

        public Long getMaxExpiredDelayMillis() {
            return this.mMaxExpiredDelayMillis;
        }

        public Boolean getUseStaleOnNameNotResolved() {
            return this.mUseStaleOnNameNotResolved;
        }
    }

    public DnsOptions(Builder r22) {
        this.mEnableStaleDns = Builder.a(r22);
        this.mStaleDnsOptions = Builder.e(r22);
        this.mPersistHostCachePeriodMillis = Builder.c(r22);
        this.mPreestablishConnectionsToStaleDnsResults = Builder.d(r22);
        this.mUseBuiltInDnsResolver = Builder.f(r22);
        this.mPersistHostCache = Builder.b(r22);
    }

    public static Builder builder() {
        return new Builder();
    }

    public Boolean getEnableStaleDns() {
        return this.mEnableStaleDns;
    }

    public Boolean getPersistHostCache() {
        return this.mPersistHostCache;
    }

    public Long getPersistHostCachePeriodMillis() {
        return this.mPersistHostCachePeriodMillis;
    }

    public Boolean getPreestablishConnectionsToStaleDnsResults() {
        return this.mPreestablishConnectionsToStaleDnsResults;
    }

    public StaleDnsOptions getStaleDnsOptions() {
        return this.mStaleDnsOptions;
    }

    public Boolean getUseBuiltInDnsResolver() {
        return this.mUseBuiltInDnsResolver;
    }
}
