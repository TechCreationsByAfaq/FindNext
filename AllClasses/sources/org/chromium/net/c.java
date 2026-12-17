package org.chromium.net;

import f5.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.chromium.net.CronetEngine;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c extends ICronetEngineBuilder {

    /* renamed from: d, reason: collision with root package name */
    public static final Set f14857d = null;

    /* renamed from: a, reason: collision with root package name */
    public JSONObject f14858a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f14859b;

    /* renamed from: c, reason: collision with root package name */
    public final ICronetEngineBuilder f14860c;

    static {
        f14857d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new Integer[]{1, 2, 3})));
    }

    public c(ICronetEngineBuilder r22) {
        this.f14859b = new ArrayList();
        this.f14860c = r22;
    }

    public static JSONObject a(JSONObject r32, String r42) {
        JSONObject r02 = r32.optJSONObject(r42);
        if (r02 != null) goto L10;
        r02 = new JSONObject();
        r32.put(r42, r02);     // Catch: JSONException -> L7
    L7:
        e = move-exception;
        throw new IllegalArgumentException(f.s("Failed adding a default object for key [", r42, "]"), e);
    L10:
        return r02;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder addPublicKeyPins(String r22, Set r32, boolean r42, Date r52) {
        this.f14860c.addPublicKeyPins(r22, r32, r42, r52);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder addQuicHint(String r22, int r32, int r42) {
        this.f14860c.addQuicHint(r22, r32, r42);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ExperimentalCronetEngine build() {
        JSONObject r02 = this.f14858a;
        ArrayList r12 = this.f14859b;
        ICronetEngineBuilder r22 = this.f14860c;
        if (r02 != null) goto L9;
        if (r12.isEmpty() == false) goto L9;
        return r22.build();
    L9:
        if (this.f14858a != null) goto L11;
        this.f14858a = new JSONObject();
    L11:
        Iterator r03 = r12.iterator();
    L13:
        if (r03.hasNext() == false) goto L20;
        b r13 = (b) r03.next();
        r13.a(this.f14858a);     // Catch: JSONException -> L17
    L17:
        e = move-exception;
        throw new IllegalStateException("Unable to apply JSON patch!", e);
    L20:
        r22.setExperimentalOptions(this.f14858a.toString());
        return r22.build();
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enableBrotli(boolean r22) {
        this.f14860c.enableBrotli(r22);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enableHttp2(boolean r22) {
        this.f14860c.enableHttp2(r22);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enableHttpCache(int r22, long r32) {
        this.f14860c.enableHttpCache(r22, r32);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enableNetworkQualityEstimator(boolean r22) {
        this.f14860c.enableNetworkQualityEstimator(r22);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean r22) {
        this.f14860c.enablePublicKeyPinningBypassForLocalTrustAnchors(r22);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enableQuic(boolean r22) {
        this.f14860c.enableQuic(r22);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enableSdch(boolean r22) {
        this.f14860c.enableSdch(r22);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final String getDefaultUserAgent() {
        return this.f14860c.getDefaultUserAgent();
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final Set getSupportedConfigOptions() {
        return f14857d;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder setConnectionMigrationOptions(ConnectionMigrationOptions r42) {
        ICronetEngineBuilder r02 = this.f14860c;
        if (r02.getSupportedConfigOptions().contains(1) == false) goto L6;
        r02.setConnectionMigrationOptions(r42);
        return this;
    L6:
        this.f14859b.add(new b(r42, 1));
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder setDnsOptions(DnsOptions r42) {
        ICronetEngineBuilder r02 = this.f14860c;
        if (r02.getSupportedConfigOptions().contains(2) == false) goto L6;
        r02.setDnsOptions(r42);
        return this;
    L6:
        this.f14859b.add(new b(r42, 0));
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder setExperimentalOptions(String r32) {
        if (r32 != null) goto L4;
    L11:
        this.f14858a = null;
    L12:
        return this;
    L4:
        if (r32.isEmpty() == true) goto L11;
        this.f14858a = new JSONObject(r32);
    L8:
        e = move-exception;
        throw new IllegalArgumentException("Experimental options parsing failed", e);
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder setLibraryLoader(CronetEngine.Builder.LibraryLoader r22) {
        this.f14860c.setLibraryLoader(r22);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder setQuicOptions(QuicOptions r42) {
        ICronetEngineBuilder r02 = this.f14860c;
        if (r02.getSupportedConfigOptions().contains(3) == false) goto L6;
        r02.setQuicOptions(r42);
        return this;
    L6:
        this.f14859b.add(new b(r42, 2));
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder setStoragePath(String r22) {
        this.f14860c.setStoragePath(r22);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder setThreadPriority(int r22) {
        this.f14860c.setThreadPriority(r22);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder setUserAgent(String r22) {
        this.f14860c.setUserAgent(r22);
        return this;
    }
}
