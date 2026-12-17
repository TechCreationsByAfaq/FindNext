package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ViewAnnotationAnchorConfig implements Serializable {
    private final ViewAnnotationAnchor anchor;
    private final double offsetX;
    private final double offsetY;

    /* renamed from: com.mapbox.maps.ViewAnnotationAnchorConfig$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private ViewAnnotationAnchor anchor;
        private double offsetX;
        private double offsetY;

        public Builder() {
        }

        public Builder anchor(ViewAnnotationAnchor r12) {
            this.anchor = r12;
            return this;
        }

        public ViewAnnotationAnchorConfig build() {
            if (this.anchor == null) goto L7;
            return new ViewAnnotationAnchorConfig(this.anchor, this.offsetX, this.offsetY, null);
        L7:
            throw new NullPointerException("anchor shouldn't be null");
        }

        public Builder offsetX(double r12) {
            this.offsetX = r12;
            return this;
        }

        public Builder offsetY(double r12) {
            this.offsetY = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ ViewAnnotationAnchorConfig(ViewAnnotationAnchor r12, double r22, double r42, AnonymousClass1 r6) {
        this(r12, r22, r42);
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L20:
        return false;
    L8:
        if (ViewAnnotationAnchorConfig.class != r7.getClass()) goto L20;
        ViewAnnotationAnchorConfig r72 = (ViewAnnotationAnchorConfig) r7;
        if (Objects.equals(this.anchor, r72.anchor) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.offsetX, r72.offsetX) == true) goto L17;
        return false;
    L17:
        if (PartialEq.compare(this.offsetY, r72.offsetY) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public ViewAnnotationAnchor getAnchor() {
        return this.anchor;
    }

    public double getOffsetX() {
        return this.offsetX;
    }

    public double getOffsetY() {
        return this.offsetY;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.anchor, Double.valueOf(this.offsetX), Double.valueOf(this.offsetY)});
    }

    public Builder toBuilder() {
        return new Builder().anchor(this.anchor).offsetX(this.offsetX).offsetY(this.offsetY);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[anchor: ");
        r02.append(RecordUtils.fieldToString(this.anchor));
        r02.append(", offsetX: ");
        r.x(this.offsetX, r02, ", offsetY: ");
        r02.append(RecordUtils.fieldToString(Double.valueOf(this.offsetY)));
        r02.append("]");
        return r02.toString();
    }

    private ViewAnnotationAnchorConfig(ViewAnnotationAnchor r12, double r22, double r42) {
        this.anchor = r12;
        this.offsetX = r22;
        this.offsetY = r42;
    }
}
