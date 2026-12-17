package com.mapbox.maps;

import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ImageContent implements Serializable {
    private final float bottom;
    private final float left;
    private final float right;
    private final float top;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ImageContent(float r12, float r22, float r32, float r42) {
        this.left = r12;
        this.top = r22;
        this.right = r32;
        this.bottom = r42;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L23:
        return false;
    L8:
        if (ImageContent.class != r52.getClass()) goto L23;
        ImageContent r53 = (ImageContent) r52;
        if (PartialEq.compare(this.left, r53.left) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.top, r53.top) == true) goto L17;
        return false;
    L17:
        if (PartialEq.compare(this.right, r53.right) == true) goto L20;
        return false;
    L20:
        if (PartialEq.compare(this.bottom, r53.bottom) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public float getBottom() {
        return this.bottom;
    }

    public float getLeft() {
        return this.left;
    }

    public float getRight() {
        return this.right;
    }

    public float getTop() {
        return this.top;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Float.valueOf(this.left), Float.valueOf(this.top), Float.valueOf(this.right), Float.valueOf(this.bottom)});
    }

    public String toString() {
        return "[left: " + RecordUtils.fieldToString(Float.valueOf(this.left)) + ", top: " + RecordUtils.fieldToString(Float.valueOf(this.top)) + ", right: " + RecordUtils.fieldToString(Float.valueOf(this.right)) + ", bottom: " + RecordUtils.fieldToString(Float.valueOf(this.bottom)) + "]";
    }
}
