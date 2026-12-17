package org.chromium.net;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class QuicOptions {
    private final Set<String> mClientConnectionOptions;
    private final Boolean mCloseSessionsOnIpChange;
    private final Set<String> mConnectionOptions;
    private final Long mCryptoHandshakeTimeoutSeconds;
    private final Boolean mDelayJobsWithAvailableSpdySession;
    private final Boolean mEnableTlsZeroRtt;
    private final Set<String> mEnabledQuicVersions;
    private final Set<String> mExtraQuicheFlags;
    private final Boolean mGoawaySessionsOnIpChange;
    private final String mHandshakeUserAgent;
    private final Long mIdleConnectionTimeoutSeconds;
    private final Integer mInMemoryServerConfigsCacheSize;
    private final Boolean mIncreaseBrokenServicePeriodExponentially;
    private final Long mInitialBrokenServicePeriodSeconds;
    private final Long mPreCryptoHandshakeIdleTimeoutSeconds;
    private final Set<String> mQuicHostAllowlist;
    private final Long mRetransmittableOnWireTimeoutMillis;
    private final Boolean mRetryWithoutAltSvcOnQuicErrors;

    public static class Builder {
        private final Set<String> mClientConnectionOptions;
        private Boolean mCloseSessionsOnIpChange;
        private final Set<String> mConnectionOptions;
        private Long mCryptoHandshakeTimeoutSeconds;
        private Boolean mDelayJobsWithAvailableSpdySession;
        private Boolean mEnableTlsZeroRtt;
        private final Set<String> mEnabledQuicVersions;
        private final Set<String> mExtraQuicheFlags;
        private Boolean mGoawaySessionsOnIpChange;
        private String mHandshakeUserAgent;
        private Long mIdleConnectionTimeoutSeconds;
        private Integer mInMemoryServerConfigsCacheSize;
        private Boolean mIncreaseBrokenServicePeriodExponentially;
        private Long mInitialBrokenServicePeriodSeconds;
        private Long mPreCryptoHandshakeIdleTimeoutSeconds;
        private final Set<String> mQuicHostAllowlist;
        private Long mRetransmittableOnWireTimeoutMillis;
        private Boolean mRetryWithoutAltSvcOnQuicErrors;

        public Builder() {
            this.mQuicHostAllowlist = new LinkedHashSet();
            this.mEnabledQuicVersions = new LinkedHashSet();
            this.mConnectionOptions = new LinkedHashSet();
            this.mClientConnectionOptions = new LinkedHashSet();
            this.mExtraQuicheFlags = new LinkedHashSet();
        }

        public static /* bridge */ /* synthetic */ Set a(Builder r02) {
            return r02.mClientConnectionOptions;
        }

        public static /* bridge */ /* synthetic */ Boolean b(Builder r02) {
            return r02.mCloseSessionsOnIpChange;
        }

        public static /* bridge */ /* synthetic */ Set c(Builder r02) {
            return r02.mConnectionOptions;
        }

        public static /* bridge */ /* synthetic */ Long d(Builder r02) {
            return r02.mCryptoHandshakeTimeoutSeconds;
        }

        public static /* bridge */ /* synthetic */ Boolean e(Builder r02) {
            return r02.mDelayJobsWithAvailableSpdySession;
        }

        public static /* bridge */ /* synthetic */ Boolean f(Builder r02) {
            return r02.mEnableTlsZeroRtt;
        }

        public static /* bridge */ /* synthetic */ Set g(Builder r02) {
            return r02.mEnabledQuicVersions;
        }

        public static /* bridge */ /* synthetic */ Set h(Builder r02) {
            return r02.mExtraQuicheFlags;
        }

        public static /* bridge */ /* synthetic */ Boolean i(Builder r02) {
            return r02.mGoawaySessionsOnIpChange;
        }

        public static /* bridge */ /* synthetic */ String j(Builder r02) {
            return r02.mHandshakeUserAgent;
        }

        public static /* bridge */ /* synthetic */ Long k(Builder r02) {
            return r02.mIdleConnectionTimeoutSeconds;
        }

        public static /* bridge */ /* synthetic */ Integer l(Builder r02) {
            return r02.mInMemoryServerConfigsCacheSize;
        }

        public static /* bridge */ /* synthetic */ Boolean m(Builder r02) {
            return r02.mIncreaseBrokenServicePeriodExponentially;
        }

        public static /* bridge */ /* synthetic */ Long n(Builder r02) {
            return r02.mInitialBrokenServicePeriodSeconds;
        }

        public static /* bridge */ /* synthetic */ Long o(Builder r02) {
            return r02.mPreCryptoHandshakeIdleTimeoutSeconds;
        }

        public static /* bridge */ /* synthetic */ Set p(Builder r02) {
            return r02.mQuicHostAllowlist;
        }

        public static /* bridge */ /* synthetic */ Long q(Builder r02) {
            return r02.mRetransmittableOnWireTimeoutMillis;
        }

        public static /* bridge */ /* synthetic */ Boolean r(Builder r02) {
            return r02.mRetryWithoutAltSvcOnQuicErrors;
        }

        public Builder addAllowedQuicHost(String r22) {
            this.mQuicHostAllowlist.add(r22);
            return this;
        }

        public Builder addClientConnectionOption(String r22) {
            this.mClientConnectionOptions.add(r22);
            return this;
        }

        public Builder addConnectionOption(String r22) {
            this.mConnectionOptions.add(r22);
            return this;
        }

        public Builder addEnabledQuicVersion(String r22) {
            this.mEnabledQuicVersions.add(r22);
            return this;
        }

        public Builder addExtraQuicheFlag(String r22) {
            this.mExtraQuicheFlags.add(r22);
            return this;
        }

        public QuicOptions build() {
            return new QuicOptions(this);
        }

        public Builder closeSessionsOnIpChange(boolean r12) {
            this.mCloseSessionsOnIpChange = Boolean.valueOf(r12);
            return this;
        }

        public Builder delayJobsWithAvailableSpdySession(boolean r12) {
            this.mDelayJobsWithAvailableSpdySession = Boolean.valueOf(r12);
            return this;
        }

        public Builder enableTlsZeroRtt(boolean r12) {
            this.mEnableTlsZeroRtt = Boolean.valueOf(r12);
            return this;
        }

        public Builder goawaySessionsOnIpChange(boolean r12) {
            this.mGoawaySessionsOnIpChange = Boolean.valueOf(r12);
            return this;
        }

        public Builder increaseBrokenServicePeriodExponentially(boolean r12) {
            this.mIncreaseBrokenServicePeriodExponentially = Boolean.valueOf(r12);
            return this;
        }

        public Builder retryWithoutAltSvcOnQuicErrors(boolean r12) {
            this.mRetryWithoutAltSvcOnQuicErrors = Boolean.valueOf(r12);
            return this;
        }

        public Builder setCryptoHandshakeTimeoutSeconds(long r12) {
            this.mCryptoHandshakeTimeoutSeconds = Long.valueOf(r12);
            return this;
        }

        public Builder setHandshakeUserAgent(String r12) {
            this.mHandshakeUserAgent = r12;
            return this;
        }

        public Builder setIdleConnectionTimeoutSeconds(long r12) {
            this.mIdleConnectionTimeoutSeconds = Long.valueOf(r12);
            return this;
        }

        public Builder setInMemoryServerConfigsCacheSize(int r12) {
            this.mInMemoryServerConfigsCacheSize = Integer.valueOf(r12);
            return this;
        }

        public Builder setInitialBrokenServicePeriodSeconds(long r12) {
            this.mInitialBrokenServicePeriodSeconds = Long.valueOf(r12);
            return this;
        }

        public Builder setPreCryptoHandshakeIdleTimeoutSeconds(long r12) {
            this.mPreCryptoHandshakeIdleTimeoutSeconds = Long.valueOf(r12);
            return this;
        }

        public Builder setRetransmittableOnWireTimeoutMillis(long r12) {
            this.mRetransmittableOnWireTimeoutMillis = Long.valueOf(r12);
            return this;
        }
    }

    public @interface Experimental {
    }

    public @interface QuichePassthroughOption {
    }

    public QuicOptions(Builder r32) {
        this.mQuicHostAllowlist = Collections.unmodifiableSet(new LinkedHashSet(Builder.p(r32)));
        this.mEnabledQuicVersions = Collections.unmodifiableSet(new LinkedHashSet(Builder.g(r32)));
        this.mConnectionOptions = Collections.unmodifiableSet(new LinkedHashSet(Builder.c(r32)));
        this.mClientConnectionOptions = Collections.unmodifiableSet(new LinkedHashSet(Builder.a(r32)));
        this.mInMemoryServerConfigsCacheSize = Builder.l(r32);
        this.mHandshakeUserAgent = Builder.j(r32);
        this.mRetryWithoutAltSvcOnQuicErrors = Builder.r(r32);
        this.mEnableTlsZeroRtt = Builder.f(r32);
        this.mPreCryptoHandshakeIdleTimeoutSeconds = Builder.o(r32);
        this.mCryptoHandshakeTimeoutSeconds = Builder.d(r32);
        this.mIdleConnectionTimeoutSeconds = Builder.k(r32);
        this.mRetransmittableOnWireTimeoutMillis = Builder.q(r32);
        this.mCloseSessionsOnIpChange = Builder.b(r32);
        this.mGoawaySessionsOnIpChange = Builder.i(r32);
        this.mInitialBrokenServicePeriodSeconds = Builder.n(r32);
        this.mIncreaseBrokenServicePeriodExponentially = Builder.m(r32);
        this.mDelayJobsWithAvailableSpdySession = Builder.e(r32);
        this.mExtraQuicheFlags = Collections.unmodifiableSet(new LinkedHashSet(Builder.h(r32)));
    }

    public static Builder builder() {
        return new Builder();
    }

    public Set<String> getClientConnectionOptions() {
        return this.mClientConnectionOptions;
    }

    public Boolean getCloseSessionsOnIpChange() {
        return this.mCloseSessionsOnIpChange;
    }

    public Set<String> getConnectionOptions() {
        return this.mConnectionOptions;
    }

    public Long getCryptoHandshakeTimeoutSeconds() {
        return this.mCryptoHandshakeTimeoutSeconds;
    }

    public Boolean getDelayJobsWithAvailableSpdySession() {
        return this.mDelayJobsWithAvailableSpdySession;
    }

    public Boolean getEnableTlsZeroRtt() {
        return this.mEnableTlsZeroRtt;
    }

    public Set<String> getEnabledQuicVersions() {
        return this.mEnabledQuicVersions;
    }

    public Set<String> getExtraQuicheFlags() {
        return this.mExtraQuicheFlags;
    }

    public Boolean getGoawaySessionsOnIpChange() {
        return this.mGoawaySessionsOnIpChange;
    }

    public String getHandshakeUserAgent() {
        return this.mHandshakeUserAgent;
    }

    public Long getIdleConnectionTimeoutSeconds() {
        return this.mIdleConnectionTimeoutSeconds;
    }

    public Integer getInMemoryServerConfigsCacheSize() {
        return this.mInMemoryServerConfigsCacheSize;
    }

    public Boolean getIncreaseBrokenServicePeriodExponentially() {
        return this.mIncreaseBrokenServicePeriodExponentially;
    }

    public Long getInitialBrokenServicePeriodSeconds() {
        return this.mInitialBrokenServicePeriodSeconds;
    }

    public Long getPreCryptoHandshakeIdleTimeoutSeconds() {
        return this.mPreCryptoHandshakeIdleTimeoutSeconds;
    }

    public Set<String> getQuicHostAllowlist() {
        return this.mQuicHostAllowlist;
    }

    public Long getRetransmittableOnWireTimeoutMillis() {
        return this.mRetransmittableOnWireTimeoutMillis;
    }

    public Boolean getRetryWithoutAltSvcOnQuicErrors() {
        return this.mRetryWithoutAltSvcOnQuicErrors;
    }
}
