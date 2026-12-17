package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class Map extends CameraManager {

    public static class MapPeerCleaner implements Runnable {
        private long peer;

        public MapPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            Map.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public Map(MapClient r32, MapOptions r42) {
        super(0);
        initialize(r32, r42);
    }

    public static native void cleanNativePeer(long r02);

    private native void initialize(MapClient r12, MapOptions r22);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new MapPeerCleaner(r32));
    }

    public native Cancelable addInteraction(Interaction r12);

    public native Expected<String, None> addViewAnnotation(String r12, ViewAnnotationOptions r22);

    public native void createRenderer();

    public native void destroyRenderer();

    public native void dispatch(PlatformEventInfo r12);

    public native List<String> getAttributions();

    public native MapCenterAltitudeMode getCenterAltitudeMode();

    public native List<MapDebugOptions> getDebug();

    public native Double getElevation(Point r12);

    public native Cancelable getFeatureState(FeaturesetDescriptor r12, FeaturesetFeatureId r22, QueryFeatureStateCallback r32);

    public native Cancelable getFeatureState(String r12, String r22, String r32, QueryFeatureStateCallback r42);

    public native MapOptions getMapOptions();

    public long getNativePtr() {
        return this.peer;
    }

    public native byte getPrefetchZoomDelta();

    public native List<Vec2> getScreenCullingShape();

    public native Size getSize();

    public native HashSet<String> getViewAnnotationAvoidLayers();

    public native Expected<String, ViewAnnotationOptions> getViewAnnotationOptions(String r12);

    public native boolean isGestureInProgress();

    public native boolean isUserAnimationInProgress();

    public native Cancelable queryFeatureExtensions(String r12, Feature r22, String r32, String r42, HashMap<String, Value> r52, QueryFeatureExtensionCallback r6);

    public native Cancelable queryRenderedFeatures(RenderedQueryGeometry r12, RenderedQueryOptions r22, QueryRenderedFeaturesCallback r32);

    public native Cancelable queryRenderedFeatures(RenderedQueryGeometry r12, List<FeaturesetQueryTarget> r22, QueryRenderedFeaturesCallback r32);

    public native Cancelable querySourceFeatures(FeaturesetQueryTarget r12, QuerySourceFeaturesCallback r22);

    public native Cancelable querySourceFeatures(String r12, SourceQueryOptions r22, QuerySourceFeaturesCallback r32);

    public native void reduceMemoryUse();

    public native Cancelable removeFeatureState(FeaturesetDescriptor r12, FeaturesetFeatureId r22, String r32, FeatureStateOperationCallback r42);

    public native Cancelable removeFeatureState(String r12, String r22, String r32, String r42, FeatureStateOperationCallback r52);

    public native Expected<String, None> removeViewAnnotation(String r12);

    public native void render();

    public native Cancelable resetFeatureStates(FeaturesetDescriptor r12, FeatureStateOperationCallback r22);

    public native Cancelable resetFeatureStates(String r12, String r22, FeatureStateOperationCallback r32);

    public native void resetThreadServiceType();

    public native void setCameraAnimationHint(CameraAnimationHint r12);

    public native void setCenterAltitudeMode(MapCenterAltitudeMode r12);

    public native void setConstrainMode(ConstrainMode r12);

    public native void setDebug(List<MapDebugOptions> r12, boolean r22);

    public native Cancelable setFeatureState(FeaturesetDescriptor r12, FeaturesetFeatureId r22, Value r32, FeatureStateOperationCallback r42);

    public native Cancelable setFeatureState(String r12, String r22, String r32, Value r42, FeatureStateOperationCallback r52);

    public native void setGestureInProgress(boolean r12);

    public native void setNorthOrientation(NorthOrientation r12);

    public native void setPrefetchZoomDelta(byte r12);

    public native void setScreenCullingShape(List<Vec2> r12);

    public native void setSize(Size r12);

    public native void setTileCacheBudget(TileCacheBudget r12);

    public native void setUserAnimationInProgress(boolean r12);

    public native Expected<String, None> setViewAnnotationAvoidLayers(HashSet<String> r12);

    public native void setViewAnnotationPositionsUpdateListener(ViewAnnotationPositionsUpdateListener r12);

    public native void setViewportMode(ViewportMode r12);

    public native void startPerformanceStatisticsCollection(PerformanceStatisticsOptions r12, PerformanceStatisticsCallback r22);

    public native void stopPerformanceStatisticsCollection();

    public native void triggerRepaint();

    public native Expected<String, None> updateViewAnnotation(String r12, ViewAnnotationOptions r22);

    public Map(long r32) {
        super(0);
        setPeer(r32);
    }
}
