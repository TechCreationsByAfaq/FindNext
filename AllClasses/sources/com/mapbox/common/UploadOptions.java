package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public class UploadOptions implements Serializable {
    private final String filePath;
    private HashMap<String, String> headers;
    private final String mediaType;
    private final String metadata;
    private final NetworkRestriction networkRestriction;
    private final SdkInformation sdkInformation;
    private final long timeout;
    private final String url;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public UploadOptions(String r12, String r22, HashMap<String, String> r32, String r42, String r52, NetworkRestriction r6, SdkInformation r7, long r8) {
        this.filePath = r12;
        this.url = r22;
        this.headers = r32;
        this.metadata = r42;
        this.mediaType = r52;
        this.networkRestriction = r6;
        this.sdkInformation = r7;
        this.timeout = r8;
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
        UploadOptions r72 = (UploadOptions) r7;
        if (Objects.equals(this.filePath, r72.filePath) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.url, r72.url) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.headers, r72.headers) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.metadata, r72.metadata) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.mediaType, r72.mediaType) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.networkRestriction, r72.networkRestriction) == true) goto L29;
        return false;
    L29:
        if (Objects.equals(this.sdkInformation, r72.sdkInformation) == true) goto L32;
        return false;
    L32:
        if (this.timeout == r72.timeout) goto L34;
        return false;
    L34:
        return true;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public HashMap<String, String> getHeaders() {
        return this.headers;
    }

    public String getMediaType() {
        return this.mediaType;
    }

    public String getMetadata() {
        return this.metadata;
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
        return Objects.hash(new Object[]{this.filePath, this.url, this.headers, this.metadata, this.mediaType, this.networkRestriction, this.sdkInformation, Long.valueOf(this.timeout)});
    }

    public void setHeaders(HashMap<String, String> r12) {
        this.headers = r12;
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[filePath: ");
        r.z(this.filePath, r02, ", url: ");
        r.z(this.url, r02, ", headers: ");
        r02.append(RecordUtils.fieldToString(this.headers));
        r02.append(", metadata: ");
        r.z(this.metadata, r02, ", mediaType: ");
        r.z(this.mediaType, r02, ", networkRestriction: ");
        r02.append(RecordUtils.fieldToString(this.networkRestriction));
        r02.append(", sdkInformation: ");
        r02.append(RecordUtils.fieldToString(this.sdkInformation));
        r02.append(", timeout: ");
        r02.append(RecordUtils.fieldToString(Long.valueOf(this.timeout)));
        r02.append("]");
        return r02.toString();
    }

    public UploadOptions(String r12, String r22, HashMap<String, String> r32, String r42, String r52, SdkInformation r6) {
        this.filePath = r12;
        this.url = r22;
        this.headers = r32;
        this.metadata = r42;
        this.mediaType = r52;
        this.sdkInformation = r6;
        this.networkRestriction = NetworkRestriction.NONE;
        this.timeout = 0;
    }
}
