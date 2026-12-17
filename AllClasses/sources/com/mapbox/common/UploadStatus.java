package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class UploadStatus implements Serializable {
    private TransferError error;
    private Expected<HttpRequestError, HttpResponseData> httpResult;
    private long sentBytes;
    private TransferState state;
    private Long totalBytes;
    private long totalSentBytes;
    private long uploadId;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public UploadStatus(long r12, TransferState r32, TransferError r42, Long r52, long r6, long r8, Expected<HttpRequestError, HttpResponseData> r10) {
        this.uploadId = r12;
        this.state = r32;
        this.error = r42;
        this.totalBytes = r52;
        this.sentBytes = r6;
        this.totalSentBytes = r8;
        this.httpResult = r10;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L32:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L32;
        UploadStatus r72 = (UploadStatus) r7;
        if (this.uploadId == r72.uploadId) goto L14;
        return false;
    L14:
        if (Objects.equals(this.state, r72.state) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.error, r72.error) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.totalBytes, r72.totalBytes) == true) goto L23;
        return false;
    L23:
        if (this.sentBytes == r72.sentBytes) goto L26;
        return false;
    L26:
        if (this.totalSentBytes == r72.totalSentBytes) goto L29;
        return false;
    L29:
        if (Objects.equals(this.httpResult, r72.httpResult) == true) goto L31;
        return false;
    L31:
        return true;
    }

    public TransferError getError() {
        return this.error;
    }

    public Expected<HttpRequestError, HttpResponseData> getHttpResult() {
        return this.httpResult;
    }

    public long getSentBytes() {
        return this.sentBytes;
    }

    public TransferState getState() {
        return this.state;
    }

    public Long getTotalBytes() {
        return this.totalBytes;
    }

    public long getTotalSentBytes() {
        return this.totalSentBytes;
    }

    public long getUploadId() {
        return this.uploadId;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.uploadId), this.state, this.error, this.totalBytes, Long.valueOf(this.sentBytes), Long.valueOf(this.totalSentBytes), this.httpResult});
    }

    public void setError(TransferError r12) {
        this.error = r12;
    }

    public void setHttpResult(Expected<HttpRequestError, HttpResponseData> r12) {
        this.httpResult = r12;
    }

    public void setSentBytes(long r12) {
        this.sentBytes = r12;
    }

    public void setState(TransferState r12) {
        this.state = r12;
    }

    public void setTotalBytes(Long r12) {
        this.totalBytes = r12;
    }

    public void setTotalSentBytes(long r12) {
        this.totalSentBytes = r12;
    }

    public void setUploadId(long r12) {
        this.uploadId = r12;
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[uploadId: ");
        r.y(this.uploadId, r02, ", state: ");
        r02.append(RecordUtils.fieldToString(this.state));
        r02.append(", error: ");
        r02.append(RecordUtils.fieldToString(this.error));
        r02.append(", totalBytes: ");
        r02.append(RecordUtils.fieldToString(this.totalBytes));
        r02.append(", sentBytes: ");
        r.y(this.sentBytes, r02, ", totalSentBytes: ");
        r.y(this.totalSentBytes, r02, ", httpResult: ");
        r02.append(RecordUtils.fieldToString(this.httpResult));
        r02.append("]");
        return r02.toString();
    }

    public UploadStatus(TransferError r12, Long r22, Expected<HttpRequestError, HttpResponseData> r32) {
        this.error = r12;
        this.totalBytes = r22;
        this.httpResult = r32;
        this.uploadId = 0;
        this.state = TransferState.PENDING;
        this.sentBytes = 0;
        this.totalSentBytes = 0;
    }
}
