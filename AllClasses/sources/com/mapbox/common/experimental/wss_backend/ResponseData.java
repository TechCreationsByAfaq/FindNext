package com.mapbox.common.experimental.wss_backend;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;
import com.mapbox.common.ReadStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public class ResponseData implements Serializable {
    private final int code;
    private final ReadStream dataStream;
    private final HashMap<String, String> headers;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public ResponseData(HashMap<String, String> r12, int r22, ReadStream r32) {
        this.headers = r12;
        this.code = r22;
        this.dataStream = r32;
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
        ResponseData r53 = (ResponseData) r52;
        if (Objects.equals(this.headers, r53.headers) == true) goto L14;
        return false;
    L14:
        if (this.code == r53.code) goto L17;
        return false;
    L17:
        if (Objects.equals(this.dataStream, r53.dataStream) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public int getCode() {
        return this.code;
    }

    public ReadStream getDataStream() {
        return this.dataStream;
    }

    public HashMap<String, String> getHeaders() {
        return this.headers;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.headers, Integer.valueOf(this.code), this.dataStream});
    }

    public String toString() {
        return "[headers: " + RecordUtils.fieldToString(this.headers) + ", code: " + RecordUtils.fieldToString(Integer.valueOf(this.code)) + ", dataStream: " + RecordUtils.fieldToString(this.dataStream) + "]";
    }
}
