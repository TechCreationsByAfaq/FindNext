package com.mapbox.maps;

import B3.RunnableC0079d;
import android.os.Handler;
import android.os.Looper;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class NativeMapImpl {
    private final Handler mainHandler;
    private final Map map;
    private volatile boolean sizeSet;
    private CopyOnWriteArrayList<B5.a> sizeSetCallbackList;

    public NativeMapImpl(Map r22) {
        kotlin.jvm.internal.l.g(r22, "map");
        this.map = r22;
        this.sizeSetCallbackList = new CopyOnWriteArrayList();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    private static final void _set_sizeSet_$lambda$1(NativeMapImpl r22) {
        kotlin.jvm.internal.l.g(r22, "this$0");
        if (r22.sizeSet == false) goto L11;
        Iterator<T> r02 = r22.sizeSetCallbackList.iterator();
    L6:
        if (r02.hasNext() == false) goto L8;
        ((B5.a) r02.next()).invoke();
        goto L6
    L8:
        r22.sizeSetCallbackList.clear();
        return;
    }

    public static /* synthetic */ void a(NativeMapImpl r02) {
        _set_sizeSet_$lambda$1(r02);
    }

    public final Cancelable addInteraction(Interaction r22) {
        kotlin.jvm.internal.l.g(r22, "interaction");
        Cancelable r23 = this.map.addInteraction(r22);
        kotlin.jvm.internal.l.f(r23, "map.addInteraction(interaction)");
        return r23;
    }

    public final Expected<String, None> addPersistentStyleCustomLayer(String r22, CustomLayerHost r32, LayerPosition r42) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "layerHost");
        Expected<String, None> r23 = this.map.addPersistentStyleCustomLayer(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "map.addPersistentStyleCu…layerHost, layerPosition)");
        return r23;
    }

    public final Expected<String, None> addPersistentStyleLayer(Value r22, LayerPosition r32) {
        kotlin.jvm.internal.l.g(r22, "properties");
        Expected<String, None> r23 = this.map.addPersistentStyleLayer(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.addPersistentStyleLa…roperties, layerPosition)");
        return r23;
    }

    public final Expected<String, None> addStyleCustomGeometrySource(String r22, CustomGeometrySourceOptions r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "options");
        Expected<String, None> r23 = this.map.addStyleCustomGeometrySource(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.addStyleCustomGeomet…Source(sourceId, options)");
        return r23;
    }

    public final Expected<String, None> addStyleCustomLayer(String r22, CustomLayerHost r32, LayerPosition r42) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "layerHost");
        Expected<String, None> r23 = this.map.addStyleCustomLayer(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "map.addStyleCustomLayer(…layerHost, layerPosition)");
        return r23;
    }

    public final Expected<String, None> addStyleImage(String r10, float r11, Image r12, boolean r13, List<ImageStretches> r14, List<ImageStretches> r15, ImageContent r16) {
        kotlin.jvm.internal.l.g(r10, "imageId");
        kotlin.jvm.internal.l.g(r12, "image");
        kotlin.jvm.internal.l.g(r14, "stretchX");
        kotlin.jvm.internal.l.g(r15, "stretchY");
        Expected<String, None> r17 = this.map.addStyleImage(r10, r11, r12, r13, r14, r15, r16);
        kotlin.jvm.internal.l.f(r17, "map.addStyleImage(imageI…etchX, stretchY, content)");
        return r17;
    }

    public final Expected<String, None> addStyleLayer(Value r22, LayerPosition r32) {
        kotlin.jvm.internal.l.g(r22, "parameters");
        Expected<String, None> r23 = this.map.addStyleLayer(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.addStyleLayer(parameters, layerPosition)");
        return r23;
    }

    public final Expected<String, None> addStyleModel(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "modelId");
        kotlin.jvm.internal.l.g(r32, "modelUri");
        Expected<String, None> r23 = this.map.addStyleModel(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.addStyleModel(modelId, modelUri)");
        return r23;
    }

    public final Expected<String, None> addStyleSource(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "source");
        Expected<String, None> r23 = this.map.addStyleSource(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.addStyleSource(sourceId, source)");
        return r23;
    }

    public final Expected<String, None> addViewAnnotation(String r22, ViewAnnotationOptions r32) {
        kotlin.jvm.internal.l.g(r22, "identifier");
        kotlin.jvm.internal.l.g(r32, "options");
        Expected<String, None> r23 = this.map.addViewAnnotation(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.addViewAnnotation(identifier, options)");
        return r23;
    }

    public final CameraOptions cameraForCoordinateBounds(CoordinateBounds r9, EdgeInsets r10, Double r11, Double r12, Double r13, ScreenCoordinate r14) {
        kotlin.jvm.internal.l.g(r9, "coordinateBounds");
        CameraOptions r92 = this.map.cameraForCoordinateBounds(r9, r10, r11, r12, r13, r14);
        kotlin.jvm.internal.l.f(r92, "map.cameraForCoordinateB…, pitch, maxZoom, offset)");
        return r92;
    }

    public final CameraOptions cameraForCoordinates(List<Point> r22, EdgeInsets r32, Double r42, Double r52) {
        kotlin.jvm.internal.l.g(r22, "points");
        CameraOptions r23 = this.map.cameraForCoordinates(r22, r32, r42, r52);
        kotlin.jvm.internal.l.f(r23, "map.cameraForCoordinates… padding, bearing, pitch)");
        return r23;
    }

    public final CameraOptions cameraForDrag(ScreenCoordinate r22, ScreenCoordinate r32) {
        kotlin.jvm.internal.l.g(r22, "fromPoint");
        kotlin.jvm.internal.l.g(r32, "toPoint");
        CameraOptions r23 = this.map.cameraForDrag(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.cameraForDrag(fromPoint, toPoint)");
        return r23;
    }

    public final CameraOptions cameraForGeometry(Geometry r22, EdgeInsets r32, Double r42, Double r52) {
        kotlin.jvm.internal.l.g(r22, "geometry");
        CameraOptions r23 = this.map.cameraForGeometry(r22, r32, r42, r52);
        kotlin.jvm.internal.l.f(r23, "map.cameraForGeometry(ge… padding, bearing, pitch)");
        return r23;
    }

    public final CoordinateBounds coordinateBoundsForCamera(CameraOptions r22) {
        kotlin.jvm.internal.l.g(r22, "cameraOptions");
        CoordinateBounds r23 = this.map.coordinateBoundsForCamera(r22);
        kotlin.jvm.internal.l.f(r23, "map.coordinateBoundsForCamera(cameraOptions)");
        return r23;
    }

    public final CoordinateBounds coordinateBoundsForCameraUnwrapped(CameraOptions r22) {
        kotlin.jvm.internal.l.g(r22, "cameraOptions");
        CoordinateBounds r23 = this.map.coordinateBoundsForCameraUnwrapped(r22);
        kotlin.jvm.internal.l.f(r23, "map.coordinateBoundsForC…aUnwrapped(cameraOptions)");
        return r23;
    }

    public final CoordinateBoundsZoom coordinateBoundsZoomForCamera(CameraOptions r22) {
        kotlin.jvm.internal.l.g(r22, "camera");
        CoordinateBoundsZoom r23 = this.map.coordinateBoundsZoomForCamera(r22);
        kotlin.jvm.internal.l.f(r23, "map.coordinateBoundsZoomForCamera(camera)");
        return r23;
    }

    public final CoordinateBoundsZoom coordinateBoundsZoomForCameraUnwrapped(CameraOptions r22) {
        kotlin.jvm.internal.l.g(r22, "cameraOptions");
        CoordinateBoundsZoom r23 = this.map.coordinateBoundsZoomForCameraUnwrapped(r22);
        kotlin.jvm.internal.l.f(r23, "map.coordinateBoundsZoom…aUnwrapped(cameraOptions)");
        return r23;
    }

    public final Point coordinateForPixel(ScreenCoordinate r22) {
        kotlin.jvm.internal.l.g(r22, "screenCoordinate");
        Point r23 = this.map.coordinateForPixel(r22);
        kotlin.jvm.internal.l.f(r23, "map.coordinateForPixel(screenCoordinate)");
        return r23;
    }

    public final CoordinateInfo coordinateInfoForPixel(ScreenCoordinate r22) {
        kotlin.jvm.internal.l.g(r22, "pixel");
        CoordinateInfo r23 = this.map.coordinateInfoForPixel(r22);
        kotlin.jvm.internal.l.f(r23, "map.coordinateInfoForPixel(pixel)");
        return r23;
    }

    public final List<Point> coordinatesForPixels(List<ScreenCoordinate> r22) {
        kotlin.jvm.internal.l.g(r22, "pixels");
        List<Point> r23 = this.map.coordinatesForPixels(r22);
        kotlin.jvm.internal.l.f(r23, "map.coordinatesForPixels(pixels)");
        return r23;
    }

    public final List<CoordinateInfo> coordinatesInfoForPixels(List<ScreenCoordinate> r22) {
        kotlin.jvm.internal.l.g(r22, "pixels");
        List<CoordinateInfo> r23 = this.map.coordinatesInfoForPixels(r22);
        kotlin.jvm.internal.l.f(r23, "map.coordinatesInfoForPixels(pixels)");
        return r23;
    }

    public final void createRenderer() {
        this.map.createRenderer();
    }

    public final void destroyRenderer() {
        this.map.destroyRenderer();
    }

    public final void dispatch(PlatformEventInfo r22) {
        kotlin.jvm.internal.l.g(r22, "platformEventInfo");
        this.map.dispatch(r22);
    }

    public final List<String> getAttributions() {
        List<String> r02 = this.map.getAttributions();
        kotlin.jvm.internal.l.f(r02, "map.attributions");
        return r02;
    }

    public final CameraBounds getBounds() {
        CameraBounds r02 = this.map.getBounds();
        kotlin.jvm.internal.l.f(r02, "map.bounds");
        return r02;
    }

    public final CameraState getCameraState() {
        CameraState r02 = this.map.getCameraState();
        kotlin.jvm.internal.l.f(r02, "map.cameraState");
        return r02;
    }

    public final MapCenterAltitudeMode getCenterAltitudeMode() {
        MapCenterAltitudeMode r02 = this.map.getCenterAltitudeMode();
        kotlin.jvm.internal.l.f(r02, "map.centerAltitudeMode");
        return r02;
    }

    public final List<MapDebugOptions> getDebug() {
        List<MapDebugOptions> r02 = this.map.getDebug();
        kotlin.jvm.internal.l.f(r02, "map.debug");
        return r02;
    }

    public final Double getElevation(Point r22) {
        kotlin.jvm.internal.l.g(r22, "point");
        return this.map.getElevation(r22);
    }

    public final Cancelable getFeatureState(String r22, String r32, String r42, QueryFeatureStateCallback r52) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r42, "featureId");
        kotlin.jvm.internal.l.g(r52, "callback");
        Cancelable r23 = this.map.getFeatureState(r22, r32, r42, r52);
        kotlin.jvm.internal.l.f(r23, "map.getFeatureState(sour…rId, featureId, callback)");
        return r23;
    }

    public final FreeCameraOptions getFreeCameraOptions() {
        FreeCameraOptions r02 = this.map.getFreeCameraOptions();
        kotlin.jvm.internal.l.f(r02, "map.freeCameraOptions");
        return r02;
    }

    public final Map getMap() {
        return this.map;
    }

    public final MapOptions getMapOptions() {
        MapOptions r02 = this.map.getMapOptions();
        kotlin.jvm.internal.l.f(r02, "map.mapOptions");
        return r02;
    }

    public final byte getPrefetchZoomDelta() {
        return this.map.getPrefetchZoomDelta();
    }

    public final boolean getRenderWorldCopies() {
        return this.map.getRenderWorldCopies();
    }

    public final List<Vec2> getScreenCullingShape() {
        List<Vec2> r02 = this.map.getScreenCullingShape();
        kotlin.jvm.internal.l.f(r02, "map.screenCullingShape");
        return r02;
    }

    public final Size getSize() {
        Size r02 = this.map.getSize();
        kotlin.jvm.internal.l.f(r02, "map.size");
        return r02;
    }

    public final boolean getSizeSet$maps_sdk_release() {
        return this.sizeSet;
    }

    public final StylePropertyValue getStyleAtmosphereProperty(String r22) {
        kotlin.jvm.internal.l.g(r22, "property");
        StylePropertyValue r23 = this.map.getStyleAtmosphereProperty(r22);
        kotlin.jvm.internal.l.f(r23, "map.getStyleAtmosphereProperty(property)");
        return r23;
    }

    public final CameraOptions getStyleDefaultCamera() {
        CameraOptions r02 = this.map.getStyleDefaultCamera();
        kotlin.jvm.internal.l.f(r02, "map.styleDefaultCamera");
        return r02;
    }

    public final Image getStyleImage(String r22) {
        kotlin.jvm.internal.l.g(r22, "imageId");
        return this.map.getStyleImage(r22);
    }

    public final String getStyleJSON() {
        String r02 = this.map.getStyleJSON();
        kotlin.jvm.internal.l.f(r02, "map.styleJSON");
        return r02;
    }

    public final Expected<String, Value> getStyleLayerProperties(String r22) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        Expected<String, Value> r23 = this.map.getStyleLayerProperties(r22);
        kotlin.jvm.internal.l.f(r23, "map.getStyleLayerProperties(layerId)");
        return r23;
    }

    public final StylePropertyValue getStyleLayerProperty(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "property");
        StylePropertyValue r23 = this.map.getStyleLayerProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.getStyleLayerProperty(layerId, property)");
        return r23;
    }

    public final List<StyleObjectInfo> getStyleLayers() {
        List<StyleObjectInfo> r02 = this.map.getStyleLayers();
        kotlin.jvm.internal.l.f(r02, "map.styleLayers");
        return r02;
    }

    public final StylePropertyValue getStyleLightProperty(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "id");
        kotlin.jvm.internal.l.g(r32, "property");
        StylePropertyValue r23 = this.map.getStyleLightProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.getStyleLightProperty(id, property)");
        return r23;
    }

    public final List<StyleObjectInfo> getStyleLights() {
        List<StyleObjectInfo> r02 = this.map.getStyleLights();
        kotlin.jvm.internal.l.f(r02, "map.styleLights");
        return r02;
    }

    public final StylePropertyValue getStyleProjectionProperty(String r22) {
        kotlin.jvm.internal.l.g(r22, "property");
        StylePropertyValue r23 = this.map.getStyleProjectionProperty(r22);
        kotlin.jvm.internal.l.f(r23, "map.getStyleProjectionProperty(property)");
        return r23;
    }

    public final Expected<String, Value> getStyleSourceProperties(String r22) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        Expected<String, Value> r23 = this.map.getStyleSourceProperties(r22);
        kotlin.jvm.internal.l.f(r23, "map.getStyleSourceProperties(sourceId)");
        return r23;
    }

    public final StylePropertyValue getStyleSourceProperty(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "property");
        StylePropertyValue r23 = this.map.getStyleSourceProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.getStyleSourceProperty(sourceId, property)");
        return r23;
    }

    public final List<StyleObjectInfo> getStyleSources() {
        List<StyleObjectInfo> r02 = this.map.getStyleSources();
        kotlin.jvm.internal.l.f(r02, "map.styleSources");
        return r02;
    }

    public final StylePropertyValue getStyleTerrainProperty(String r22) {
        kotlin.jvm.internal.l.g(r22, "property");
        StylePropertyValue r23 = this.map.getStyleTerrainProperty(r22);
        kotlin.jvm.internal.l.f(r23, "map.getStyleTerrainProperty(property)");
        return r23;
    }

    public final TransitionOptions getStyleTransition() {
        TransitionOptions r02 = this.map.getStyleTransition();
        kotlin.jvm.internal.l.f(r02, "map.styleTransition");
        return r02;
    }

    public final String getStyleURI() {
        String r02 = this.map.getStyleURI();
        kotlin.jvm.internal.l.f(r02, "map.styleURI");
        return r02;
    }

    public final HashSet<String> getViewAnnotationAvoidLayers() {
        HashSet<String> r02 = this.map.getViewAnnotationAvoidLayers();
        kotlin.jvm.internal.l.f(r02, "map.viewAnnotationAvoidLayers");
        return r02;
    }

    public final Expected<String, ViewAnnotationOptions> getViewAnnotationOptions(String r22) {
        kotlin.jvm.internal.l.g(r22, "identifier");
        Expected<String, ViewAnnotationOptions> r23 = this.map.getViewAnnotationOptions(r22);
        kotlin.jvm.internal.l.f(r23, "map.getViewAnnotationOptions(identifier)");
        return r23;
    }

    public final boolean hasStyleImage(String r22) {
        kotlin.jvm.internal.l.g(r22, "imageId");
        return this.map.hasStyleImage(r22);
    }

    public final boolean hasStyleModel(String r22) {
        kotlin.jvm.internal.l.g(r22, "modelId");
        return this.map.hasStyleModel(r22);
    }

    public final Expected<String, None> invalidateStyleCustomGeometrySourceRegion(String r22, CoordinateBounds r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "coordinateBounds");
        Expected<String, None> r23 = this.map.invalidateStyleCustomGeometrySourceRegion(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.invalidateStyleCusto…urceId, coordinateBounds)");
        return r23;
    }

    public final Expected<String, None> invalidateStyleCustomGeometrySourceTile(String r22, CanonicalTileID r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "tileId");
        Expected<String, None> r23 = this.map.invalidateStyleCustomGeometrySourceTile(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.invalidateStyleCusto…rceTile(sourceId, tileId)");
        return r23;
    }

    public final boolean isGestureInProgress() {
        return this.map.isGestureInProgress();
    }

    public final Expected<String, Boolean> isStyleLayerPersistent(String r22) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        Expected<String, Boolean> r23 = this.map.isStyleLayerPersistent(r22);
        kotlin.jvm.internal.l.f(r23, "map.isStyleLayerPersistent(layerId)");
        return r23;
    }

    public final boolean isStyleLoaded() {
        return this.map.isStyleLoaded();
    }

    public final boolean isUserAnimationInProgress() {
        return this.map.isUserAnimationInProgress();
    }

    public final Expected<String, None> moveStyleLayer(String r22, LayerPosition r32) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        Expected<String, None> r23 = this.map.moveStyleLayer(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.moveStyleLayer(layerId, layerPosition)");
        return r23;
    }

    public final ScreenCoordinate pixelForCoordinate(Point r22) {
        kotlin.jvm.internal.l.g(r22, "pixel");
        ScreenCoordinate r23 = this.map.pixelForCoordinate(r22);
        kotlin.jvm.internal.l.f(r23, "map.pixelForCoordinate((pixel))");
        return r23;
    }

    public final List<ScreenCoordinate> pixelsForCoordinates(List<Point> r22) {
        kotlin.jvm.internal.l.g(r22, "coordinates");
        List<ScreenCoordinate> r23 = this.map.pixelsForCoordinates(r22);
        kotlin.jvm.internal.l.f(r23, "map.pixelsForCoordinates(coordinates)");
        return r23;
    }

    public final Cancelable queryFeatureExtensions(String r9, Feature r10, String r11, String r12, HashMap<String, Value> r13, QueryFeatureExtensionCallback r14) {
        kotlin.jvm.internal.l.g(r9, "sourceIdentifier");
        kotlin.jvm.internal.l.g(r10, "feature");
        kotlin.jvm.internal.l.g(r11, "extension");
        kotlin.jvm.internal.l.g(r12, "extensionField");
        kotlin.jvm.internal.l.g(r14, "callback");
        Cancelable r92 = this.map.queryFeatureExtensions(r9, r10, r11, r12, r13, r14);
        kotlin.jvm.internal.l.f(r92, "map.queryFeatureExtensio…ionField, args, callback)");
        return r92;
    }

    public final Cancelable queryRenderedFeatures(RenderedQueryGeometry r22, RenderedQueryOptions r32, QueryRenderedFeaturesCallback r42) {
        kotlin.jvm.internal.l.g(r22, "geometry");
        kotlin.jvm.internal.l.g(r32, "options");
        kotlin.jvm.internal.l.g(r42, "callback");
        Cancelable r23 = this.map.queryRenderedFeatures(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "map.queryRenderedFeature…metry, options, callback)");
        return r23;
    }

    public final Cancelable querySourceFeatures(String r22, SourceQueryOptions r32, QuerySourceFeaturesCallback r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "options");
        kotlin.jvm.internal.l.g(r42, "callback");
        Cancelable r23 = this.map.querySourceFeatures(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "map.querySourceFeatures(…rceId, options, callback)");
        return r23;
    }

    public final void reduceMemoryUse() {
        this.map.reduceMemoryUse();
    }

    public final Cancelable removeFeatureState(String r8, String r9, String r10, String r11, FeatureStateOperationCallback r12) {
        kotlin.jvm.internal.l.g(r8, "sourceId");
        kotlin.jvm.internal.l.g(r10, "featureId");
        kotlin.jvm.internal.l.g(r12, "callback");
        Cancelable r82 = this.map.removeFeatureState(r8, r9, r10, r11, r12);
        kotlin.jvm.internal.l.f(r82, "map.removeFeatureState(s…reId, stateKey, callback)");
        return r82;
    }

    public final Expected<String, None> removeStyleImage(String r22) {
        kotlin.jvm.internal.l.g(r22, "imageId");
        Expected<String, None> r23 = this.map.removeStyleImage(r22);
        kotlin.jvm.internal.l.f(r23, "map.removeStyleImage(imageId)");
        return r23;
    }

    public final Expected<String, None> removeStyleLayer(String r22) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        Expected<String, None> r23 = this.map.removeStyleLayer(r22);
        kotlin.jvm.internal.l.f(r23, "map.removeStyleLayer(layerId)");
        return r23;
    }

    public final Expected<String, None> removeStyleModel(String r22) {
        kotlin.jvm.internal.l.g(r22, "modelId");
        Expected<String, None> r23 = this.map.removeStyleModel(r22);
        kotlin.jvm.internal.l.f(r23, "map.removeStyleModel(modelId)");
        return r23;
    }

    public final Expected<String, None> removeStyleSource(String r22) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        Expected<String, None> r23 = this.map.removeStyleSource(r22);
        kotlin.jvm.internal.l.f(r23, "map.removeStyleSource(sourceId)");
        return r23;
    }

    public final Expected<String, None> removeViewAnnotation(String r22) {
        kotlin.jvm.internal.l.g(r22, "identifier");
        Expected<String, None> r23 = this.map.removeViewAnnotation(r22);
        kotlin.jvm.internal.l.f(r23, "map.removeViewAnnotation(identifier)");
        return r23;
    }

    public final void render() {
        this.map.render();
    }

    public final Cancelable resetFeatureStates(String r22, String r32, FeatureStateOperationCallback r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r42, "callback");
        Cancelable r23 = this.map.resetFeatureStates(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "map.resetFeatureStates(s… sourceLayerId, callback)");
        return r23;
    }

    public final void resetThreadServiceType() {
        this.map.resetThreadServiceType();
    }

    public final Expected<String, None> setBounds(CameraBoundsOptions r22) {
        kotlin.jvm.internal.l.g(r22, "boundOptions");
        Expected<String, None> r23 = this.map.setBounds(r22);
        kotlin.jvm.internal.l.f(r23, "map.setBounds(boundOptions)");
        return r23;
    }

    public final void setCamera(CameraOptions r22) {
        kotlin.jvm.internal.l.g(r22, "cameraOptions");
        this.map.setCamera(r22);
    }

    public final void setCameraAnimationHint(CameraAnimationHint r22) {
        kotlin.jvm.internal.l.g(r22, "cameraAnimationHint");
        this.map.setCameraAnimationHint(r22);
    }

    public final void setCenterAltitudeMode(MapCenterAltitudeMode r22) {
        kotlin.jvm.internal.l.g(r22, "mode");
        this.map.setCenterAltitudeMode(r22);
    }

    public final void setConstrainMode(ConstrainMode r22) {
        kotlin.jvm.internal.l.g(r22, "constrainMode");
        this.map.setConstrainMode(r22);
    }

    public final void setDebug(List<? extends MapDebugOptions> r22, boolean r32) {
        kotlin.jvm.internal.l.g(r22, "list");
        this.map.setDebug(r22, r32);
    }

    public final Cancelable setFeatureState(String r8, String r9, String r10, Value r11, FeatureStateOperationCallback r12) {
        kotlin.jvm.internal.l.g(r8, "sourceId");
        kotlin.jvm.internal.l.g(r10, "featureId");
        kotlin.jvm.internal.l.g(r11, "state");
        kotlin.jvm.internal.l.g(r12, "callback");
        Cancelable r82 = this.map.setFeatureState(r8, r9, r10, r11, r12);
        kotlin.jvm.internal.l.f(r82, "map.setFeatureState(sour…atureId, state, callback)");
        return r82;
    }

    public final void setGestureInProgress(boolean r22) {
        this.map.setGestureInProgress(r22);
    }

    public final void setNorthOrientation(NorthOrientation r22) {
        kotlin.jvm.internal.l.g(r22, "northOrientation");
        this.map.setNorthOrientation(r22);
    }

    public final void setPrefetchZoomDelta(byte r22) {
        this.map.setPrefetchZoomDelta(r22);
    }

    public final void setRenderWorldCopies(boolean r22) {
        this.map.setRenderWorldCopies(r22);
    }

    public final void setScreenCullingShape(List<Vec2> r22) {
        kotlin.jvm.internal.l.g(r22, "shape");
        this.map.setScreenCullingShape(r22);
    }

    public final void setSize(Size r22) {
        kotlin.jvm.internal.l.g(r22, "size");
        this.map.setSize(r22);
        setSizeSet$maps_sdk_release(true);
    }

    public final synchronized void setSizeSet$maps_sdk_release(boolean r42) {
        monitor-enter(this);
        if (r42 == true) goto L21;
    L16:
        this.sizeSet = r42;     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    L21:
        if (this.sizeSet == true) goto L16;
        if (kotlin.jvm.internal.l.c(Looper.myLooper(), Looper.getMainLooper()) == true) goto L11;
        this.mainHandler.post(new RunnableC0079d(this, 18));     // Catch: Throwable -> L9
        goto L16
    L11:
        Iterator<T> r02 = this.sizeSetCallbackList.iterator();     // Catch: Throwable -> L9
    L13:
        if (r02.hasNext() == false) goto L15;
        ((B5.a) r02.next()).invoke();     // Catch: Throwable -> L9
        goto L13
    L15:
        this.sizeSetCallbackList.clear();     // Catch: Throwable -> L9
        goto L16
    }

    public final Expected<String, None> setStyleAtmosphere(Value r22) {
        kotlin.jvm.internal.l.g(r22, "properties");
        Expected<String, None> r23 = this.map.setStyleAtmosphere(r22);
        kotlin.jvm.internal.l.f(r23, "map.setStyleAtmosphere(properties)");
        return r23;
    }

    public final Expected<String, None> setStyleAtmosphereProperty(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "property");
        kotlin.jvm.internal.l.g(r32, "value");
        Expected<String, None> r23 = this.map.setStyleAtmosphereProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.setStyleAtmosphereProperty(property, value)");
        return r23;
    }

    public final Expected<String, None> setStyleCustomGeometrySourceTileData(String r22, CanonicalTileID r32, List<Feature> r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "tileId");
        kotlin.jvm.internal.l.g(r42, "featureCollection");
        Expected<String, None> r23 = this.map.setStyleCustomGeometrySourceTileData(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "map.setStyleCustomGeomet…ileId, featureCollection)");
        return r23;
    }

    public final Expected<String, None> setStyleGeoJSONSourceData(String r22, String r32, GeoJSONSourceData r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "dataId");
        kotlin.jvm.internal.l.g(r42, "data");
        Expected<String, None> r23 = this.map.setStyleGeoJSONSourceData(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "map.setStyleGeoJSONSourc…a(sourceId, dataId, data)");
        return r23;
    }

    public final void setStyleJSON(String r22) {
        kotlin.jvm.internal.l.g(r22, "json");
        this.map.setStyleJSON(r22);
    }

    public final Expected<String, None> setStyleLayerProperties(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "properties");
        Expected<String, None> r23 = this.map.setStyleLayerProperties(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.setStyleLayerProperties(layerId, properties)");
        return r23;
    }

    public final Expected<String, None> setStyleLayerProperty(String r22, String r32, Value r42) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "property");
        kotlin.jvm.internal.l.g(r42, "value");
        Expected<String, None> r23 = this.map.setStyleLayerProperty(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "map.setStyleLayerPropert…layerId, property, value)");
        return r23;
    }

    public final Expected<String, None> setStyleLightProperty(String r22, String r32, Value r42) {
        kotlin.jvm.internal.l.g(r22, "id");
        kotlin.jvm.internal.l.g(r32, "property");
        kotlin.jvm.internal.l.g(r42, "value");
        Expected<String, None> r23 = this.map.setStyleLightProperty(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "map.setStyleLightProperty(id, property, value)");
        return r23;
    }

    public final Expected<String, None> setStyleLights(Value r22) {
        kotlin.jvm.internal.l.g(r22, "lights");
        Expected<String, None> r23 = this.map.setStyleLights(r22);
        kotlin.jvm.internal.l.f(r23, "map.setStyleLights(lights)");
        return r23;
    }

    public final Expected<String, None> setStyleProjection(Value r22) {
        kotlin.jvm.internal.l.g(r22, "properties");
        Expected<String, None> r23 = this.map.setStyleProjection(r22);
        kotlin.jvm.internal.l.f(r23, "map.setStyleProjection(properties)");
        return r23;
    }

    public final Expected<String, None> setStyleProjectionProperty(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "property");
        kotlin.jvm.internal.l.g(r32, "value");
        Expected<String, None> r23 = this.map.setStyleProjectionProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.setStyleProjectionProperty(property, value)");
        return r23;
    }

    public final Expected<String, None> setStyleSourceProperties(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "properties");
        Expected<String, None> r23 = this.map.setStyleSourceProperties(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.setStyleSourceProperties(sourceId, properties)");
        return r23;
    }

    public final Expected<String, None> setStyleSourceProperty(String r22, String r32, Value r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "property");
        kotlin.jvm.internal.l.g(r42, "value");
        Expected<String, None> r23 = this.map.setStyleSourceProperty(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "map.setStyleSourceProper…ourceId, property, value)");
        return r23;
    }

    public final Expected<String, None> setStyleTerrain(Value r22) {
        kotlin.jvm.internal.l.g(r22, "properties");
        Expected<String, None> r23 = this.map.setStyleTerrain(r22);
        kotlin.jvm.internal.l.f(r23, "map.setStyleTerrain(properties)");
        return r23;
    }

    public final Expected<String, None> setStyleTerrainProperty(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "property");
        kotlin.jvm.internal.l.g(r32, "value");
        Expected<String, None> r23 = this.map.setStyleTerrainProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.setStyleTerrainProperty(property, value)");
        return r23;
    }

    public final void setStyleTransition(TransitionOptions r22) {
        kotlin.jvm.internal.l.g(r22, "transitionOptions");
        this.map.setStyleTransition(r22);
    }

    public final void setStyleURI(String r22) {
        kotlin.jvm.internal.l.g(r22, "uri");
        this.map.setStyleURI(r22);
    }

    public final void setTileCacheBudget(TileCacheBudget r22) {
        this.map.setTileCacheBudget(r22);
    }

    public final void setUserAnimationInProgress(boolean r22) {
        this.map.setUserAnimationInProgress(r22);
    }

    public final Expected<String, None> setViewAnnotationAvoidLayers(HashSet<String> r22) {
        Expected<String, None> r23 = this.map.setViewAnnotationAvoidLayers(r22);
        kotlin.jvm.internal.l.f(r23, "map.setViewAnnotationAvoidLayers(layerIds)");
        return r23;
    }

    public final void setViewAnnotationPositionsUpdateListener(ViewAnnotationPositionsUpdateListener r22) {
        this.map.setViewAnnotationPositionsUpdateListener(r22);
    }

    public final void setViewportMode(ViewportMode r22) {
        kotlin.jvm.internal.l.g(r22, "viewportMode");
        this.map.setViewportMode(r22);
    }

    public final void startPerformanceStatisticsCollection(PerformanceStatisticsOptions r22, PerformanceStatisticsCallback r32) {
        kotlin.jvm.internal.l.g(r22, "options");
        kotlin.jvm.internal.l.g(r32, "callback");
        this.map.startPerformanceStatisticsCollection(r22, r32);
    }

    public final void stopPerformanceStatisticsCollection() {
        this.map.stopPerformanceStatisticsCollection();
    }

    public final boolean styleLayerExists(String r22) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        return this.map.styleLayerExists(r22);
    }

    public final boolean styleSourceExists(String r22) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        return this.map.styleSourceExists(r22);
    }

    public final Cancelable subscribe(MapLoadedCallback r22) {
        kotlin.jvm.internal.l.g(r22, "mapLoadedCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(mapLoadedCallback)");
        return r23;
    }

    public final List<CanonicalTileID> tileCover(TileCoverOptions r22, CameraOptions r32) {
        kotlin.jvm.internal.l.g(r22, "tileCoverOptions");
        List<CanonicalTileID> r23 = this.map.tileCover(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.tileCover(tileCoverOptions, cameraOptions)");
        return r23;
    }

    public final void triggerRepaint() {
        this.map.triggerRepaint();
    }

    public final Expected<String, None> updateStyleImageSourceImage(String r22, Image r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "image");
        Expected<String, None> r23 = this.map.updateStyleImageSourceImage(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.updateStyleImageSourceImage(sourceId, image)");
        return r23;
    }

    public final Expected<String, None> updateViewAnnotation(String r22, ViewAnnotationOptions r32) {
        kotlin.jvm.internal.l.g(r22, "identifier");
        kotlin.jvm.internal.l.g(r32, "options");
        Expected<String, None> r23 = this.map.updateViewAnnotation(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.updateViewAnnotation(identifier, options)");
        return r23;
    }

    public final void whenMapSizeReady(B5.a r22) {
        kotlin.jvm.internal.l.g(r22, "callback");
        if (this.sizeSet == false) goto L5;
        r22.invoke();
        return;
    L5:
        this.sizeSetCallbackList.add(r22);
    }

    public final CameraOptions cameraForCoordinates(List<Point> r22, CameraOptions r32, ScreenBox r42) {
        kotlin.jvm.internal.l.g(r22, "points");
        kotlin.jvm.internal.l.g(r32, "camera");
        kotlin.jvm.internal.l.g(r42, "box");
        CameraOptions r23 = this.map.cameraForCoordinates(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "map.cameraForCoordinates(points, camera, box)");
        return r23;
    }

    public final Cancelable getFeatureState(FeaturesetDescriptor r22, FeaturesetFeatureId r32, QueryFeatureStateCallback r42) {
        kotlin.jvm.internal.l.g(r22, "featureset");
        kotlin.jvm.internal.l.g(r32, "featureId");
        kotlin.jvm.internal.l.g(r42, "callback");
        Cancelable r23 = this.map.getFeatureState(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "map.getFeatureState(feat…set, featureId, callback)");
        return r23;
    }

    public final Cancelable queryRenderedFeatures(RenderedQueryGeometry r22, List<FeaturesetQueryTarget> r32, QueryRenderedFeaturesCallback r42) {
        kotlin.jvm.internal.l.g(r22, "geometry");
        kotlin.jvm.internal.l.g(r32, "targets");
        kotlin.jvm.internal.l.g(r42, "callback");
        Cancelable r23 = this.map.queryRenderedFeatures(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "map.queryRenderedFeature…metry, targets, callback)");
        return r23;
    }

    public final Cancelable removeFeatureState(FeaturesetDescriptor r22, FeaturesetFeatureId r32, String r42, FeatureStateOperationCallback r52) {
        kotlin.jvm.internal.l.g(r22, "featureset");
        kotlin.jvm.internal.l.g(r32, "featureId");
        kotlin.jvm.internal.l.g(r52, "callback");
        Cancelable r23 = this.map.removeFeatureState(r22, r32, r42, r52);
        kotlin.jvm.internal.l.f(r23, "map.removeFeatureState(f…reId, stateKey, callback)");
        return r23;
    }

    public final Cancelable resetFeatureStates(FeaturesetDescriptor r22, FeatureStateOperationCallback r32) {
        kotlin.jvm.internal.l.g(r22, "featureset");
        kotlin.jvm.internal.l.g(r32, "callback");
        Cancelable r23 = this.map.resetFeatureStates(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.resetFeatureStates(featureset, callback)");
        return r23;
    }

    public final void setCamera(FreeCameraOptions r22) {
        kotlin.jvm.internal.l.g(r22, "freeCameraOptions");
        this.map.setCamera(r22);
    }

    public final Cancelable setFeatureState(FeaturesetDescriptor r22, FeaturesetFeatureId r32, Value r42, FeatureStateOperationCallback r52) {
        kotlin.jvm.internal.l.g(r22, "featureset");
        kotlin.jvm.internal.l.g(r32, "featureId");
        kotlin.jvm.internal.l.g(r42, "state");
        kotlin.jvm.internal.l.g(r52, "callback");
        Cancelable r23 = this.map.setFeatureState(r22, r32, r42, r52);
        kotlin.jvm.internal.l.f(r23, "map.setFeatureState(feat…atureId, state, callback)");
        return r23;
    }

    public final Cancelable subscribe(MapIdleCallback r22) {
        kotlin.jvm.internal.l.g(r22, "onMapIdleListener");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(onMapIdleListener)");
        return r23;
    }

    public final Expected<String, CameraOptions> cameraForCoordinates(List<Point> r8, CameraOptions r9, EdgeInsets r10, Double r11, ScreenCoordinate r12) {
        kotlin.jvm.internal.l.g(r8, "points");
        kotlin.jvm.internal.l.g(r9, "camera");
        Expected<String, CameraOptions> r82 = this.map.cameraForCoordinates(r8, r9, r10, r11, r12);
        kotlin.jvm.internal.l.f(r82, "map.cameraForCoordinates…padding, maxZoom, offset)");
        return r82;
    }

    public final Cancelable subscribe(MapLoadingErrorCallback r22) {
        kotlin.jvm.internal.l.g(r22, "mapLoadingErrorCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(mapLoadingErrorCallback)");
        return r23;
    }

    public final Cancelable subscribe(StyleLoadedCallback r22) {
        kotlin.jvm.internal.l.g(r22, "styleLoadedCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(styleLoadedCallback)");
        return r23;
    }

    public final Cancelable subscribe(StyleDataLoadedCallback r22) {
        kotlin.jvm.internal.l.g(r22, "styleDataLoadedCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(styleDataLoadedCallback)");
        return r23;
    }

    public final Cancelable subscribe(SourceDataLoadedCallback r22) {
        kotlin.jvm.internal.l.g(r22, "sourceDataLoadedCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(sourceDataLoadedCallback)");
        return r23;
    }

    public final Cancelable subscribe(SourceAddedCallback r22) {
        kotlin.jvm.internal.l.g(r22, "sourceAddedCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(sourceAddedCallback)");
        return r23;
    }

    public final Cancelable subscribe(SourceRemovedCallback r22) {
        kotlin.jvm.internal.l.g(r22, "sourceRemovedCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(sourceRemovedCallback)");
        return r23;
    }

    public final Cancelable subscribe(StyleImageMissingCallback r22) {
        kotlin.jvm.internal.l.g(r22, "styleImageMissingCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(styleImageMissingCallback)");
        return r23;
    }

    public final Cancelable subscribe(StyleImageRemoveUnusedCallback r22) {
        kotlin.jvm.internal.l.g(r22, "styleImageRemoveUnusedCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(styleImageRemoveUnusedCallback)");
        return r23;
    }

    public final Cancelable subscribe(CameraChangedCallback r22) {
        kotlin.jvm.internal.l.g(r22, "cameraChangedCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(cameraChangedCallback)");
        return r23;
    }

    public final Cancelable subscribe(CameraChangedCoalescedCallback r22) {
        kotlin.jvm.internal.l.g(r22, "cameraChangedCoalescedCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(cameraChangedCoalescedCallback)");
        return r23;
    }

    public final Cancelable subscribe(RenderFrameStartedCallback r22) {
        kotlin.jvm.internal.l.g(r22, "renderFrameStartedCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(renderFrameStartedCallback)");
        return r23;
    }

    public final Cancelable subscribe(RenderFrameFinishedCallback r22) {
        kotlin.jvm.internal.l.g(r22, "renderFrameFinishedCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(renderFrameFinishedCallback)");
        return r23;
    }

    public final Cancelable subscribe(ResourceRequestCallback r22) {
        kotlin.jvm.internal.l.g(r22, "resourceRequestCallback");
        Cancelable r23 = this.map.subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(resourceRequestCallback)");
        return r23;
    }

    public final Cancelable subscribe(String r22, GenericEventCallback r32) {
        kotlin.jvm.internal.l.g(r22, "eventName");
        kotlin.jvm.internal.l.g(r32, "onGenericEventsListener");
        Cancelable r23 = this.map.subscribe(r22, r32);
        kotlin.jvm.internal.l.f(r23, "map.subscribe(eventName, onGenericEventsListener)");
        return r23;
    }
}
