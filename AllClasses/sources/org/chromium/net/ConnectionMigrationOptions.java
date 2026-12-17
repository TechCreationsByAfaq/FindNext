package org.chromium.net;

/* loaded from: classes.dex */
public class ConnectionMigrationOptions {
    private final Boolean mAllowNonDefaultNetworkUsage;
    private final Boolean mAllowServerMigration;
    private final Boolean mEnableDefaultNetworkMigration;
    private final Boolean mEnablePathDegradationMigration;
    private final Long mIdleMigrationPeriodSeconds;
    private final Integer mMaxPathDegradingEagerMigrationsCount;
    private final Long mMaxTimeOnNonDefaultNetworkSeconds;
    private final Integer mMaxWriteErrorEagerMigrationsCount;
    private final Boolean mMigrateIdleConnections;
    private final Boolean mRetryPreHandshakeErrorsOnAlternateNetwork;

    public static class Builder {
        private Boolean mAllowNonDefaultNetworkUsage;
        private Boolean mAllowServerMigration;
        private Boolean mEnableDefaultNetworkConnectionMigration;
        private Boolean mEnablePathDegradationMigration;
        private Long mIdleConnectionMigrationPeriodSeconds;
        private Integer mMaxPathDegradingEagerMigrationsCount;
        private Long mMaxTimeOnNonDefaultNetworkSeconds;
        private Integer mMaxWriteErrorEagerMigrationsCount;
        private Boolean mMigrateIdleConnections;
        private Boolean mRetryPreHandshakeErrorsOnAlternateNetwork;

        public Builder() {
        }

        public static /* bridge */ /* synthetic */ Boolean a(Builder r02) {
            return r02.mAllowNonDefaultNetworkUsage;
        }

        public static /* bridge */ /* synthetic */ Boolean b(Builder r02) {
            return r02.mAllowServerMigration;
        }

        public static /* bridge */ /* synthetic */ Boolean c(Builder r02) {
            return r02.mEnableDefaultNetworkConnectionMigration;
        }

        public static /* bridge */ /* synthetic */ Boolean d(Builder r02) {
            return r02.mEnablePathDegradationMigration;
        }

        public static /* bridge */ /* synthetic */ Long e(Builder r02) {
            return r02.mIdleConnectionMigrationPeriodSeconds;
        }

        public static /* bridge */ /* synthetic */ Integer f(Builder r02) {
            return r02.mMaxPathDegradingEagerMigrationsCount;
        }

        public static /* bridge */ /* synthetic */ Long g(Builder r02) {
            return r02.mMaxTimeOnNonDefaultNetworkSeconds;
        }

        public static /* bridge */ /* synthetic */ Integer h(Builder r02) {
            return r02.mMaxWriteErrorEagerMigrationsCount;
        }

        public static /* bridge */ /* synthetic */ Boolean i(Builder r02) {
            return r02.mMigrateIdleConnections;
        }

        public static /* bridge */ /* synthetic */ Boolean j(Builder r02) {
            return r02.mRetryPreHandshakeErrorsOnAlternateNetwork;
        }

        public Builder allowNonDefaultNetworkUsage(boolean r12) {
            this.mAllowNonDefaultNetworkUsage = Boolean.valueOf(r12);
            return this;
        }

        public Builder allowServerMigration(boolean r12) {
            this.mAllowServerMigration = Boolean.valueOf(r12);
            return this;
        }

        public ConnectionMigrationOptions build() {
            return new ConnectionMigrationOptions(this);
        }

        public Builder enableDefaultNetworkMigration(boolean r12) {
            this.mEnableDefaultNetworkConnectionMigration = Boolean.valueOf(r12);
            return this;
        }

        public Builder enablePathDegradationMigration(boolean r12) {
            this.mEnablePathDegradationMigration = Boolean.valueOf(r12);
            return this;
        }

        public Builder migrateIdleConnections(boolean r12) {
            this.mMigrateIdleConnections = Boolean.valueOf(r12);
            return this;
        }

        public Builder retryPreHandshakeErrorsOnNonDefaultNetwork(boolean r12) {
            this.mRetryPreHandshakeErrorsOnAlternateNetwork = Boolean.valueOf(r12);
            return this;
        }

        public Builder setIdleConnectionMigrationPeriodSeconds(long r12) {
            this.mIdleConnectionMigrationPeriodSeconds = Long.valueOf(r12);
            return this;
        }

        public Builder setMaxPathDegradingNonDefaultNetworkMigrationsCount(int r12) {
            this.mMaxPathDegradingEagerMigrationsCount = Integer.valueOf(r12);
            return this;
        }

        public Builder setMaxTimeOnNonDefaultNetworkSeconds(long r12) {
            this.mMaxTimeOnNonDefaultNetworkSeconds = Long.valueOf(r12);
            return this;
        }

        public Builder setMaxWriteErrorNonDefaultNetworkMigrationsCount(int r12) {
            this.mMaxWriteErrorEagerMigrationsCount = Integer.valueOf(r12);
            return this;
        }
    }

    public @interface Experimental {
    }

    public ConnectionMigrationOptions(Builder r22) {
        this.mEnableDefaultNetworkMigration = Builder.c(r22);
        this.mEnablePathDegradationMigration = Builder.d(r22);
        this.mAllowServerMigration = Builder.b(r22);
        this.mMigrateIdleConnections = Builder.i(r22);
        this.mIdleMigrationPeriodSeconds = Builder.e(r22);
        this.mRetryPreHandshakeErrorsOnAlternateNetwork = Builder.j(r22);
        this.mAllowNonDefaultNetworkUsage = Builder.a(r22);
        this.mMaxTimeOnNonDefaultNetworkSeconds = Builder.g(r22);
        this.mMaxWriteErrorEagerMigrationsCount = Builder.h(r22);
        this.mMaxPathDegradingEagerMigrationsCount = Builder.f(r22);
    }

    public static Builder builder() {
        return new Builder();
    }

    public Boolean getAllowNonDefaultNetworkUsage() {
        return this.mAllowNonDefaultNetworkUsage;
    }

    public Boolean getAllowServerMigration() {
        return this.mAllowServerMigration;
    }

    public Boolean getEnableDefaultNetworkMigration() {
        return this.mEnableDefaultNetworkMigration;
    }

    public Boolean getEnablePathDegradationMigration() {
        return this.mEnablePathDegradationMigration;
    }

    public Long getIdleMigrationPeriodSeconds() {
        return this.mIdleMigrationPeriodSeconds;
    }

    public Integer getMaxPathDegradingEagerMigrationsCount() {
        return this.mMaxPathDegradingEagerMigrationsCount;
    }

    public Long getMaxTimeOnNonDefaultNetworkSeconds() {
        return this.mMaxTimeOnNonDefaultNetworkSeconds;
    }

    public Integer getMaxWriteErrorEagerMigrationsCount() {
        return this.mMaxWriteErrorEagerMigrationsCount;
    }

    public Boolean getMigrateIdleConnections() {
        return this.mMigrateIdleConnections;
    }

    public Boolean getRetryPreHandshakeErrorsOnAlternateNetwork() {
        return this.mRetryPreHandshakeErrorsOnAlternateNetwork;
    }
}
