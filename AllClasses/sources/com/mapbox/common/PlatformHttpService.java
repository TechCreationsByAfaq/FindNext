package com.mapbox.common;

import android.content.Context;
import com.mapbox.common.http_backend.Service;
import com.mapbox.common.module.MapboxHttpClient;
import com.mapbox.common.module.cronet.CronetClientDetail;
import com.mapbox.common.module.okhttp.OkHttpClientDetail;
import com.mapbox.common.module.okhttp.WssBackend;

/* loaded from: classes.dex */
public final class PlatformHttpService {
    public static final PlatformHttpService INSTANCE = null;
    private static final String USE_LEGACY_SERVICE_KEY = "com.mapbox.common.use_legacy_http_service";
    private static final boolean forceLegacyService = false;

    static {
        INSTANCE = new PlatformHttpService();
        boolean r02 = false;
        Context r12 = MapboxSDKCommon.INSTANCE.getContext();     // Catch: Throwable -> L8
        r02 = r12.getPackageManager().getApplicationInfo(r12.getPackageName(), 128).metaData.getBoolean(USE_LEGACY_SERVICE_KEY, false);     // Catch: Throwable -> L8
    L4:
        if (r02 == false) goto L6;
        FeatureTelemetryCounter.create("common/network/http3/CronetDisabledWithManifestFlag").increment();
    L6:
        forceLegacyService = r02;
    }

    private PlatformHttpService() {
    }

    public static final Service createPlatformHttpService() {
        if (forceLegacyService == true) goto L6;
        return new MapboxHttpClient(new CronetClientDetail(new OkHttpClientDetail()));
    L6:
        return new MapboxHttpClient(new OkHttpClientDetail());
    }

    public static final com.mapbox.common.experimental.wss_backend.Service createPlatformWssService() {
        return new WssBackend();
    }
}
