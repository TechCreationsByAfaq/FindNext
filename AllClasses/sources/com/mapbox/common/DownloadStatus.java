package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class DownloadStatus implements Serializable {
    private long downloadId;
    private DownloadOptions downloadOptions;
    private TransferError error;
    private Expected<HttpRequestError, HttpResponseData> httpResult;
    private long receivedBytes;
    private TransferState state;
    private Long totalBytes;
    private long transferredBytes;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public DownloadStatus(long r12, TransferState r32, TransferError r42, Long r52, long r6, long r8, DownloadOptions r10, Expected<HttpRequestError, HttpResponseData> r11) {
        this.downloadId = r12;
        this.state = r32;
        this.error = r42;
        this.totalBytes = r52;
        this.receivedBytes = r6;
        this.transferredBytes = r8;
        this.downloadOptions = r10;
        this.httpResult = r11;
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
        DownloadStatus r72 = (DownloadStatus) r7;
        if (this.downloadId == r72.downloadId) goto L14;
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
        if (this.receivedBytes == r72.receivedBytes) goto L26;
        return false;
    L26:
        if (this.transferredBytes == r72.transferredBytes) goto L29;
        return false;
    L29:
        if (Objects.equals(this.downloadOptions, r72.downloadOptions) == true) goto L32;
        return false;
    L32:
        if (Objects.equals(this.httpResult, r72.httpResult) == true) goto L34;
        return false;
    L34:
        return true;
    }

    public long getDownloadId() {
        return this.downloadId;
    }

    public DownloadOptions getDownloadOptions() {
        return this.downloadOptions;
    }

    public TransferError getError() {
        return this.error;
    }

    public Expected<HttpRequestError, HttpResponseData> getHttpResult() {
        return this.httpResult;
    }

    public long getReceivedBytes() {
        return this.receivedBytes;
    }

    public TransferState getState() {
        return this.state;
    }

    public Long getTotalBytes() {
        return this.totalBytes;
    }

    public long getTransferredBytes() {
        return this.transferredBytes;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.downloadId), this.state, this.error, this.totalBytes, Long.valueOf(this.receivedBytes), Long.valueOf(this.transferredBytes), this.downloadOptions, this.httpResult});
    }

    public void setDownloadId(long r12) {
        this.downloadId = r12;
    }

    public void setDownloadOptions(DownloadOptions r12) {
        this.downloadOptions = r12;
    }

    public void setError(TransferError r12) {
        this.error = r12;
    }

    public void setHttpResult(Expected<HttpRequestError, HttpResponseData> r12) {
        this.httpResult = r12;
    }

    public void setReceivedBytes(long r12) {
        this.receivedBytes = r12;
    }

    public void setState(TransferState r12) {
        this.state = r12;
    }

    public void setTotalBytes(Long r12) {
        this.totalBytes = r12;
    }

    public void setTransferredBytes(long r12) {
        this.transferredBytes = r12;
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[downloadId: ");
        r.y(this.downloadId, r02, ", state: ");
        r02.append(RecordUtils.fieldToString(this.state));
        r02.append(", error: ");
        r02.append(RecordUtils.fieldToString(this.error));
        r02.append(", totalBytes: ");
        r02.append(RecordUtils.fieldToString(this.totalBytes));
        r02.append(", receivedBytes: ");
        r.y(this.receivedBytes, r02, ", transferredBytes: ");
        r.y(this.transferredBytes, r02, ", downloadOptions: ");
        r02.append(RecordUtils.fieldToString(this.downloadOptions));
        r02.append(", httpResult: ");
        r02.append(RecordUtils.fieldToString(this.httpResult));
        r02.append("]");
        return r02.toString();
    }

    public DownloadStatus(TransferError r12, Long r22, DownloadOptions r32, Expected<HttpRequestError, HttpResponseData> r42) {
        this.error = r12;
        this.totalBytes = r22;
        this.downloadOptions = r32;
        this.httpResult = r42;
        this.downloadId = 0;
        this.state = TransferState.PENDING;
        this.receivedBytes = 0;
        this.transferredBytes = 0;
    }
}
