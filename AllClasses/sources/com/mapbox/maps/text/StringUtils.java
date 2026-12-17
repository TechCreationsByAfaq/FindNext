package com.mapbox.maps.text;

import java.text.Normalizer;

/* loaded from: classes.dex */
class StringUtils {
    public StringUtils() {
    }

    public static String unaccent(String r22) {
        return Normalizer.normalize(r22, Normalizer.Form.NFD).replaceAll("(\\p{InCombiningDiacriticalMarks}|\\p{InCombiningDiacriticalMarksForSymbols}|\\p{InCombiningDiacriticalMarksSupplement})+", "");
    }
}
