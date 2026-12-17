package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public final class HttpServiceFactory {
    protected long peer;

    public static class HttpServiceFactoryPeerCleaner implements Runnable {
        private long peer;

        public HttpServiceFactoryPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpServiceFactory.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public HttpServiceFactory(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native HttpServiceInterface getInstance();

    public static native void reset();

    public static native Cancelable setCancellationCallback(HttpServiceCancellationCallback r02);

    public static native void setHttpServiceInterceptor(HttpServiceInterceptorInterface r02);

    public static native void setMaxRequestsPerHost(byte r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new HttpServiceFactoryPeerCleaner(r32));
    }

    public static native void setUserDefined(HttpServiceInterface r02);
}
