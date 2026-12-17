package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
class ViewAnnotationPositionDescriptor implements Serializable {
    private final ViewAnnotationAnchorConfig anchorConfig;
    private final Point anchorCoordinate;
    private final double height;
    private final String identifier;
    private final ScreenCoordinate leftTopCoordinate;
    private final double width;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ViewAnnotationPositionDescriptor(String r12, double r22, double r42, ScreenCoordinate r6, Point r7, ViewAnnotationAnchorConfig r8) {
        this.identifier = r12;
        this.width = r22;
        this.height = r42;
        this.leftTopCoordinate = r6;
        this.anchorCoordinate = r7;
        this.anchorConfig = r8;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L29:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L29;
        ViewAnnotationPositionDescriptor r72 = (ViewAnnotationPositionDescriptor) r7;
        if (Objects.equals(this.identifier, r72.identifier) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.width, r72.width) == true) goto L17;
        return false;
    L17:
        if (PartialEq.compare(this.height, r72.height) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.leftTopCoordinate, r72.leftTopCoordinate) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.anchorCoordinate, r72.anchorCoordinate) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.anchorConfig, r72.anchorConfig) == true) goto L28;
        return false;
    L28:
        return true;
    }

    public ViewAnnotationAnchorConfig getAnchorConfig() {
        return this.anchorConfig;
    }

    public Point getAnchorCoordinate() {
        return this.anchorCoordinate;
    }

    public double getHeight() {
        return this.height;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public ScreenCoordinate getLeftTopCoordinate() {
        return this.leftTopCoordinate;
    }

    public double getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.identifier, Double.valueOf(this.width), Double.valueOf(this.height), this.leftTopCoordinate, this.anchorCoordinate, this.anchorConfig});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[identifier: ");
        r.z(this.identifier, r02, ", width: ");
        r.x(this.width, r02, ", height: ");
        r.x(this.height, r02, ", leftTopCoordinate: ");
        r02.append(RecordUtils.fieldToString(this.leftTopCoordinate));
        r02.append(", anchorCoordinate: ");
        r02.append(RecordUtils.fieldToString(this.anchorCoordinate));
        r02.append(", anchorConfig: ");
        r02.append(RecordUtils.fieldToString(this.anchorConfig));
        r02.append("]");
        return r02.toString();
    }
}
