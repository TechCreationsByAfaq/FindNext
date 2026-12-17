package com.mapbox.maps;

/* loaded from: classes.dex */
public enum SourceDataLoadedType extends Enum<SourceDataLoadedType> {
    private static final /* synthetic */ SourceDataLoadedType[] $VALUES = null;
    public static final SourceDataLoadedType METADATA = null;
    public static final SourceDataLoadedType TILE = null;
    private String str;

    private static /* synthetic */ SourceDataLoadedType[] $values() {
        return new SourceDataLoadedType[]{METADATA, TILE};
    }

    static {
        METADATA = new SourceDataLoadedType("METADATA", 0, "Metadata");
        TILE = new SourceDataLoadedType("TILE", 1, "Tile");
        $VALUES = $values();
    }

    SourceDataLoadedType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static SourceDataLoadedType valueOf(String r12) {
        return (SourceDataLoadedType) Enum.valueOf(SourceDataLoadedType.class, r12);
    }

    public static SourceDataLoadedType[] values() {
        return (SourceDataLoadedType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
