package com.mapbox.maps;

import android.graphics.Bitmap;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class Style extends MapboxStyleManager {
    public static final Companion Companion = null;
    public static final String DARK = "mapbox://styles/mapbox/dark-v11";
    public static final String LIGHT = "mapbox://styles/mapbox/light-v11";
    public static final String MAPBOX_STREETS = "mapbox://styles/mapbox/streets-v12";
    public static final String OUTDOORS = "mapbox://styles/mapbox/outdoors-v12";
    public static final String SATELLITE = "mapbox://styles/mapbox/satellite-v9";
    public static final String SATELLITE_STREETS = "mapbox://styles/mapbox/satellite-streets-v12";
    public static final String STANDARD = "mapbox://styles/mapbox/standard";
    public static final String STANDARD_SATELLITE = "mapbox://styles/mapbox/standard-satellite";
    private static final String TAG = "Mbgl-Style";
    public static final String TRAFFIC_DAY = "mapbox://styles/mapbox/traffic-day-v2";
    public static final String TRAFFIC_NIGHT = "mapbox://styles/mapbox/traffic-night-v2";
    private volatile boolean isStyleValid;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f r12) {
            this();
        }

        private Companion() {
        }
    }

    public interface OnStyleLoaded {
        void onStyleLoaded(Style r12);
    }

    static {
        Companion = new Companion(null);
    }

    public Style(StyleManager r22, float r32, MapLoadingErrorDelegate r42) {
        kotlin.jvm.internal.l.g(r22, "styleManager");
        kotlin.jvm.internal.l.g(r42, "mapLoadingErrorDelegate");
        super(r22, r32, r42);
        this.isStyleValid = true;
    }

    private final void checkNativeStyle(String r32) {
        if (this.isStyleValid == true) goto L6;
        MapboxLogger.logW(TAG, "Style object (accessing " + r32 + ") should not be stored and used after MapView is destroyed or new style has been loaded.");
        return;
    }

    public static /* synthetic */ void getStyleSlots$annotations() {
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> addGeoJSONSourceFeatures(String r32, String r42, List<Feature> r52) {
        kotlin.jvm.internal.l.g(r32, "sourceId");
        kotlin.jvm.internal.l.g(r42, "dataId");
        kotlin.jvm.internal.l.g(r52, "features");
        if (this.isStyleValid == true) goto L6;
        MapboxLogger.logW(TAG, "Style object (accessing addGeoJSONSourceFeatures) should not be stored and used after MapView is destroyed or new style has been loaded.");
    L6:
        return super.addGeoJSONSourceFeatures(r32, r42, r52);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> addPersistentStyleCustomLayer(String r22, CustomLayerHost r32, LayerPosition r42) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "layerHost");
        checkNativeStyle("addPersistentStyleCustomLayer");
        return super.addPersistentStyleCustomLayer(r22, r32, r42);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> addPersistentStyleLayer(Value r22, LayerPosition r32) {
        kotlin.jvm.internal.l.g(r22, "properties");
        checkNativeStyle("addPersistentStyleLayer");
        return super.addPersistentStyleLayer(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> addStyleCustomGeometrySource(String r22, CustomGeometrySourceOptions r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "options");
        checkNativeStyle("addStyleCustomGeometrySource");
        return super.addStyleCustomGeometrySource(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> addStyleCustomLayer(String r22, CustomLayerHost r32, LayerPosition r42) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "layerHost");
        checkNativeStyle("addStyleCustomLayer");
        return super.addStyleCustomLayer(r22, r32, r42);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> addStyleCustomRasterSource(String r22, CustomRasterSourceOptions r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "options");
        checkNativeStyle("addStyleCustomRasterSource");
        return super.addStyleCustomRasterSource(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> addStyleImage(String r22, float r32, Image r42, boolean r52, List<ImageStretches> r6, List<ImageStretches> r7, ImageContent r8) {
        kotlin.jvm.internal.l.g(r22, "imageId");
        kotlin.jvm.internal.l.g(r42, "image");
        kotlin.jvm.internal.l.g(r6, "stretchX");
        kotlin.jvm.internal.l.g(r7, "stretchY");
        checkNativeStyle("addStyleImage");
        return super.addStyleImage(r22, r32, r42, r52, r6, r7, r8);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> addStyleImportFromJSON(String r22, String r32, HashMap<String, Value> r42, ImportPosition r52) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "json");
        checkNativeStyle("addStyleImportFromJSON");
        return super.addStyleImportFromJSON(r22, r32, r42, r52);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> addStyleImportFromURI(String r22, String r32, HashMap<String, Value> r42, ImportPosition r52) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "uri");
        checkNativeStyle("addStyleImportFromURI");
        return super.addStyleImportFromURI(r22, r32, r42, r52);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> addStyleLayer(Value r22, LayerPosition r32) {
        kotlin.jvm.internal.l.g(r22, "parameters");
        checkNativeStyle("addStyleLayer");
        return super.addStyleLayer(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> addStyleModel(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "modelId");
        kotlin.jvm.internal.l.g(r32, "modelUri");
        checkNativeStyle("addStyleModel");
        return super.addStyleModel(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> addStyleSource(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "properties");
        checkNativeStyle("addStyleSource");
        return super.addStyleSource(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public List<FeaturesetDescriptor> getFeaturesets() {
        checkNativeStyle("getFeaturesets");
        return super.getFeaturesets();
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public StylePropertyValue getStyleAtmosphereProperty(String r22) {
        kotlin.jvm.internal.l.g(r22, "property");
        checkNativeStyle("getStyleAtmosphereProperty");
        return super.getStyleAtmosphereProperty(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public CameraOptions getStyleDefaultCamera() {
        checkNativeStyle("getStyleDefaultCamera");
        return super.getStyleDefaultCamera();
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public String getStyleGlyphURL() {
        checkNativeStyle("getStyleGlyphURL");
        return super.getStyleGlyphURL();
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Image getStyleImage(String r22) {
        kotlin.jvm.internal.l.g(r22, "imageId");
        checkNativeStyle("getStyleImage");
        return super.getStyleImage(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, HashMap<String, StylePropertyValue>> getStyleImportConfigProperties(String r22) {
        kotlin.jvm.internal.l.g(r22, "importId");
        checkNativeStyle("getStyleImportConfigProperties");
        return super.getStyleImportConfigProperties(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, StylePropertyValue> getStyleImportConfigProperty(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "config");
        checkNativeStyle("getStyleImportConfigProperty");
        return super.getStyleImportConfigProperty(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, Value> getStyleImportSchema(String r22) {
        kotlin.jvm.internal.l.g(r22, "importId");
        checkNativeStyle("getStyleImportSchema");
        return super.getStyleImportSchema(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public List<StyleObjectInfo> getStyleImports() {
        checkNativeStyle("getStyleImports");
        return super.getStyleImports();
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public String getStyleJSON() {
        checkNativeStyle("getStyleJSON");
        return super.getStyleJSON();
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, Value> getStyleLayerProperties(String r22) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        checkNativeStyle("getStyleLayerProperties");
        return super.getStyleLayerProperties(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public StylePropertyValue getStyleLayerProperty(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "property");
        checkNativeStyle("getStyleLayerProperty");
        return super.getStyleLayerProperty(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public List<StyleObjectInfo> getStyleLayers() {
        checkNativeStyle("getStyleLayers");
        return super.getStyleLayers();
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public StylePropertyValue getStyleLightProperty(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "id");
        kotlin.jvm.internal.l.g(r32, "property");
        checkNativeStyle("getStyleLightProperty");
        return super.getStyleLightProperty(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public List<StyleObjectInfo> getStyleLights() {
        checkNativeStyle("getStyleLights");
        return super.getStyleLights();
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public StylePropertyValue getStyleProjectionProperty(String r22) {
        kotlin.jvm.internal.l.g(r22, "property");
        checkNativeStyle("getStyleProjectionProperty");
        return super.getStyleProjectionProperty(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public List<String> getStyleSlots() {
        checkNativeStyle("getStyleSlots");
        return super.getStyleSlots();
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, Value> getStyleSourceProperties(String r22) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        checkNativeStyle("getStyleSourceProperties");
        return super.getStyleSourceProperties(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public StylePropertyValue getStyleSourceProperty(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "property");
        checkNativeStyle("getStyleSourceProperty");
        return super.getStyleSourceProperty(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public List<StyleObjectInfo> getStyleSources() {
        checkNativeStyle("getStyleSources");
        return super.getStyleSources();
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public StylePropertyValue getStyleTerrainProperty(String r22) {
        kotlin.jvm.internal.l.g(r22, "property");
        checkNativeStyle("getStyleTerrainProperty");
        return super.getStyleTerrainProperty(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public TransitionOptions getStyleTransition() {
        checkNativeStyle("getStyleTransition");
        return super.getStyleTransition();
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public String getStyleURI() {
        checkNativeStyle("getStyleURI");
        return super.getStyleURI();
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public boolean hasStyleImage(String r22) {
        kotlin.jvm.internal.l.g(r22, "imageId");
        checkNativeStyle("hasStyleImage");
        return super.hasStyleImage(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public boolean hasStyleModel(String r22) {
        kotlin.jvm.internal.l.g(r22, "modelId");
        checkNativeStyle("hasStyleModel");
        return super.hasStyleModel(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> invalidateStyleCustomGeometrySourceRegion(String r22, CoordinateBounds r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "coordinateBounds");
        checkNativeStyle("invalidateStyleCustomGeometrySourceRegion");
        return super.invalidateStyleCustomGeometrySourceRegion(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> invalidateStyleCustomGeometrySourceTile(String r22, CanonicalTileID r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "tileId");
        checkNativeStyle("invalidateStyleCustomGeometrySourceTile");
        return super.invalidateStyleCustomGeometrySourceTile(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, Boolean> isStyleLayerPersistent(String r22) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        checkNativeStyle("isStyleLayerPersistent");
        return super.isStyleLayerPersistent(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public boolean isStyleLoaded() {
        checkNativeStyle("isStyleLoaded");
        return super.isStyleLoaded();
    }

    public final boolean isValid() {
        return this.isStyleValid;
    }

    public final void markInvalid$maps_sdk_release() {
        this.isStyleValid = false;
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> moveStyleImport(String r22, ImportPosition r32) {
        kotlin.jvm.internal.l.g(r22, "importId");
        checkNativeStyle("moveStyleImport");
        return super.moveStyleImport(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> moveStyleLayer(String r22, LayerPosition r32) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        checkNativeStyle("moveStyleLayer");
        return super.moveStyleLayer(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> removeGeoJSONSourceFeatures(String r32, String r42, List<String> r52) {
        kotlin.jvm.internal.l.g(r32, "sourceId");
        kotlin.jvm.internal.l.g(r42, "dataId");
        kotlin.jvm.internal.l.g(r52, "featureIds");
        if (this.isStyleValid == true) goto L6;
        MapboxLogger.logW(TAG, "Style object (accessing removeGeoJSONSourceFeatures) should not be stored and used after MapView is destroyed or new style has been loaded.");
    L6:
        return super.removeGeoJSONSourceFeatures(r32, r42, r52);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> removeStyleImage(String r22) {
        kotlin.jvm.internal.l.g(r22, "imageId");
        checkNativeStyle("removeStyleImage");
        return super.removeStyleImage(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> removeStyleImport(String r22) {
        kotlin.jvm.internal.l.g(r22, "importId");
        checkNativeStyle("removeStyleImport");
        return super.removeStyleImport(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> removeStyleLayer(String r22) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        checkNativeStyle("removeStyleLayer");
        return super.removeStyleLayer(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> removeStyleModel(String r22) {
        kotlin.jvm.internal.l.g(r22, "modelId");
        checkNativeStyle("removeStyleModel");
        return super.removeStyleModel(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> removeStyleSource(String r22) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        checkNativeStyle("removeStyleSource");
        return super.removeStyleSource(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setImportColorTheme(String r22, ColorTheme r32) {
        kotlin.jvm.internal.l.g(r22, "importId");
        checkNativeStyle("setImportColorTheme");
        return super.setImportColorTheme(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleAtmosphere(Value r22) {
        kotlin.jvm.internal.l.g(r22, "properties");
        checkNativeStyle("setStyleAtmosphere");
        return super.setStyleAtmosphere(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleAtmosphereProperty(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "property");
        kotlin.jvm.internal.l.g(r32, "value");
        checkNativeStyle("setStyleAtmosphereProperty");
        return super.setStyleAtmosphereProperty(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleColorTheme(ColorTheme r22) {
        checkNativeStyle("setStyleColorTheme");
        return super.setStyleColorTheme(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleCustomGeometrySourceTileData(String r22, CanonicalTileID r32, List<Feature> r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "tileId");
        kotlin.jvm.internal.l.g(r42, "featureCollection");
        checkNativeStyle("setStyleCustomGeometrySourceTileData");
        return super.setStyleCustomGeometrySourceTileData(r22, r32, r42);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleCustomRasterSourceTileData(String r22, List<CustomRasterSourceTileData> r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "tiles");
        checkNativeStyle("setStyleCustomRasterSourceTileData");
        return super.setStyleCustomRasterSourceTileData(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleGeoJSONSourceData(String r32, String r42, GeoJSONSourceData r52) {
        kotlin.jvm.internal.l.g(r32, "sourceId");
        kotlin.jvm.internal.l.g(r42, "dataId");
        kotlin.jvm.internal.l.g(r52, "data");
        if (this.isStyleValid == true) goto L6;
        MapboxLogger.logW(TAG, "Style object (accessing setStyleGeoJSONSourceData) should not be stored and used after MapView is destroyed or new style has been loaded.");
    L6:
        return super.setStyleGeoJSONSourceData(r32, r42, r52);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public void setStyleGlyphURL(String r22) {
        kotlin.jvm.internal.l.g(r22, "url");
        checkNativeStyle("setStyleGlyphURL");
        super.setStyleGlyphURL(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleImportConfigProperties(String r22, HashMap<String, Value> r32) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "configs");
        checkNativeStyle("setStyleImportConfigProperties");
        return super.setStyleImportConfigProperties(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleImportConfigProperty(String r22, String r32, Value r42) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "config");
        kotlin.jvm.internal.l.g(r42, "value");
        checkNativeStyle("setStyleImportConfigProperty");
        return super.setStyleImportConfigProperty(r22, r32, r42);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleLayerProperties(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "properties");
        checkNativeStyle("setStyleLayerProperties");
        return super.setStyleLayerProperties(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleLayerProperty(String r22, String r32, Value r42) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "property");
        kotlin.jvm.internal.l.g(r42, "value");
        checkNativeStyle("setStyleLayerProperty");
        return super.setStyleLayerProperty(r22, r32, r42);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleLightProperty(String r22, String r32, Value r42) {
        kotlin.jvm.internal.l.g(r22, "id");
        kotlin.jvm.internal.l.g(r32, "property");
        kotlin.jvm.internal.l.g(r42, "value");
        checkNativeStyle("setStyleLightProperty");
        return super.setStyleLightProperty(r22, r32, r42);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleLights(Value r22) {
        kotlin.jvm.internal.l.g(r22, "lights");
        checkNativeStyle("setStyleLights");
        return super.setStyleLights(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleProjection(Value r22) {
        kotlin.jvm.internal.l.g(r22, "properties");
        checkNativeStyle("setStyleProjection");
        return super.setStyleProjection(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleProjectionProperty(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "property");
        kotlin.jvm.internal.l.g(r32, "value");
        checkNativeStyle("setStyleProjectionProperty");
        return super.setStyleProjectionProperty(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleSourceProperties(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "properties");
        checkNativeStyle("setStyleSourceProperties");
        return super.setStyleSourceProperties(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleSourceProperty(String r22, String r32, Value r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "property");
        kotlin.jvm.internal.l.g(r42, "value");
        checkNativeStyle("setStyleSourceProperty");
        return super.setStyleSourceProperty(r22, r32, r42);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleTerrain(Value r22) {
        kotlin.jvm.internal.l.g(r22, "properties");
        checkNativeStyle("setStyleTerrain");
        return super.setStyleTerrain(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleTerrainProperty(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "property");
        kotlin.jvm.internal.l.g(r32, "value");
        checkNativeStyle("setStyleTerrainProperty");
        return super.setStyleTerrainProperty(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public void setStyleTransition(TransitionOptions r22) {
        kotlin.jvm.internal.l.g(r22, "transitionOptions");
        checkNativeStyle("setStyleTransition");
        super.setStyleTransition(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public boolean styleLayerExists(String r22) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        checkNativeStyle("styleLayerExists");
        return super.styleLayerExists(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public boolean styleSourceExists(String r22) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        checkNativeStyle("styleSourceExists");
        return super.styleSourceExists(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> updateGeoJSONSourceFeatures(String r32, String r42, List<Feature> r52) {
        kotlin.jvm.internal.l.g(r32, "sourceId");
        kotlin.jvm.internal.l.g(r42, "dataId");
        kotlin.jvm.internal.l.g(r52, "features");
        if (this.isStyleValid == true) goto L6;
        MapboxLogger.logW(TAG, "Style object (accessing updateGeoJSONSourceFeatures) should not be stored and used after MapView is destroyed or new style has been loaded.");
    L6:
        return super.updateGeoJSONSourceFeatures(r32, r42, r52);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> updateStyleImageSourceImage(String r22, Image r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "image");
        checkNativeStyle("updateStyleImageSourceImage");
        return super.updateStyleImageSourceImage(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> updateStyleImportWithJSON(String r22, String r32, HashMap<String, Value> r42) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "json");
        checkNativeStyle("updateStyleImportWithJSON");
        return super.updateStyleImportWithJSON(r22, r32, r42);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> updateStyleImportWithURI(String r22, String r32, HashMap<String, Value> r42) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "uri");
        checkNativeStyle("updateStyleImportWithURI");
        return super.updateStyleImportWithURI(r22, r32, r42);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setImportColorTheme(String r22, Bitmap r32) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "bitmap");
        checkNativeStyle("setImportColorTheme");
        return super.setImportColorTheme(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleColorTheme(Bitmap r22) {
        kotlin.jvm.internal.l.g(r22, "bitmap");
        checkNativeStyle("setStyleColorTheme");
        return super.setStyleColorTheme(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setImportColorTheme(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "base64");
        checkNativeStyle("setImportColorTheme");
        return super.setImportColorTheme(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleColorTheme(String r22) {
        kotlin.jvm.internal.l.g(r22, "base64");
        checkNativeStyle("setStyleColorTheme");
        return super.setStyleColorTheme(r22);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setImportColorTheme(String r22, Image r32) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "image");
        checkNativeStyle("setImportColorTheme");
        return super.setImportColorTheme(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxStyleManager
    public Expected<String, None> setStyleColorTheme(Image r22) {
        kotlin.jvm.internal.l.g(r22, "image");
        checkNativeStyle("setStyleColorTheme");
        return super.setStyleColorTheme(r22);
    }
}
