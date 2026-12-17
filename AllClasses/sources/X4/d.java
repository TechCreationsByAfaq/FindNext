package x4;

import com.mapbox.maps.TileCacheBudget;

/* loaded from: classes.dex */
public abstract /* synthetic */ class d {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f16989a = null;

    static {
        int[] r02 = new int[TileCacheBudget.Type.values().length];
        r02[TileCacheBudget.Type.TILE_CACHE_BUDGET_IN_MEGABYTES.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
    L9:
        r02[TileCacheBudget.Type.TILE_CACHE_BUDGET_IN_TILES.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
    L5:
        f16989a = r02;
    }
}
