package com.mapbox.maps;

/* loaded from: classes.dex */
public enum MapCenterAltitudeMode extends Enum<MapCenterAltitudeMode> {
    private static final /* synthetic */ MapCenterAltitudeMode[] $VALUES = null;
    public static final MapCenterAltitudeMode SEA = null;
    public static final MapCenterAltitudeMode TERRAIN = null;

    private static /* synthetic */ MapCenterAltitudeMode[] $values() {
        return new MapCenterAltitudeMode[]{TERRAIN, SEA};
    }

    static {
        TERRAIN = new MapCenterAltitudeMode("TERRAIN", 0);
        SEA = new MapCenterAltitudeMode("SEA", 1);
        $VALUES = $values();
    }

    MapCenterAltitudeMode(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static MapCenterAltitudeMode valueOf(String r12) {
        return (MapCenterAltitudeMode) Enum.valueOf(MapCenterAltitudeMode.class, r12);
    }

    public static MapCenterAltitudeMode[] values() {
        return (MapCenterAltitudeMode[]) $VALUES.clone();
    }
}
