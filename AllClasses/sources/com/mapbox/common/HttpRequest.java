package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public class HttpRequest implements Serializable {
    private final byte[] body;
    private final int flags;
    private HashMap<String, String> headers;
    private HttpMethod method;
    private final NetworkRestriction networkRestriction;
    private final SdkInformation sdkInformation;
    private final long timeout;
    private final String url;

    /* renamed from: com.mapbox.common.HttpRequest$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private byte[] body;
        private int flags;
        private HashMap<String, String> headers;
        private HttpMethod method;
        private NetworkRestriction networkRestriction;
        private SdkInformation sdkInformation;
        private long timeout;
        private String url;

        public Builder() {
            this.method = HttpMethod.GET;
            this.timeout = 0;
            this.networkRestriction = NetworkRestriction.NONE;
            this.flags = 0;
        }

        public Builder body(byte[] r12) {
            this.body = r12;
            return this;
        }

        public HttpRequest build() {
            if (this.method == null) goto L23;
            if (this.url == null) goto L21;
            if (this.headers == null) goto L19;
            if (this.networkRestriction == null) goto L17;
            if (this.sdkInformation == null) goto L15;
            return new HttpRequest(this.method, this.url, this.headers, this.timeout, this.networkRestriction, this.sdkInformation, this.body, this.flags, null);
        L15:
            throw new NullPointerException("sdkInformation shouldn't be null");
        L17:
            throw new NullPointerException("networkRestriction shouldn't be null");
        L19:
            throw new NullPointerException("headers shouldn't be null");
        L21:
            throw new NullPointerException("url shouldn't be null");
        L23:
            throw new NullPointerException("method shouldn't be null");
        }

        public Builder flags(int r12) {
            this.flags = r12;
            return this;
        }

        public Builder headers(HashMap<String, String> r12) {
            this.headers = r12;
            return this;
        }

        public Builder method(HttpMethod r12) {
            this.method = r12;
            return this;
        }

        public Builder networkRestriction(NetworkRestriction r12) {
            this.networkRestriction = r12;
            return this;
        }

        public Builder sdkInformation(SdkInformation r12) {
            this.sdkInformation = r12;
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

    public /* synthetic */ HttpRequest(HttpMethod r12, String r22, HashMap r32, long r42, NetworkRestriction r6, SdkInformation r7, byte[] r8, int r9, AnonymousClass1 r10) {
        this(r12, r22, r32, r42, r6, r7, r8, r9);
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L35:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L35;
        HttpRequest r72 = (HttpRequest) r7;
        if (Objects.equals(this.method, r72.method) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.url, r72.url) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.headers, r72.headers) == true) goto L20;
        return false;
    L20:
        if (this.timeout == r72.timeout) goto L23;
        return false;
    L23:
        if (Objects.equals(this.networkRestriction, r72.networkRestriction) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.sdkInformation, r72.sdkInformation) == true) goto L29;
        return false;
    L29:
        if (Objects.equals(this.body, r72.body) == true) goto L32;
        return false;
    L32:
        if (this.flags == r72.flags) goto L34;
        return false;
    L34:
        return true;
    }

    public byte[] getBody() {
        return this.body;
    }

    public int getFlags() {
        return this.flags;
    }

    public HashMap<String, String> getHeaders() {
        return this.headers;
    }

    public HttpMethod getMethod() {
        return this.method;
    }

    public NetworkRestriction getNetworkRestriction() {
        return this.networkRestriction;
    }

    public SdkInformation getSdkInformation() {
        return this.sdkInformation;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.method, this.url, this.headers, Long.valueOf(this.timeout), this.networkRestriction, this.sdkInformation, this.body, Integer.valueOf(this.flags)});
    }

    public void setHeaders(HashMap<String, String> r12) {
        this.headers = r12;
    }

    public void setMethod(HttpMethod r12) {
        this.method = r12;
    }

    public Builder toBuilder() {
        return new Builder().method(this.method).url(this.url).headers(this.headers).timeout(this.timeout).networkRestriction(this.networkRestriction).sdkInformation(this.sdkInformation).body(this.body).flags(this.flags);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[method: ");
        r02.append(RecordUtils.fieldToString(this.method));
        r02.append(", url: ");
        r.z(this.url, r02, ", headers: ");
        r02.append(RecordUtils.fieldToString(this.headers));
        r02.append(", timeout: ");
        r.y(this.timeout, r02, ", networkRestriction: ");
        r02.append(RecordUtils.fieldToString(this.networkRestriction));
        r02.append(", sdkInformation: ");
        r02.append(RecordUtils.fieldToString(this.sdkInformation));
        r02.append(", body: ");
        r02.append(RecordUtils.fieldToString(this.body));
        r02.append(", flags: ");
        r02.append(RecordUtils.fieldToString(Integer.valueOf(this.flags)));
        r02.append("]");
        return r02.toString();
    }

    private HttpRequest(HttpMethod r12, String r22, HashMap<String, String> r32, long r42, NetworkRestriction r6, SdkInformation r7, byte[] r8, int r9) {
        this.method = r12;
        this.url = r22;
        this.headers = r32;
        this.timeout = r42;
        this.networkRestriction = r6;
        this.sdkInformation = r7;
        this.body = r8;
        this.flags = r9;
    }

    private HttpRequest(String r12, HashMap<String, String> r22, SdkInformation r32, byte[] r42) {
        this.url = r12;
        this.headers = r22;
        this.sdkInformation = r32;
        this.body = r42;
        this.method = HttpMethod.GET;
        this.timeout = 0;
        this.networkRestriction = NetworkRestriction.NONE;
        this.flags = 0;
    }
}
