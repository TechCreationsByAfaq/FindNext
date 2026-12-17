package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* loaded from: classes.dex */
public class Observable {
    protected long peer;

    public static class ObservablePeerCleaner implements Runnable {
        private long peer;

        public ObservablePeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            Observable.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public Observable(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new ObservablePeerCleaner(r32));
    }

    public native Cancelable subscribe(CameraChangedCallback r12);

    public native Cancelable subscribe(CameraChangedCoalescedCallback r12);

    public native Cancelable subscribe(MapIdleCallback r12);

    public native Cancelable subscribe(MapLoadedCallback r12);

    public native Cancelable subscribe(MapLoadingErrorCallback r12);

    public native Cancelable subscribe(RenderFrameFinishedCallback r12);

    public native Cancelable subscribe(RenderFrameStartedCallback r12);

    public native Cancelable subscribe(ResourceRequestCallback r12);

    public native Cancelable subscribe(SourceAddedCallback r12);

    public native Cancelable subscribe(SourceDataLoadedCallback r12);

    public native Cancelable subscribe(SourceRemovedCallback r12);

    public native Cancelable subscribe(StyleDataLoadedCallback r12);

    public native Cancelable subscribe(StyleImageMissingCallback r12);

    public native Cancelable subscribe(StyleImageRemoveUnusedCallback r12);

    public native Cancelable subscribe(StyleLoadedCallback r12);

    public native Cancelable subscribe(String r12, GenericEventCallback r22);
}
