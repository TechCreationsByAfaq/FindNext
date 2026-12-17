package com.mapbox.maps;

/* loaded from: classes.dex */
public class TileCacheBudget {
    private Type type;
    private Object value;

    public enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type TILE_CACHE_BUDGET_IN_MEGABYTES = null;
        public static final Type TILE_CACHE_BUDGET_IN_TILES = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{TILE_CACHE_BUDGET_IN_MEGABYTES, TILE_CACHE_BUDGET_IN_TILES};
        }

        static {
            TILE_CACHE_BUDGET_IN_MEGABYTES = new Type("TILE_CACHE_BUDGET_IN_MEGABYTES", 0);
            TILE_CACHE_BUDGET_IN_TILES = new Type("TILE_CACHE_BUDGET_IN_TILES", 1);
            $VALUES = $values();
        }

        Type(String r12, int r22) {
        }

        public static Type valueOf(String r12) {
            return (Type) Enum.valueOf(Type.class, r12);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public TileCacheBudget(TileCacheBudgetInMegabytes r22) {
        this.type = Type.TILE_CACHE_BUDGET_IN_MEGABYTES;
        this.value = r22;
    }

    public static TileCacheBudget valueOf(TileCacheBudgetInMegabytes r12) {
        return new TileCacheBudget(r12);
    }

    public TileCacheBudgetInMegabytes getTileCacheBudgetInMegabytes() {
        if (isTileCacheBudgetInMegabytes() == false) goto L7;
        return (TileCacheBudgetInMegabytes) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (TileCacheBudgetInMegabytes)");
    }

    public TileCacheBudgetInTiles getTileCacheBudgetInTiles() {
        if (isTileCacheBudgetInTiles() == false) goto L7;
        return (TileCacheBudgetInTiles) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (TileCacheBudgetInTiles)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isTileCacheBudgetInMegabytes() {
        if (this.type != Type.TILE_CACHE_BUDGET_IN_MEGABYTES) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isTileCacheBudgetInTiles() {
        if (this.type != Type.TILE_CACHE_BUDGET_IN_TILES) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public static TileCacheBudget valueOf(TileCacheBudgetInTiles r12) {
        return new TileCacheBudget(r12);
    }

    public TileCacheBudget(TileCacheBudgetInTiles r22) {
        this.type = Type.TILE_CACHE_BUDGET_IN_TILES;
        this.value = r22;
    }
}
