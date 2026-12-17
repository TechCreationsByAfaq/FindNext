package org.chromium.net;

import java.util.Iterator;
import java.util.Set;
import org.chromium.net.DnsOptions;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14855a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14856b;

    public /* synthetic */ b(Object r12, int r22) {
        this.f14855a = r22;
        this.f14856b = r12;
    }

    public final void a(JSONObject r6) {
        switch(this.f14855a) {
            case 0: goto L125;
            case 1: goto L84;
            default: goto L4;
        };
    L4:
        JSONObject r62 = c.a(r6, "QUIC");
        QuicOptions r02 = (QuicOptions) this.f14856b;
        if (r02.getQuicHostAllowlist().isEmpty() == true) goto L13;
        Set<String> r12 = r02.getQuicHostAllowlist();
        StringBuilder r32 = new StringBuilder();
        Iterator<T> r13 = r12.iterator();
        if (r13.hasNext() == false) goto L11;
    L8:
        r32.append((CharSequence) r13.next());
        if (r13.hasNext() == false) goto L11;
        r32.append(",");
    L11:
        r62.put("host_whitelist", r32.toString());
    L13:
        if (r02.getEnabledQuicVersions().isEmpty() == true) goto L21;
        Set<String> r14 = r02.getEnabledQuicVersions();
        StringBuilder r33 = new StringBuilder();
        Iterator<T> r15 = r14.iterator();
        if (r15.hasNext() == false) goto L19;
    L16:
        r33.append((CharSequence) r15.next());
        if (r15.hasNext() == false) goto L19;
        r33.append(",");
    L19:
        r62.put("quic_version", r33.toString());
    L21:
        if (r02.getConnectionOptions().isEmpty() == true) goto L29;
        Set<String> r16 = r02.getConnectionOptions();
        StringBuilder r34 = new StringBuilder();
        Iterator<T> r17 = r16.iterator();
        if (r17.hasNext() == false) goto L27;
    L24:
        r34.append((CharSequence) r17.next());
        if (r17.hasNext() == false) goto L27;
        r34.append(",");
    L27:
        r62.put("connection_options", r34.toString());
    L29:
        if (r02.getClientConnectionOptions().isEmpty() == true) goto L37;
        Set<String> r18 = r02.getClientConnectionOptions();
        StringBuilder r35 = new StringBuilder();
        Iterator<T> r19 = r18.iterator();
        if (r19.hasNext() == false) goto L35;
    L32:
        r35.append((CharSequence) r19.next());
        if (r19.hasNext() == false) goto L35;
        r35.append(",");
    L35:
        r62.put("client_connection_options", r35.toString());
    L37:
        if (r02.getExtraQuicheFlags().isEmpty() == true) goto L45;
        Set<String> r110 = r02.getExtraQuicheFlags();
        StringBuilder r36 = new StringBuilder();
        Iterator<T> r111 = r110.iterator();
        if (r111.hasNext() == false) goto L43;
    L40:
        r36.append((CharSequence) r111.next());
        if (r111.hasNext() == false) goto L43;
        r36.append(",");
    L43:
        r62.put("set_quic_flags", r36.toString());
    L45:
        if (r02.getInMemoryServerConfigsCacheSize() == null) goto L48;
        r62.put("max_server_configs_stored_in_properties", r02.getInMemoryServerConfigsCacheSize());
    L48:
        if (r02.getHandshakeUserAgent() == null) goto L51;
        r62.put("user_agent_id", r02.getHandshakeUserAgent());
    L51:
        if (r02.getRetryWithoutAltSvcOnQuicErrors() == null) goto L54;
        r62.put("retry_without_alt_svc_on_quic_errors", r02.getRetryWithoutAltSvcOnQuicErrors());
    L54:
        if (r02.getEnableTlsZeroRtt() == null) goto L57;
        r62.put("disable_tls_zero_rtt", !r02.getEnableTlsZeroRtt().booleanValue());
    L57:
        if (r02.getPreCryptoHandshakeIdleTimeoutSeconds() == null) goto L60;
        r62.put("max_idle_time_before_crypto_handshake_seconds", r02.getPreCryptoHandshakeIdleTimeoutSeconds());
    L60:
        if (r02.getCryptoHandshakeTimeoutSeconds() == null) goto L63;
        r62.put("max_time_before_crypto_handshake_seconds", r02.getCryptoHandshakeTimeoutSeconds());
    L63:
        if (r02.getIdleConnectionTimeoutSeconds() == null) goto L66;
        r62.put("idle_connection_timeout_seconds", r02.getIdleConnectionTimeoutSeconds());
    L66:
        if (r02.getRetransmittableOnWireTimeoutMillis() == null) goto L69;
        r62.put("retransmittable_on_wire_timeout_milliseconds", r02.getRetransmittableOnWireTimeoutMillis());
    L69:
        if (r02.getCloseSessionsOnIpChange() == null) goto L72;
        r62.put("close_sessions_on_ip_change", r02.getCloseSessionsOnIpChange());
    L72:
        if (r02.getGoawaySessionsOnIpChange() == null) goto L75;
        r62.put("goaway_sessions_on_ip_change", r02.getGoawaySessionsOnIpChange());
    L75:
        if (r02.getInitialBrokenServicePeriodSeconds() == null) goto L78;
        r62.put("initial_delay_for_broken_alternative_service_seconds", r02.getInitialBrokenServicePeriodSeconds());
    L78:
        if (r02.getIncreaseBrokenServicePeriodExponentially() == null) goto L81;
        r62.put("exponential_backoff_on_initial_delay", r02.getIncreaseBrokenServicePeriodExponentially());
    L81:
        if (r02.getDelayJobsWithAvailableSpdySession() == null) goto L160;
        r62.put("delay_main_job_with_available_spdy_session", r02.getDelayJobsWithAvailableSpdySession());
        return;
    L160:
        return;
    L84:
        JSONObject r63 = c.a(r6, "QUIC");
        ConnectionMigrationOptions r03 = (ConnectionMigrationOptions) this.f14856b;
        if (r03.getEnableDefaultNetworkMigration() == null) goto L88;
        r63.put("migrate_sessions_on_network_change_v2", r03.getEnableDefaultNetworkMigration());
    L88:
        if (r03.getAllowServerMigration() == null) goto L91;
        r63.put("allow_server_migration", r03.getAllowServerMigration());
    L91:
        if (r03.getMigrateIdleConnections() == null) goto L94;
        r63.put("migrate_idle_sessions", r03.getMigrateIdleConnections());
    L94:
        if (r03.getIdleMigrationPeriodSeconds() == null) goto L97;
        r63.put("idle_session_migration_period_seconds", r03.getIdleMigrationPeriodSeconds());
    L97:
        if (r03.getRetryPreHandshakeErrorsOnAlternateNetwork() == null) goto L100;
        r63.put("retry_on_alternate_network_before_handshake", r03.getRetryPreHandshakeErrorsOnAlternateNetwork());
    L100:
        if (r03.getMaxTimeOnNonDefaultNetworkSeconds() == null) goto L103;
        r63.put("max_time_on_non_default_network_seconds", r03.getMaxTimeOnNonDefaultNetworkSeconds());
    L103:
        if (r03.getMaxPathDegradingEagerMigrationsCount() == null) goto L106;
        r63.put("max_migrations_to_non_default_network_on_path_degrading", r03.getMaxPathDegradingEagerMigrationsCount());
    L106:
        if (r03.getMaxWriteErrorEagerMigrationsCount() == null) goto L109;
        r63.put("max_migrations_to_non_default_network_on_write_error", r03.getMaxWriteErrorEagerMigrationsCount());
    L109:
        if (r03.getEnablePathDegradationMigration() == null) goto L161;
        boolean r112 = r03.getEnablePathDegradationMigration().booleanValue();
        if (r03.getAllowNonDefaultNetworkUsage() == null) goto L123;
        boolean r04 = r03.getAllowNonDefaultNetworkUsage().booleanValue();
        if (r112 == true) goto L119;
        if (r04 == false) goto L119;
        throw new IllegalArgumentException("Unable to turn on non-default network usage without path degradation migration!");
    L119:
        if (r112 == false) goto L122;
        if (r04 == false) goto L122;
        r63.put("migrate_sessions_early_v2", true);
        return;
    L122:
        r63.put("migrate_sessions_early_v2", false);
    L123:
        r63.put("allow_port_migration", r112);
        return;
    L161:
        return;
    L125:
        JSONObject r05 = c.a(r6, "AsyncDNS");
        DnsOptions r113 = (DnsOptions) this.f14856b;
        if (r113.getUseBuiltInDnsResolver() == null) goto L128;
        r05.put("enable", r113.getUseBuiltInDnsResolver());
    L128:
        JSONObject r06 = c.a(r6, "StaleDNS");
        if (r113.getEnableStaleDns() == null) goto L132;
        r06.put("enable", r113.getEnableStaleDns());
    L132:
        if (r113.getPersistHostCache() == null) goto L135;
        r06.put("persist_to_disk", r113.getPersistHostCache());
    L135:
        if (r113.getPersistHostCachePeriodMillis() == null) goto L138;
        r06.put("persist_delay_ms", r113.getPersistHostCachePeriodMillis());
    L138:
        if (r113.getStaleDnsOptions() == null) goto L151;
        DnsOptions.StaleDnsOptions r22 = r113.getStaleDnsOptions();
        if (r22.getAllowCrossNetworkUsage() == null) goto L143;
        r06.put("allow_other_network", r22.getAllowCrossNetworkUsage());
    L143:
        if (r22.getFreshLookupTimeoutMillis() == null) goto L146;
        r06.put("delay_ms", r22.getFreshLookupTimeoutMillis());
    L146:
        if (r22.getUseStaleOnNameNotResolved() == null) goto L149;
        r06.put("use_stale_on_name_not_resolved", r22.getUseStaleOnNameNotResolved());
    L149:
        if (r22.getMaxExpiredDelayMillis() == null) goto L151;
        r06.put("max_expired_time_ms", r22.getMaxExpiredDelayMillis());
    L151:
        JSONObject r64 = c.a(r6, "QUIC");
        if (r113.getPreestablishConnectionsToStaleDnsResults() == null) goto L163;
        r64.put("race_stale_dns_on_connection", r113.getPreestablishConnectionsToStaleDnsResults());
        return;
    }
}
