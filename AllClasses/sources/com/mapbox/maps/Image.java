package com.mapbox.maps;

import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Image implements Serializable {
    private final DataRef data;
    private final int height;
    private final int width;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public Image(int r12, int r22, DataRef r32) {
        this.width = r12;
        this.height = r22;
        this.data = r32;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (Image.class != r52.getClass()) goto L20;
        Image r53 = (Image) r52;
        if (this.width == r53.width) goto L14;
        return false;
    L14:
        if (this.height == r53.height) goto L17;
        return false;
    L17:
        if (Objects.equals(this.data, r53.data) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public DataRef getData() {
        return this.data;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height), this.data});
    }

    public String toString() {
        return "[width: " + RecordUtils.fieldToString(Integer.valueOf(this.width)) + ", height: " + RecordUtils.fieldToString(Integer.valueOf(this.height)) + ", data: " + RecordUtils.fieldToString(this.data) + "]";
    }
}
