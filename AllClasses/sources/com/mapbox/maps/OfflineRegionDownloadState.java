package com.mapbox.maps;

@Deprecated
/* loaded from: classes.dex */
public enum OfflineRegionDownloadState extends Enum<OfflineRegionDownloadState> {
    private static final /* synthetic */ OfflineRegionDownloadState[] $VALUES = null;
    public static final OfflineRegionDownloadState ACTIVE = null;
    public static final OfflineRegionDownloadState INACTIVE = null;

    private static /* synthetic */ OfflineRegionDownloadState[] $values() {
        return new OfflineRegionDownloadState[]{INACTIVE, ACTIVE};
    }

    static {
        INACTIVE = new OfflineRegionDownloadState("INACTIVE", 0);
        ACTIVE = new OfflineRegionDownloadState("ACTIVE", 1);
        $VALUES = $values();
    }

    OfflineRegionDownloadState(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static OfflineRegionDownloadState valueOf(String r12) {
        return (OfflineRegionDownloadState) Enum.valueOf(OfflineRegionDownloadState.class, r12);
    }

    public static OfflineRegionDownloadState[] values() {
        return (OfflineRegionDownloadState[]) $VALUES.clone();
    }
}
