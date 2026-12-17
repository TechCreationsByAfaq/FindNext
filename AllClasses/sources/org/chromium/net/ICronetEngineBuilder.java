package org.chromium.net;

import java.util.Collections;
import java.util.Date;
import java.util.Set;
import org.chromium.net.CronetEngine;

/* loaded from: classes.dex */
public abstract class ICronetEngineBuilder {
    public static final int CONNECTION_MIGRATION_OPTIONS = 1;
    public static final int DNS_OPTIONS = 2;
    public static final int QUIC_OPTIONS = 3;

    public ICronetEngineBuilder() {
    }

    public abstract ICronetEngineBuilder addPublicKeyPins(String r12, Set<byte[]> r22, boolean r32, Date r42);

    public abstract ICronetEngineBuilder addQuicHint(String r12, int r22, int r32);

    public abstract ExperimentalCronetEngine build();

    public ICronetEngineBuilder enableBrotli(boolean r12) {
        return this;
    }

    public abstract ICronetEngineBuilder enableHttp2(boolean r12);

    public abstract ICronetEngineBuilder enableHttpCache(int r12, long r22);

    public ICronetEngineBuilder enableNetworkQualityEstimator(boolean r12) {
        return this;
    }

    public abstract ICronetEngineBuilder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean r12);

    public abstract ICronetEngineBuilder enableQuic(boolean r12);

    public abstract ICronetEngineBuilder enableSdch(boolean r12);

    public abstract String getDefaultUserAgent();

    public Set<Integer> getSupportedConfigOptions() {
        return Collections.emptySet();
    }

    public ICronetEngineBuilder setConnectionMigrationOptions(ConnectionMigrationOptions r12) {
        return this;
    }

    public ICronetEngineBuilder setDnsOptions(DnsOptions r12) {
        return this;
    }

    public abstract ICronetEngineBuilder setExperimentalOptions(String r12);

    public abstract ICronetEngineBuilder setLibraryLoader(CronetEngine.Builder.LibraryLoader r12);

    public ICronetEngineBuilder setQuicOptions(QuicOptions r12) {
        return this;
    }

    public abstract ICronetEngineBuilder setStoragePath(String r12);

    public ICronetEngineBuilder setThreadPriority(int r12) {
        return this;
    }

    public abstract ICronetEngineBuilder setUserAgent(String r12);
}
