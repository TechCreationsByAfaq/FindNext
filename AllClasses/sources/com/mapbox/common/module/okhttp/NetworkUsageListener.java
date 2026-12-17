package com.mapbox.common.module.okhttp;

import android.util.Log;
import com.mapbox.common.NetworkUsageMetricsMeter;
import com.mapbox.common.module.cronet.a;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public class NetworkUsageListener extends EventListener {
    public static NetworkUsageMetricCallback CALLBACK = null;
    public static final EventListener.Factory FACTORY = null;
    private static final String TAG = "CommonNetworkUsage";
    private long bytesRequest;
    private long bytesResponse;
    private boolean reported;

    public interface NetworkUsageMetricCallback {
        void onBytesTransferred(String r12, long r22, long r42);
    }

    static {
        FACTORY = new a(1);
    }

    private NetworkUsageListener() {
    }

    public static /* synthetic */ EventListener a(RealCall r02) {
        return lambda$static$0(r02);
    }

    private static /* synthetic */ EventListener lambda$static$0(Call r02) {
        return new NetworkUsageListener();
    }

    private void notifyCallback(Call r7) {
        if (this.reported == true) goto L14;
        String r72 = r7.e().f14322a.f14242h;
        NetworkUsageMetricCallback r02 = CALLBACK;
        if (r02 != null) goto L12;
    L10:
        notifyInternalMetrics(r72, (int) this.bytesRequest, (int) this.bytesResponse);
        this.reported = true;
        return;
    L12:
        r02.onBytesTransferred(r72, this.bytesRequest, this.bytesResponse);     // Catch: NullPointerException -> L8
    L8:
        e = move-exception;
        Log.w(TAG, "notifyCallback failed: ", e);
        goto L10
    }

    public static void notifyInternalMetrics(String r02, int r12, int r22) {
        NetworkUsageMetricsMeter.onBytesTransferred(r02, r12, r22);
    }

    @Override // okhttp3.EventListener
    public void callEnd(Call r12) {
        super.callEnd(r12);
        notifyCallback(r12);
    }

    @Override // okhttp3.EventListener
    public void callFailed(Call r12, IOException r22) {
        super.callFailed(r12, r22);
        notifyCallback(r12);
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(Call r32, long r42) {
        super.requestBodyEnd(r32, r42);
        this.bytesRequest += r42;
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(Call r9, Request r10) {
        super.requestHeadersEnd(r9, r10);
        long r02 = this.bytesRequest;
        String[] r92 = r10.f14324c.f14233a;
        long r22 = r92.length * 2;
        int r42 = 0;
    L3:
        if (r42 >= r92.length) goto L5;
        r22 = r22 + r92[r42].length();
        r42 = r42 + 1;
        goto L3
    L5:
        this.bytesRequest = r22 + r02;
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(Call r32, long r42) {
        super.responseBodyEnd(r32, r42);
        this.bytesResponse += r42;
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(Call r9, Response r10) {
        super.responseHeadersEnd(r9, r10);
        long r02 = this.bytesResponse;
        String[] r92 = r10.f14346f.f14233a;
        long r22 = r92.length * 2;
        int r42 = 0;
    L3:
        if (r42 >= r92.length) goto L5;
        r22 = r22 + r92[r42].length();
        r42 = r42 + 1;
        goto L3
    L5:
        this.bytesResponse = r22 + r02;
    }
}
