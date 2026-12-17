package com.mapbox.common.module.cronet;

import com.mapbox.common.NetworkUsageMetricsMeter;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.l;
import org.chromium.net.RequestFinishedInfo;

/* loaded from: classes.dex */
public final class CronetRequestFinishedListener extends RequestFinishedInfo.Listener {
    public CronetRequestFinishedListener(Executor r22) {
        l.g(r22, "executor");
        super(r22);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Listener
    public void onRequestFinished(RequestFinishedInfo r52) {
        l.d(r52);
        RequestFinishedInfo.Metrics r02 = r52.getMetrics();
        String r53 = r52.getUrl();
        l.d(r53);
        Long r12 = r02.getSentByteCount();
        l.d(r12);
        int r13 = (int) r12.longValue();
        Long r03 = r02.getReceivedByteCount();
        l.d(r03);
        NetworkUsageMetricsMeter.onBytesTransferred(r53, r13, (int) r03.longValue());
    }
}
