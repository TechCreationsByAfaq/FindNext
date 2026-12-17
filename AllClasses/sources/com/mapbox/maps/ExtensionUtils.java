package com.mapbox.maps;

import android.graphics.Bitmap;
import com.mapbox.bindgen.DataRef;
import com.mapbox.maps.CameraOptions;

/* loaded from: classes.dex */
public final class ExtensionUtils {
    public static final CameraOptions toCameraOptions(CameraState r22) {
        kotlin.jvm.internal.l.g(r22, "<this>");
        return toCameraOptions$default(r22, null, 1, null);
    }

    public static /* synthetic */ CameraOptions toCameraOptions$default(CameraState r02, ScreenCoordinate r12, int r22, Object r32) {
        if ((r22 & 1) == 0) goto L6;
        r12 = null;
    L6:
        return toCameraOptions(r02, r12);
    }

    public static final Image toMapboxImage(Bitmap r32) {
        kotlin.jvm.internal.l.g(r32, "<this>");
        if (r32.getConfig() != Bitmap.Config.ARGB_8888) goto L7;
        DataRef r02 = DataRef.allocateNative(r32.getByteCount());
        r32.copyPixelsToBuffer(r02.getBuffer());
        return new Image(r32.getWidth(), r32.getHeight(), r02);
    L7:
        throw new IllegalArgumentException("Only ARGB_8888 bitmap config is supported!");
    }

    public static final CameraOptions toCameraOptions(CameraState r22, ScreenCoordinate r32) {
        kotlin.jvm.internal.l.g(r22, "<this>");
        if (r32 == null) goto L5;
        CameraOptions r23 = new CameraOptions.Builder().anchor(r32).padding(r22.getPadding()).zoom(Double.valueOf(r22.getZoom())).pitch(Double.valueOf(r22.getPitch())).bearing(Double.valueOf(r22.getBearing())).build();
        kotlin.jvm.internal.l.f(r23, "{\n    CameraOptions.Buil…aring)\n      .build()\n  }");
        return r23;
    L5:
        CameraOptions r24 = new CameraOptions.Builder().center(r22.getCenter()).padding(r22.getPadding()).zoom(Double.valueOf(r22.getZoom())).pitch(Double.valueOf(r22.getPitch())).bearing(Double.valueOf(r22.getBearing())).build();
        kotlin.jvm.internal.l.f(r24, "toCameraOptions");
        return r24;
    }
}
