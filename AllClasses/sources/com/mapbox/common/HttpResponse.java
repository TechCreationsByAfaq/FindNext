package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class HttpResponse implements Serializable {
    private final HttpRequest request;
    private final long requestId;
    private final Expected<HttpRequestError, HttpResponseData> result;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public HttpResponse(long r12, HttpRequest r32, Expected<HttpRequestError, HttpResponseData> r42) {
        this.requestId = r12;
        this.request = r32;
        this.result = r42;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L20:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L20;
        HttpResponse r72 = (HttpResponse) r7;
        if (this.requestId == r72.requestId) goto L14;
        return false;
    L14:
        if (Objects.equals(this.request, r72.request) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.result, r72.result) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public HttpRequest getRequest() {
        return this.request;
    }

    public long getRequestId() {
        return this.requestId;
    }

    public Expected<HttpRequestError, HttpResponseData> getResult() {
        return this.result;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.requestId), this.request, this.result});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[requestId: ");
        r.y(this.requestId, r02, ", request: ");
        r02.append(RecordUtils.fieldToString(this.request));
        r02.append(", result: ");
        r02.append(RecordUtils.fieldToString(this.result));
        r02.append("]");
        return r02.toString();
    }
}
