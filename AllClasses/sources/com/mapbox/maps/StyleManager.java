package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class StyleManager extends Observable {

    public static class StyleManagerPeerCleaner implements Runnable {
        private long peer;

        public StyleManagerPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            StyleManager.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public StyleManager(long r32) {
        super(0);
        setPeer(r32);
    }

    public static native void cleanNativePeer(long r02);

    public static native StylePropertyValue getStyleLayerPropertyDefaultValue(String r02, String r12);

    public static native StylePropertyValue getStyleSourcePropertyDefaultValue(String r02, String r12);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new StyleManagerPeerCleaner(r32));
    }

    public native Expected<String, None> addGeoJSONSourceFeatures(String r12, String r22, List<Feature> r32);

    public native Expected<String, None> addPersistentStyleCustomLayer(String r12, CustomLayerHost r22, LayerPosition r32);

    public native Expected<String, None> addPersistentStyleLayer(Value r12, LayerPosition r22);

    public native Expected<String, None> addStyleCustomGeometrySource(String r12, CustomGeometrySourceOptions r22);

    public native Expected<String, None> addStyleCustomLayer(String r12, CustomLayerHost r22, LayerPosition r32);

    public native Expected<String, None> addStyleCustomRasterSource(String r12, CustomRasterSourceOptions r22);

    public native Expected<String, None> addStyleImage(String r12, float r22, Image r32, boolean r42, List<ImageStretches> r52, List<ImageStretches> r6, ImageContent r7);

    public native Expected<String, None> addStyleImportFromJSON(String r12, String r22, HashMap<String, Value> r32, ImportPosition r42);

    public native Expected<String, None> addStyleImportFromURI(String r12, String r22, HashMap<String, Value> r32, ImportPosition r42);

    public native Expected<String, None> addStyleLayer(Value r12, LayerPosition r22);

    public native Expected<String, None> addStyleModel(String r12, String r22);

    public native Expected<String, None> addStyleSource(String r12, Value r22);

    public native void cancelStyleLoading();

    public native StylePropertyValue getStyleAtmosphereProperty(String r12);

    public native CameraOptions getStyleDefaultCamera();

    public native List<FeaturesetDescriptor> getStyleFeaturesets();

    public native String getStyleGlyphURL();

    public native Image getStyleImage(String r12);

    public native Expected<String, HashMap<String, StylePropertyValue>> getStyleImportConfigProperties(String r12);

    public native Expected<String, StylePropertyValue> getStyleImportConfigProperty(String r12, String r22);

    public native Expected<String, Value> getStyleImportSchema(String r12);

    public native List<StyleObjectInfo> getStyleImports();

    public native String getStyleJSON();

    public native Expected<String, Value> getStyleLayerProperties(String r12);

    public native StylePropertyValue getStyleLayerProperty(String r12, String r22);

    public native List<StyleObjectInfo> getStyleLayers();

    public native StylePropertyValue getStyleLightProperty(String r12, String r22);

    public native List<StyleObjectInfo> getStyleLights();

    public native StylePropertyValue getStyleProjectionProperty(String r12);

    public native StylePropertyValue getStyleRainProperty(String r12);

    public native List<String> getStyleSlots();

    public native StylePropertyValue getStyleSnowProperty(String r12);

    public native Expected<String, Value> getStyleSourceProperties(String r12);

    public native StylePropertyValue getStyleSourceProperty(String r12, String r22);

    public native List<StyleObjectInfo> getStyleSources();

    public native StylePropertyValue getStyleTerrainProperty(String r12);

    public native TransitionOptions getStyleTransition();

    public native String getStyleURI();

    public native boolean hasStyleImage(String r12);

    public native boolean hasStyleModel(String r12);

    public native Expected<String, None> invalidateStyleCustomGeometrySourceRegion(String r12, CoordinateBounds r22);

    public native Expected<String, None> invalidateStyleCustomGeometrySourceTile(String r12, CanonicalTileID r22);

    public native Expected<String, Boolean> isStyleLayerPersistent(String r12);

    public native boolean isStyleLoaded();

    public native boolean isStyleLoadingFinished();

    public native Expected<String, None> moveStyleImport(String r12, ImportPosition r22);

    public native Expected<String, None> moveStyleLayer(String r12, LayerPosition r22);

    public native Expected<String, None> removeGeoJSONSourceFeatures(String r12, String r22, List<String> r32);

    public native Expected<String, None> removeStyleImage(String r12);

    public native Expected<String, None> removeStyleImport(String r12);

    public native Expected<String, None> removeStyleLayer(String r12);

    public native Expected<String, None> removeStyleModel(String r12);

    public native Expected<String, None> removeStyleSource(String r12);

    public native Expected<String, None> removeStyleSourceUnchecked(String r12);

    public native Expected<String, None> setImportColorTheme(String r12, ColorTheme r22);

    public native void setInitialStyleColorTheme();

    public native Expected<String, None> setStyleAtmosphere(Value r12);

    public native Expected<String, None> setStyleAtmosphereProperty(String r12, Value r22);

    public native Expected<String, None> setStyleColorTheme(ColorTheme r12);

    public native Expected<String, None> setStyleCustomGeometrySourceTileData(String r12, CanonicalTileID r22, List<Feature> r32);

    public native Expected<String, None> setStyleCustomRasterSourceTileData(String r12, List<CustomRasterSourceTileData> r22);

    public native Expected<String, None> setStyleGeoJSONSourceData(String r12, String r22, GeoJSONSourceData r32);

    public native void setStyleGlyphURL(String r12);

    public native Expected<String, None> setStyleImportConfigProperties(String r12, HashMap<String, Value> r22);

    public native Expected<String, None> setStyleImportConfigProperty(String r12, String r22, Value r32);

    public native void setStyleJSON(String r12);

    public native void setStyleJSON(String r12, RuntimeStylingOptions r22);

    public native Expected<String, None> setStyleLayerProperties(String r12, Value r22);

    public native Cancelable setStyleLayerPropertiesAsync(String r12, Value r22, AsyncOperationResultCallback r32);

    public native Expected<String, None> setStyleLayerProperty(String r12, String r22, Value r32);

    public native Cancelable setStyleLayerPropertyAsync(String r12, String r22, Value r32, AsyncOperationResultCallback r42);

    public native Expected<String, None> setStyleLightProperty(String r12, String r22, Value r32);

    public native Expected<String, None> setStyleLights(Value r12);

    public native Expected<String, None> setStyleProjection(Value r12);

    public native Expected<String, None> setStyleProjectionProperty(String r12, Value r22);

    public native Expected<String, None> setStyleRain(Value r12);

    public native Expected<String, None> setStyleRainProperty(String r12, Value r22);

    public native Expected<String, None> setStyleSnow(Value r12);

    public native Expected<String, None> setStyleSnowProperty(String r12, Value r22);

    public native Expected<String, None> setStyleSourceProperties(String r12, Value r22);

    public native Expected<String, None> setStyleSourceProperty(String r12, String r22, Value r32);

    public native Expected<String, None> setStyleTerrain(Value r12);

    public native Expected<String, None> setStyleTerrainProperty(String r12, Value r22);

    public native void setStyleTransition(TransitionOptions r12);

    public native void setStyleURI(String r12);

    public native void setStyleURI(String r12, RuntimeStylingOptions r22);

    public native boolean styleLayerExists(String r12);

    public native boolean styleSourceExists(String r12);

    public native Expected<String, None> updateGeoJSONSourceFeatures(String r12, String r22, List<Feature> r32);

    public native Expected<String, None> updateStyleImageSourceImage(String r12, Image r22);

    public native Expected<String, None> updateStyleImportWithJSON(String r12, String r22, HashMap<String, Value> r32);

    public native Expected<String, None> updateStyleImportWithURI(String r12, String r22, HashMap<String, Value> r32);
}
