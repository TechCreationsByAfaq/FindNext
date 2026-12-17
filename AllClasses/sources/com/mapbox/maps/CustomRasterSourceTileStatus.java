package com.mapbox.maps;

/* loaded from: classes.dex */
public enum CustomRasterSourceTileStatus extends Enum<CustomRasterSourceTileStatus> {
    private static final /* synthetic */ CustomRasterSourceTileStatus[] $VALUES = null;
    public static final CustomRasterSourceTileStatus NOT_NEEDED = null;
    public static final CustomRasterSourceTileStatus OPTIONAL = null;
    public static final CustomRasterSourceTileStatus REQUIRED = null;

    private static /* synthetic */ CustomRasterSourceTileStatus[] $values() {
        return new CustomRasterSourceTileStatus[]{REQUIRED, OPTIONAL, NOT_NEEDED};
    }

    static {
        REQUIRED = new CustomRasterSourceTileStatus("REQUIRED", 0);
        OPTIONAL = new CustomRasterSourceTileStatus("OPTIONAL", 1);
        NOT_NEEDED = new CustomRasterSourceTileStatus("NOT_NEEDED", 2);
        $VALUES = $values();
    }

    CustomRasterSourceTileStatus(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static CustomRasterSourceTileStatus valueOf(String r12) {
        return (CustomRasterSourceTileStatus) Enum.valueOf(CustomRasterSourceTileStatus.class, r12);
    }

    public static CustomRasterSourceTileStatus[] values() {
        return (CustomRasterSourceTileStatus[]) $VALUES.clone();
    }
}
