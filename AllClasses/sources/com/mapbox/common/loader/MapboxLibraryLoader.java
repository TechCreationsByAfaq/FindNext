package com.mapbox.common.loader;

import com.mapbox.common.module.LibraryLoader;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapboxLibraryLoader implements LibraryLoader {
    public static final MapboxLibraryLoader INSTANCE = null;

    static {
        INSTANCE = new MapboxLibraryLoader();
    }

    private MapboxLibraryLoader() {
    }

    @Override // com.mapbox.common.module.LibraryLoader
    public void load(String r22) {
        l.g(r22, "libraryName");
        System.loadLibrary(r22);
    }
}
