package com.mapbox.maps.loader;

import W1.b;
import android.content.Context;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;
import com.mapbox.common.core.module.CommonSingletonModuleProvider;
import com.mapbox.maps.MapboxConstants;
import com.mapbox.maps.assets.AssetManagerProvider;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class MapboxMapsInitializerImpl implements b {
    public MapboxMapsInitializerImpl() {
    }

    @Override // W1.b
    public /* bridge */ /* synthetic */ Object create(Context r12) {
        return create(r12);
    }

    @Override // W1.b
    public List<Class<? extends b>> dependencies() {
        ArrayList r02 = new ArrayList();
        r02.add(MapboxSDKCommonInitializerImpl.class);
        return r02;
    }

    @Override // W1.b
    public MapboxMaps create(Context r32) {
        CommonSingletonModuleProvider.INSTANCE.getLoaderInstance().load(MapboxConstants.MAP_SHARED_LIBRARY_NAME);
        new AssetManagerProvider().initialize(r32.getAssets());
        return MapboxMaps.INSTANCE;
    }
}
