package com.mapbox.common.experimental.wss_backend;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;
import com.mapbox.common.NetworkRestriction;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public class Request implements Serializable {
    private final int flags;
    private HashMap<String, String> headers;
    private final NetworkRestriction networkRestriction;
    private final long timeout;
    private final String url;

    /* renamed from: com.mapbox.common.experimental.wss_backend.Request$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private int flags;
        private HashMap<String, String> headers;
        private NetworkRestriction networkRestriction;
        private long timeout;
        private String url;

        public Builder() {
            this.timeout = 0;
            this.networkRestriction = NetworkRestriction.NONE;
            this.flags = 0;
        }

        public Request build() {
            if (this.url == null) goto L15;
            if (this.headers == null) goto L13;
            if (this.networkRestriction == null) goto L11;
            return new Request(this.url, this.headers, this.timeout, this.networkRestriction, this.flags, null);
        L11:
            throw new NullPointerException("networkRestriction shouldn't be null");
        L13:
            throw new NullPointerException("headers shouldn't be null");
        L15:
            throw new NullPointerException("url shouldn't be null");
        }

        public Builder flags(int r12) {
            this.flags = r12;
            return this;
        }

        public Builder headers(HashMap<String, String> r12) {
            this.headers = r12;
            return this;
        }

        public Builder networkRestriction(NetworkRestriction r12) {
            this.networkRestriction = r12;
            return this;
        }

        public Builder timeout(long r12) {
            this.timeout = r12;
            return this;
        }

        public Builder url(String r12) {
            this.url = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public /* synthetic */ Request(String r12, HashMap r22, long r32, NetworkRestriction r52, int r6, AnonymousClass1 r7) {
        this(r12, r22, r32, r52, r6);
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L26:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L26;
        Request r72 = (Request) r7;
        if (Objects.equals(this.url, r72.url) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.headers, r72.headers) == true) goto L17;
        return false;
    L17:
        if (this.timeout == r72.timeout) goto L20;
        return false;
    L20:
        if (Objects.equals(this.networkRestriction, r72.networkRestriction) == true) goto L23;
        return false;
    L23:
        if (this.flags == r72.flags) goto L25;
        return false;
    L25:
        return true;
    }

    public int getFlags() {
        return this.flags;
    }

    public HashMap<String, String> getHeaders() {
        return this.headers;
    }

    public NetworkRestriction getNetworkRestriction() {
        return this.networkRestriction;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.url, this.headers, Long.valueOf(this.timeout), this.networkRestriction, Integer.valueOf(this.flags)});
    }

    public void setHeaders(HashMap<String, String> r12) {
        this.headers = r12;
    }

    public Builder toBuilder() {
        return new Builder().url(this.url).headers(this.headers).timeout(this.timeout).networkRestriction(this.networkRestriction).flags(this.flags);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[url: ");
        r.z(this.url, r02, ", headers: ");
        r02.append(RecordUtils.fieldToString(this.headers));
        r02.append(", timeout: ");
        r.y(this.timeout, r02, ", networkRestriction: ");
        r02.append(RecordUtils.fieldToString(this.networkRestriction));
        r02.append(", flags: ");
        r02.append(RecordUtils.fieldToString(Integer.valueOf(this.flags)));
        r02.append("]");
        return r02.toString();
    }

    private Request(String r12, HashMap<String, String> r22, long r32, NetworkRestriction r52, int r6) {
        this.url = r12;
        this.headers = r22;
        this.timeout = r32;
        this.networkRestriction = r52;
        this.flags = r6;
    }

    private Request(String r12, HashMap<String, String> r22) {
        this.url = r12;
        this.headers = r22;
        this.timeout = 0;
        this.networkRestriction = NetworkRestriction.NONE;
        this.flags = 0;
    }
}
