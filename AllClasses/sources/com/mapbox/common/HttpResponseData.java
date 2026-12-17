package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public class HttpResponseData implements Serializable {
    private final int code;
    private final byte[] data;
    private final HashMap<String, String> headers;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public HttpResponseData(HashMap<String, String> r12, int r22, byte[] r32) {
        this.headers = r12;
        this.code = r22;
        this.data = r32;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L20;
        HttpResponseData r53 = (HttpResponseData) r52;
        if (Objects.equals(this.headers, r53.headers) == true) goto L14;
        return false;
    L14:
        if (this.code == r53.code) goto L17;
        return false;
    L17:
        if (Objects.equals(this.data, r53.data) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public int getCode() {
        return this.code;
    }

    public byte[] getData() {
        return this.data;
    }

    public HashMap<String, String> getHeaders() {
        return this.headers;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.headers, Integer.valueOf(this.code), this.data});
    }

    public String toString() {
        return "[headers: " + RecordUtils.fieldToString(this.headers) + ", code: " + RecordUtils.fieldToString(Integer.valueOf(this.code)) + ", data: " + RecordUtils.fieldToString(this.data) + "]";
    }
}
