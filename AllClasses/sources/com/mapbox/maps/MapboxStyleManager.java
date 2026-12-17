package com.mapbox.maps;

import android.graphics.Bitmap;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Feature;
import java.util.HashMap;
import java.util.List;
import p5.C1553s;

/* loaded from: classes.dex */
public class MapboxStyleManager {
    private final MapLoadingErrorDelegate mapLoadingErrorDelegate;
    private final float pixelRatio;
    private final StyleManager styleManager;

    public MapboxStyleManager(StyleManager r22, float r32, MapLoadingErrorDelegate r42) {
        kotlin.jvm.internal.l.g(r22, "styleManager");
        kotlin.jvm.internal.l.g(r42, "mapLoadingErrorDelegate");
        this.styleManager = r22;
        this.pixelRatio = r32;
        this.mapLoadingErrorDelegate = r42;
    }

    public static /* synthetic */ void getStyleSlots$annotations() {
    }

    public Expected<String, None> addGeoJSONSourceFeatures(String r22, String r32, List<Feature> r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "dataId");
        kotlin.jvm.internal.l.g(r42, "features");
        Expected<String, None> r23 = this.styleManager.addGeoJSONSourceFeatures(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.addGeoJSONS…urceId, dataId, features)");
        return r23;
    }

    public final Expected<String, None> addImage(String r10, Image r11, boolean r12) {
        kotlin.jvm.internal.l.g(r10, "imageId");
        kotlin.jvm.internal.l.g(r11, "image");
        float r32 = this.pixelRatio;
        C1553s r7 = C1553s.f14914a;
        return addStyleImage(r10, r32, r11, r12, r7, r7, null);
    }

    public Expected<String, None> addPersistentStyleCustomLayer(String r22, CustomLayerHost r32, LayerPosition r42) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "layerHost");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.addPersistentStyleCustomLayer(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.addPersiste…layerHost, layerPosition)");
        return r23;
    }

    public Expected<String, None> addPersistentStyleLayer(Value r22, LayerPosition r32) {
        kotlin.jvm.internal.l.g(r22, "properties");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.addPersistentStyleLayer(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.addPersiste…roperties, layerPosition)");
        return r23;
    }

    public Expected<String, None> addStyleCustomGeometrySource(String r22, CustomGeometrySourceOptions r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "options");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.addStyleCustomGeometrySource(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.addStyleCus…Source(sourceId, options)");
        return r23;
    }

    public Expected<String, None> addStyleCustomLayer(String r22, CustomLayerHost r32, LayerPosition r42) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "layerHost");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.addStyleCustomLayer(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.addStyleCus…layerHost, layerPosition)");
        return r23;
    }

    public Expected<String, None> addStyleCustomRasterSource(String r22, CustomRasterSourceOptions r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "options");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.addStyleCustomRasterSource(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.addStyleCus…Source(sourceId, options)");
        return r23;
    }

    public Expected<String, None> addStyleImage(String r10, float r11, Image r12, boolean r13, List<ImageStretches> r14, List<ImageStretches> r15, ImageContent r16) {
        kotlin.jvm.internal.l.g(r10, "imageId");
        kotlin.jvm.internal.l.g(r12, "image");
        kotlin.jvm.internal.l.g(r14, "stretchX");
        kotlin.jvm.internal.l.g(r15, "stretchY");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r17 = this.styleManager.addStyleImage(r10, r11, r12, r13, r14, r15, r16);
        kotlin.jvm.internal.l.f(r17, "styleManager.addStyleIma…etchX, stretchY, content)");
        return r17;
    }

    public Expected<String, None> addStyleImportFromJSON(String r22, String r32, HashMap<String, Value> r42, ImportPosition r52) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "json");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.addStyleImportFromJSON(r22, r32, r42, r52);
        kotlin.jvm.internal.l.f(r23, "styleManager.addStyleImp…, config, importPosition)");
        return r23;
    }

    public Expected<String, None> addStyleImportFromURI(String r22, String r32, HashMap<String, Value> r42, ImportPosition r52) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "uri");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.addStyleImportFromURI(r22, r32, r42, r52);
        kotlin.jvm.internal.l.f(r23, "styleManager.addStyleImp…, config, importPosition)");
        return r23;
    }

    public Expected<String, None> addStyleLayer(Value r22, LayerPosition r32) {
        kotlin.jvm.internal.l.g(r22, "parameters");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.addStyleLayer(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.addStyleLayer(parameters, position)");
        return r23;
    }

    public Expected<String, None> addStyleModel(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "modelId");
        kotlin.jvm.internal.l.g(r32, "modelUri");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.addStyleModel(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.addStyleModel(modelId, modelUri)");
        return r23;
    }

    public Expected<String, None> addStyleSource(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "properties");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.addStyleSource(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.addStyleSource(sourceId, properties)");
        return r23;
    }

    public List<FeaturesetDescriptor> getFeaturesets() {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        List<FeaturesetDescriptor> r02 = this.styleManager.getStyleFeaturesets();
        kotlin.jvm.internal.l.f(r02, "styleManager.styleFeaturesets");
        return r02;
    }

    public final MapLoadingErrorDelegate getMapLoadingErrorDelegate() {
        return this.mapLoadingErrorDelegate;
    }

    public final float getPixelRatio() {
        return this.pixelRatio;
    }

    public StylePropertyValue getStyleAtmosphereProperty(String r22) {
        kotlin.jvm.internal.l.g(r22, "property");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        StylePropertyValue r23 = this.styleManager.getStyleAtmosphereProperty(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.getStyleAtmosphereProperty(property)");
        return r23;
    }

    public CameraOptions getStyleDefaultCamera() {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        CameraOptions r02 = this.styleManager.getStyleDefaultCamera();
        kotlin.jvm.internal.l.f(r02, "styleManager.styleDefaultCamera");
        return r02;
    }

    public String getStyleGlyphURL() {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        String r02 = this.styleManager.getStyleGlyphURL();
        kotlin.jvm.internal.l.f(r02, "styleManager.styleGlyphURL");
        return r02;
    }

    public Image getStyleImage(String r22) {
        kotlin.jvm.internal.l.g(r22, "imageId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        return this.styleManager.getStyleImage(r22);
    }

    public Expected<String, HashMap<String, StylePropertyValue>> getStyleImportConfigProperties(String r22) {
        kotlin.jvm.internal.l.g(r22, "importId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, HashMap<String, StylePropertyValue>> r23 = this.styleManager.getStyleImportConfigProperties(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.getStyleImp…onfigProperties(importId)");
        return r23;
    }

    public Expected<String, StylePropertyValue> getStyleImportConfigProperty(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "config");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, StylePropertyValue> r23 = this.styleManager.getStyleImportConfigProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.getStyleImp…roperty(importId, config)");
        return r23;
    }

    public Expected<String, Value> getStyleImportSchema(String r22) {
        kotlin.jvm.internal.l.g(r22, "importId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, Value> r23 = this.styleManager.getStyleImportSchema(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.getStyleImportSchema(importId)");
        return r23;
    }

    public List<StyleObjectInfo> getStyleImports() {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        List<StyleObjectInfo> r02 = this.styleManager.getStyleImports();
        kotlin.jvm.internal.l.f(r02, "styleManager.styleImports");
        return r02;
    }

    public String getStyleJSON() {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        String r02 = this.styleManager.getStyleJSON();
        kotlin.jvm.internal.l.f(r02, "styleManager.styleJSON");
        return r02;
    }

    public Expected<String, Value> getStyleLayerProperties(String r22) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, Value> r23 = this.styleManager.getStyleLayerProperties(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.getStyleLayerProperties(layerId)");
        return r23;
    }

    public StylePropertyValue getStyleLayerProperty(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "property");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        StylePropertyValue r23 = this.styleManager.getStyleLayerProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.getStyleLay…operty(layerId, property)");
        return r23;
    }

    public List<StyleObjectInfo> getStyleLayers() {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        List<StyleObjectInfo> r02 = this.styleManager.getStyleLayers();
        kotlin.jvm.internal.l.f(r02, "styleManager.styleLayers");
        return r02;
    }

    public StylePropertyValue getStyleLightProperty(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "id");
        kotlin.jvm.internal.l.g(r32, "property");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        StylePropertyValue r23 = this.styleManager.getStyleLightProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.getStyleLightProperty(id, property)");
        return r23;
    }

    public List<StyleObjectInfo> getStyleLights() {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        List<StyleObjectInfo> r02 = this.styleManager.getStyleLights();
        kotlin.jvm.internal.l.f(r02, "styleManager.styleLights");
        return r02;
    }

    public final StyleManager getStyleManager() {
        return this.styleManager;
    }

    public StylePropertyValue getStyleProjectionProperty(String r22) {
        kotlin.jvm.internal.l.g(r22, "property");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        StylePropertyValue r23 = this.styleManager.getStyleProjectionProperty(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.getStyleProjectionProperty(property)");
        return r23;
    }

    public final StylePropertyValue getStyleRainProperty(String r22) {
        kotlin.jvm.internal.l.g(r22, "property");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        StylePropertyValue r23 = this.styleManager.getStyleRainProperty(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.getStyleRainProperty(property)");
        return r23;
    }

    public List<String> getStyleSlots() {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        List<String> r02 = this.styleManager.getStyleSlots();
        kotlin.jvm.internal.l.f(r02, "styleManager.styleSlots");
        return r02;
    }

    public final StylePropertyValue getStyleSnowProperty(String r22) {
        kotlin.jvm.internal.l.g(r22, "property");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        StylePropertyValue r23 = this.styleManager.getStyleSnowProperty(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.getStyleSnowProperty(property)");
        return r23;
    }

    public Expected<String, Value> getStyleSourceProperties(String r22) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, Value> r23 = this.styleManager.getStyleSourceProperties(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.getStyleSourceProperties(sourceId)");
        return r23;
    }

    public StylePropertyValue getStyleSourceProperty(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "property");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        StylePropertyValue r23 = this.styleManager.getStyleSourceProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.getStyleSou…perty(sourceId, property)");
        return r23;
    }

    public List<StyleObjectInfo> getStyleSources() {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        List<StyleObjectInfo> r02 = this.styleManager.getStyleSources();
        kotlin.jvm.internal.l.f(r02, "styleManager.styleSources");
        return r02;
    }

    public StylePropertyValue getStyleTerrainProperty(String r22) {
        kotlin.jvm.internal.l.g(r22, "property");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        StylePropertyValue r23 = this.styleManager.getStyleTerrainProperty(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.getStyleTerrainProperty(property)");
        return r23;
    }

    public TransitionOptions getStyleTransition() {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        TransitionOptions r02 = this.styleManager.getStyleTransition();
        kotlin.jvm.internal.l.f(r02, "styleManager.styleTransition");
        return r02;
    }

    public String getStyleURI() {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        String r02 = this.styleManager.getStyleURI();
        kotlin.jvm.internal.l.f(r02, "styleManager.styleURI");
        return r02;
    }

    public boolean hasStyleImage(String r22) {
        kotlin.jvm.internal.l.g(r22, "imageId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        return this.styleManager.hasStyleImage(r22);
    }

    public boolean hasStyleModel(String r22) {
        kotlin.jvm.internal.l.g(r22, "modelId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        return this.styleManager.hasStyleModel(r22);
    }

    public Expected<String, None> invalidateStyleCustomGeometrySourceRegion(String r22, CoordinateBounds r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "coordinateBounds");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.invalidateStyleCustomGeometrySourceRegion(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.invalidateS…urceId, coordinateBounds)");
        return r23;
    }

    public Expected<String, None> invalidateStyleCustomGeometrySourceTile(String r22, CanonicalTileID r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "tileId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.invalidateStyleCustomGeometrySourceTile(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.invalidateS…rceTile(sourceId, tileId)");
        return r23;
    }

    public Expected<String, Boolean> isStyleLayerPersistent(String r22) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, Boolean> r23 = this.styleManager.isStyleLayerPersistent(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.isStyleLayerPersistent(layerId)");
        return r23;
    }

    public boolean isStyleLoaded() {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        return this.styleManager.isStyleLoaded();
    }

    public Expected<String, None> moveStyleImport(String r22, ImportPosition r32) {
        kotlin.jvm.internal.l.g(r22, "importId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.moveStyleImport(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.moveStyleIm…importId, importPosition)");
        return r23;
    }

    public Expected<String, None> moveStyleLayer(String r22, LayerPosition r32) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.moveStyleLayer(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.moveStyleLa…r(layerId, layerPosition)");
        return r23;
    }

    public Expected<String, None> removeGeoJSONSourceFeatures(String r22, String r32, List<String> r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "dataId");
        kotlin.jvm.internal.l.g(r42, "featureIds");
        Expected<String, None> r23 = this.styleManager.removeGeoJSONSourceFeatures(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.removeGeoJS…ceId, dataId, featureIds)");
        return r23;
    }

    public Expected<String, None> removeStyleImage(String r22) {
        kotlin.jvm.internal.l.g(r22, "imageId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.removeStyleImage(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.removeStyleImage(imageId)");
        return r23;
    }

    public Expected<String, None> removeStyleImport(String r22) {
        kotlin.jvm.internal.l.g(r22, "importId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.removeStyleImport(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.removeStyleImport(importId)");
        return r23;
    }

    public Expected<String, None> removeStyleLayer(String r22) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.removeStyleLayer(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.removeStyleLayer(layerId)");
        return r23;
    }

    public Expected<String, None> removeStyleModel(String r22) {
        kotlin.jvm.internal.l.g(r22, "modelId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.removeStyleModel(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.removeStyleModel(modelId)");
        return r23;
    }

    public Expected<String, None> removeStyleSource(String r22) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.removeStyleSource(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.removeStyleSource(sourceId)");
        return r23;
    }

    public Expected<String, None> removeStyleSourceUnchecked(String r22) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.removeStyleSourceUnchecked(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.removeStyleSourceUnchecked(sourceId)");
        return r23;
    }

    public Expected<String, None> setImportColorTheme(String r22, ColorTheme r32) {
        kotlin.jvm.internal.l.g(r22, "importId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setImportColorTheme(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.setImportCo…eme(importId, colorTheme)");
        return r23;
    }

    public void setInitialStyleColorTheme() {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        this.styleManager.setInitialStyleColorTheme();
    }

    public Expected<String, None> setStyleAtmosphere(Value r22) {
        kotlin.jvm.internal.l.g(r22, "properties");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleAtmosphere(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleAtmosphere(properties)");
        return r23;
    }

    public Expected<String, None> setStyleAtmosphereProperty(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "property");
        kotlin.jvm.internal.l.g(r32, "value");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleAtmosphereProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleAtm…Property(property, value)");
        return r23;
    }

    public Expected<String, None> setStyleColorTheme(ColorTheme r22) {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleColorTheme(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleColorTheme(colorTheme)");
        return r23;
    }

    public Expected<String, None> setStyleCustomGeometrySourceTileData(String r22, CanonicalTileID r32, List<Feature> r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "tileId");
        kotlin.jvm.internal.l.g(r42, "featureCollection");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleCustomGeometrySourceTileData(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleCus…ileId, featureCollection)");
        return r23;
    }

    public Expected<String, None> setStyleCustomRasterSourceTileData(String r22, List<CustomRasterSourceTileData> r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "tiles");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleCustomRasterSourceTileData(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleCus…TileData(sourceId, tiles)");
        return r23;
    }

    public Expected<String, None> setStyleGeoJSONSourceData(String r22, String r32, GeoJSONSourceData r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "dataId");
        kotlin.jvm.internal.l.g(r42, "data");
        Expected<String, None> r23 = this.styleManager.setStyleGeoJSONSourceData(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleGeo…a(sourceId, dataId, data)");
        return r23;
    }

    public void setStyleGlyphURL(String r22) {
        kotlin.jvm.internal.l.g(r22, "url");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        this.styleManager.setStyleGlyphURL(r22);
    }

    public Expected<String, None> setStyleImportConfigProperties(String r22, HashMap<String, Value> r32) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "configs");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleImportConfigProperties(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleImp…erties(importId, configs)");
        return r23;
    }

    public Expected<String, None> setStyleImportConfigProperty(String r22, String r32, Value r42) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "config");
        kotlin.jvm.internal.l.g(r42, "value");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleImportConfigProperty(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleImp…(importId, config, value)");
        return r23;
    }

    public Expected<String, None> setStyleLayerProperties(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "properties");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleLayerProperties(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleLay…ties(layerId, properties)");
        return r23;
    }

    public Cancelable setStyleLayerPropertiesAsync(String r22, Value r32, AsyncOperationResultCallback r42) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "properties");
        kotlin.jvm.internal.l.g(r42, "callback");
        Cancelable r23 = this.styleManager.setStyleLayerPropertiesAsync(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleLay…Id, properties, callback)");
        return r23;
    }

    public Expected<String, None> setStyleLayerProperty(String r22, String r32, Value r42) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "property");
        kotlin.jvm.internal.l.g(r42, "value");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleLayerProperty(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleLay…layerId, property, value)");
        return r23;
    }

    public Cancelable setStyleLayerPropertyAsync(String r22, String r32, Value r42, AsyncOperationResultCallback r52) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        kotlin.jvm.internal.l.g(r32, "property");
        kotlin.jvm.internal.l.g(r42, "value");
        kotlin.jvm.internal.l.g(r52, "callback");
        Cancelable r23 = this.styleManager.setStyleLayerPropertyAsync(r22, r32, r42, r52);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleLay…roperty, value, callback)");
        return r23;
    }

    public Expected<String, None> setStyleLightProperty(String r22, String r32, Value r42) {
        kotlin.jvm.internal.l.g(r22, "id");
        kotlin.jvm.internal.l.g(r32, "property");
        kotlin.jvm.internal.l.g(r42, "value");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleLightProperty(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleLig…erty(id, property, value)");
        return r23;
    }

    public Expected<String, None> setStyleLights(Value r22) {
        kotlin.jvm.internal.l.g(r22, "lights");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleLights(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleLights(lights)");
        return r23;
    }

    public Expected<String, None> setStyleProjection(Value r22) {
        kotlin.jvm.internal.l.g(r22, "properties");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleProjection(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleProjection(properties)");
        return r23;
    }

    public Expected<String, None> setStyleProjectionProperty(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "property");
        kotlin.jvm.internal.l.g(r32, "value");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleProjectionProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStylePro…Property(property, value)");
        return r23;
    }

    public final Expected<String, None> setStyleRain(Value r22) {
        kotlin.jvm.internal.l.g(r22, "properties");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleRain(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleRain(properties)");
        return r23;
    }

    public final Expected<String, None> setStyleRainProperty(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "property");
        kotlin.jvm.internal.l.g(r32, "value");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleRainProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleRainProperty(property, value)");
        return r23;
    }

    public Expected<String, None> setStyleSnow(Value r22) {
        kotlin.jvm.internal.l.g(r22, "properties");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleSnow(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleSnow(properties)");
        return r23;
    }

    public Expected<String, None> setStyleSnowProperty(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "property");
        kotlin.jvm.internal.l.g(r32, "value");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleSnowProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleSnowProperty(property, value)");
        return r23;
    }

    public Expected<String, None> setStyleSourceProperties(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "properties");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleSourceProperties(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleSou…ies(sourceId, properties)");
        return r23;
    }

    public Expected<String, None> setStyleSourceProperty(String r22, String r32, Value r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "property");
        kotlin.jvm.internal.l.g(r42, "value");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleSourceProperty(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleSou…ourceId, property, value)");
        return r23;
    }

    public Expected<String, None> setStyleTerrain(Value r22) {
        kotlin.jvm.internal.l.g(r22, "properties");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleTerrain(r22);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleTerrain(properties)");
        return r23;
    }

    public Expected<String, None> setStyleTerrainProperty(String r22, Value r32) {
        kotlin.jvm.internal.l.g(r22, "property");
        kotlin.jvm.internal.l.g(r32, "value");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.setStyleTerrainProperty(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.setStyleTer…Property(property, value)");
        return r23;
    }

    public void setStyleTransition(TransitionOptions r22) {
        kotlin.jvm.internal.l.g(r22, "transitionOptions");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        this.styleManager.setStyleTransition(r22);
    }

    public boolean styleLayerExists(String r22) {
        kotlin.jvm.internal.l.g(r22, "layerId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        return this.styleManager.styleLayerExists(r22);
    }

    public boolean styleSourceExists(String r22) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        return this.styleManager.styleSourceExists(r22);
    }

    public Expected<String, None> updateGeoJSONSourceFeatures(String r22, String r32, List<Feature> r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "dataId");
        kotlin.jvm.internal.l.g(r42, "features");
        Expected<String, None> r23 = this.styleManager.updateGeoJSONSourceFeatures(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.updateGeoJS…urceId, dataId, features)");
        return r23;
    }

    public Expected<String, None> updateStyleImageSourceImage(String r22, Image r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "image");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.updateStyleImageSourceImage(r22, r32);
        kotlin.jvm.internal.l.f(r23, "styleManager.updateStyle…rceImage(sourceId, image)");
        return r23;
    }

    public Expected<String, None> updateStyleImportWithJSON(String r22, String r32, HashMap<String, Value> r42) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "json");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.updateStyleImportWithJSON(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.updateStyle…ortId, json, config\n    )");
        return r23;
    }

    public Expected<String, None> updateStyleImportWithURI(String r22, String r32, HashMap<String, Value> r42) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "uri");
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        Expected<String, None> r23 = this.styleManager.updateStyleImportWithURI(r22, r32, r42);
        kotlin.jvm.internal.l.f(r23, "styleManager.updateStyle…RI(importId, uri, config)");
        return r23;
    }

    public final Expected<String, None> addImage(String r22, Image r32) {
        kotlin.jvm.internal.l.g(r22, "imageId");
        kotlin.jvm.internal.l.g(r32, "image");
        return addImage(r22, r32, false);
    }

    public final Expected<String, None> addImage(String r22, Bitmap r32, boolean r42) {
        kotlin.jvm.internal.l.g(r22, "imageId");
        kotlin.jvm.internal.l.g(r32, "bitmap");
        return addImage(r22, ExtensionUtils.toMapboxImage(r32), r42);
    }

    public Expected<String, None> setImportColorTheme(String r32, String r42) {
        kotlin.jvm.internal.l.g(r32, "importId");
        kotlin.jvm.internal.l.g(r42, "base64");
        return setImportColorTheme(r32, ColorTheme.valueOf(new StylePropertyValue(Value.valueOf(r42), StylePropertyValueKind.CONSTANT)));
    }

    public Expected<String, None> setStyleColorTheme(String r32) {
        kotlin.jvm.internal.l.g(r32, "base64");
        return setStyleColorTheme(ColorTheme.valueOf(new StylePropertyValue(Value.valueOf(r32), StylePropertyValueKind.CONSTANT)));
    }

    public final Expected<String, None> addImage(String r22, Bitmap r32) {
        kotlin.jvm.internal.l.g(r22, "imageId");
        kotlin.jvm.internal.l.g(r32, "bitmap");
        return addImage(r22, r32, false);
    }

    public Expected<String, None> setImportColorTheme(String r22, Bitmap r32) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "bitmap");
        return setImportColorTheme(r22, ColorTheme.valueOf(ExtensionUtils.toMapboxImage(r32)));
    }

    public Expected<String, None> setStyleColorTheme(Bitmap r22) {
        kotlin.jvm.internal.l.g(r22, "bitmap");
        return setStyleColorTheme(ColorTheme.valueOf(ExtensionUtils.toMapboxImage(r22)));
    }

    public Expected<String, None> setImportColorTheme(String r22, Image r32) {
        kotlin.jvm.internal.l.g(r22, "importId");
        kotlin.jvm.internal.l.g(r32, "image");
        return setImportColorTheme(r22, ColorTheme.valueOf(r32));
    }

    public Expected<String, None> setStyleColorTheme(Image r22) {
        kotlin.jvm.internal.l.g(r22, "image");
        return setStyleColorTheme(ColorTheme.valueOf(r22));
    }
}
