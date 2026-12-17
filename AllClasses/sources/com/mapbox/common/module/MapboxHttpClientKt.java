package com.mapbox.common.module;

import java.util.List;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class MapboxHttpClientKt {
    private static final List<String> ALLOW_FROM_BACKGROUND_LIST = null;

    static {
        ALLOW_FROM_BACKGROUND_LIST = AbstractC1546l.e0(new String[]{"https://api.mapbox.com/sdk-sessions/v1", "https://events.mapbox.com", "https://config.mapbox.com", "https://api-events-staging.tilestream.net", "https://api-events-config-staging.tilestream.net", "https://cloudfront-staging.tilestream.net"});
    }

    public static final /* synthetic */ List access$getALLOW_FROM_BACKGROUND_LIST$p() {
        return ALLOW_FROM_BACKGROUND_LIST;
    }
}
