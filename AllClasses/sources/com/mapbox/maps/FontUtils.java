package com.mapbox.maps;

import android.graphics.Typeface;
import android.util.Log;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class FontUtils {
    private static final String DEFAULT_FONT = "sans-serif";
    private static final List<String> DEFAULT_FONT_STACKS = null;
    public static final FontUtils INSTANCE = null;
    private static final String TAG = "Mbgl-FontUtils";
    private static final String TYPEFACE_FONTMAP_FIELD_NAME = "sSystemFontMap";

    static {
        INSTANCE = new FontUtils();
        DEFAULT_FONT_STACKS = AbstractC1546l.e0(new String[]{DEFAULT_FONT, "serif", "monospace"});
    }

    private FontUtils() {
    }

    private final List<String> getDeviceFonts() {
        ArrayList r02 = new ArrayList();
        Typeface r12 = Typeface.create(Typeface.DEFAULT, 0);     // Catch: Exception -> L5
        Field r22 = Typeface.class.getDeclaredField(TYPEFACE_FONTMAP_FIELD_NAME);     // Catch: Exception -> L5
        kotlin.jvm.internal.l.f(r22, "Typeface::class.java.get…EFACE_FONTMAP_FIELD_NAME)");     // Catch: Exception -> L5
        r22.setAccessible(true);     // Catch: Exception -> L5
        Object r13 = r22.get(r12);     // Catch: Exception -> L5
        kotlin.jvm.internal.l.e(r13, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, android.graphics.Typeface>");     // Catch: Exception -> L5
        r02.addAll(((java.util.Map) r13).keySet());     // Catch: Exception -> L5
    L7:
        return r02;
    L5:
        e = move-exception;
        Log.e(TAG, "Couldn't load fonts from Typeface: " + e);
        goto L7
    }

    public final String extractValidFont(String r32) {
        List<String> r02 = getDeviceFonts();
        if (r02 != null) goto L5;
    L6:
        r02 = DEFAULT_FONT_STACKS;
    L7:
        if (r32 != null) goto L9;
    L11:
        Log.i(TAG, "Couldn't map font family for local ideograph, using sans-serif instead");
        return DEFAULT_FONT;
    L9:
        if (r02.contains(r32) == false) goto L11;
        return r32;
    L5:
        if (r02.isEmpty() == false) goto L7;
        goto L6
    }
}
