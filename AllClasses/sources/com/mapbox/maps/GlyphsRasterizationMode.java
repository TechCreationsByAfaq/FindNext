package com.mapbox.maps;

/* loaded from: classes.dex */
public enum GlyphsRasterizationMode extends Enum<GlyphsRasterizationMode> {
    private static final /* synthetic */ GlyphsRasterizationMode[] $VALUES = null;
    public static final GlyphsRasterizationMode ALL_GLYPHS_RASTERIZED_LOCALLY = null;
    public static final GlyphsRasterizationMode IDEOGRAPHS_RASTERIZED_LOCALLY = null;
    public static final GlyphsRasterizationMode NO_GLYPHS_RASTERIZED_LOCALLY = null;

    private static /* synthetic */ GlyphsRasterizationMode[] $values() {
        return new GlyphsRasterizationMode[]{NO_GLYPHS_RASTERIZED_LOCALLY, IDEOGRAPHS_RASTERIZED_LOCALLY, ALL_GLYPHS_RASTERIZED_LOCALLY};
    }

    static {
        NO_GLYPHS_RASTERIZED_LOCALLY = new GlyphsRasterizationMode("NO_GLYPHS_RASTERIZED_LOCALLY", 0);
        IDEOGRAPHS_RASTERIZED_LOCALLY = new GlyphsRasterizationMode("IDEOGRAPHS_RASTERIZED_LOCALLY", 1);
        ALL_GLYPHS_RASTERIZED_LOCALLY = new GlyphsRasterizationMode("ALL_GLYPHS_RASTERIZED_LOCALLY", 2);
        $VALUES = $values();
    }

    GlyphsRasterizationMode(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static GlyphsRasterizationMode valueOf(String r12) {
        return (GlyphsRasterizationMode) Enum.valueOf(GlyphsRasterizationMode.class, r12);
    }

    public static GlyphsRasterizationMode[] values() {
        return (GlyphsRasterizationMode[]) $VALUES.clone();
    }
}
