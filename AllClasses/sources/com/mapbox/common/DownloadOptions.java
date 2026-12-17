package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class DownloadOptions implements Serializable {
    private final String localPath;
    private final int memoryThreshold;
    private HttpRequest request;
    private boolean resume;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public DownloadOptions(HttpRequest r12, String r22, boolean r32, int r42) {
        this.request = r12;
        this.localPath = r22;
        this.resume = r32;
        this.memoryThreshold = r42;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L23:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L23;
        DownloadOptions r53 = (DownloadOptions) r52;
        if (Objects.equals(this.request, r53.request) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.localPath, r53.localPath) == true) goto L17;
        return false;
    L17:
        if (this.resume == r53.resume) goto L20;
        return false;
    L20:
        if (this.memoryThreshold == r53.memoryThreshold) goto L22;
        return false;
    L22:
        return true;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public int getMemoryThreshold() {
        return this.memoryThreshold;
    }

    public HttpRequest getRequest() {
        return this.request;
    }

    public boolean getResume() {
        return this.resume;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.request, this.localPath, Boolean.valueOf(this.resume), Integer.valueOf(this.memoryThreshold)});
    }

    public void setRequest(HttpRequest r12) {
        this.request = r12;
    }

    public void setResume(boolean r12) {
        this.resume = r12;
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[request: ");
        r02.append(RecordUtils.fieldToString(this.request));
        r02.append(", localPath: ");
        r.z(this.localPath, r02, ", resume: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.resume)));
        r02.append(", memoryThreshold: ");
        r02.append(RecordUtils.fieldToString(Integer.valueOf(this.memoryThreshold)));
        r02.append("]");
        return r02.toString();
    }

    public DownloadOptions(HttpRequest r12, String r22) {
        this.request = r12;
        this.localPath = r22;
        this.resume = false;
        this.memoryThreshold = 0;
    }
}
