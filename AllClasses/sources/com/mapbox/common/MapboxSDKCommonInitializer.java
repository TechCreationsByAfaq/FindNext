package com.mapbox.common;

/* loaded from: classes.dex */
public final class MapboxSDKCommonInitializer extends BaseMapboxInitializer<MapboxSDKCommon> {
    private final Class<MapboxSDKCommonInitializerImpl> initializerClass;

    public MapboxSDKCommonInitializer() {
        this.initializerClass = MapboxSDKCommonInitializerImpl.class;
    }

    @Override // com.mapbox.common.BaseMapboxInitializer
    public Class<MapboxSDKCommonInitializerImpl> getInitializerClass() {
        return this.initializerClass;
    }
}
