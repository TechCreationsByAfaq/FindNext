package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CustomLayerRenderParameters implements Serializable {
    private final double bearing;
    private final DepthRange depthRange;
    private final ElevationData elevationData;
    private final double fieldOfView;
    private final double height;
    private final double latitude;
    private final double longitude;
    private final double pitch;
    private final CustomLayerMapProjection projection;
    private final List<Double> projectionMatrix;
    private final List<CanonicalTileID> renderToTilesIDs;
    private final double width;
    private final double zoom;

    private CustomLayerRenderParameters(double r42, double r6, double r8, double r10, double r12, double r14, double r16, double r18, List<Double> r20, DepthRange r21, ElevationData r22, List<CanonicalTileID> r23, CustomLayerMapProjection r24) {
        this.width = r42;
        this.height = r6;
        this.latitude = r8;
        this.longitude = r10;
        this.zoom = r12;
        this.bearing = r14;
        this.pitch = r16;
        this.fieldOfView = r18;
        this.projectionMatrix = r20;
        this.depthRange = r21;
        this.elevationData = r22;
        this.renderToTilesIDs = r23;
        this.projection = r24;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L50:
        return false;
    L8:
        if (CustomLayerRenderParameters.class != r7.getClass()) goto L50;
        CustomLayerRenderParameters r72 = (CustomLayerRenderParameters) r7;
        if (Double.compare(this.width, r72.width) == 0) goto L14;
        return false;
    L14:
        if (Double.compare(this.height, r72.height) == 0) goto L17;
        return false;
    L17:
        if (Double.compare(this.latitude, r72.latitude) == 0) goto L20;
        return false;
    L20:
        if (Double.compare(this.longitude, r72.longitude) == 0) goto L23;
        return false;
    L23:
        if (Double.compare(this.zoom, r72.zoom) == 0) goto L26;
        return false;
    L26:
        if (Double.compare(this.bearing, r72.bearing) == 0) goto L29;
        return false;
    L29:
        if (Double.compare(this.pitch, r72.pitch) == 0) goto L32;
        return false;
    L32:
        if (Double.compare(this.fieldOfView, r72.fieldOfView) == 0) goto L35;
        return false;
    L35:
        if (Objects.equals(this.projectionMatrix, r72.projectionMatrix) == true) goto L38;
        return false;
    L38:
        if (Objects.equals(this.depthRange, r72.depthRange) == true) goto L41;
        return false;
    L41:
        if (Objects.equals(this.elevationData, r72.elevationData) == true) goto L44;
        return false;
    L44:
        if (Objects.equals(this.renderToTilesIDs, r72.renderToTilesIDs) == true) goto L47;
        return false;
    L47:
        if (Objects.equals(this.projection, r72.projection) == true) goto L49;
        return false;
    L49:
        return true;
    }

    public double getBearing() {
        return this.bearing;
    }

    public DepthRange getDepthRange() {
        return this.depthRange;
    }

    public ElevationData getElevationData() {
        return this.elevationData;
    }

    public double getFieldOfView() {
        return this.fieldOfView;
    }

    public double getHeight() {
        return this.height;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public double getPitch() {
        return this.pitch;
    }

    public CustomLayerMapProjection getProjection() {
        return this.projection;
    }

    public List<Double> getProjectionMatrix() {
        return this.projectionMatrix;
    }

    public List<CanonicalTileID> getRenderToTilesIDs() {
        return this.renderToTilesIDs;
    }

    public double getWidth() {
        return this.width;
    }

    public double getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Double.valueOf(this.width), Double.valueOf(this.height), Double.valueOf(this.latitude), Double.valueOf(this.longitude), Double.valueOf(this.zoom), Double.valueOf(this.bearing), Double.valueOf(this.pitch), Double.valueOf(this.fieldOfView), this.projectionMatrix, this.depthRange, this.elevationData, this.renderToTilesIDs, this.projection});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[width: ");
        r.x(this.width, r02, ", height: ");
        r.x(this.height, r02, ", latitude: ");
        r.x(this.latitude, r02, ", longitude: ");
        r.x(this.longitude, r02, ", zoom: ");
        r.x(this.zoom, r02, ", bearing: ");
        r.x(this.bearing, r02, ", pitch: ");
        r.x(this.pitch, r02, ", fieldOfView: ");
        r.x(this.fieldOfView, r02, ", projectionMatrix: ");
        r02.append(RecordUtils.fieldToString(this.projectionMatrix));
        r02.append(", depthRange: ");
        r02.append(RecordUtils.fieldToString(this.depthRange));
        r02.append(", elevationData: ");
        r02.append(RecordUtils.fieldToString(this.elevationData));
        r02.append(", renderToTilesIDs: ");
        r02.append(RecordUtils.fieldToString(this.renderToTilesIDs));
        r02.append(", projection: ");
        r02.append(RecordUtils.fieldToString(this.projection));
        r02.append("]");
        return r02.toString();
    }

    @Deprecated
    public CustomLayerRenderParameters(double r42, double r6, double r8, double r10, double r12, double r14, double r16, double r18, List<Double> r20, DepthRange r21, ElevationData r22, CustomLayerMapProjection r23) {
        this.width = r42;
        this.height = r6;
        this.latitude = r8;
        this.longitude = r10;
        this.zoom = r12;
        this.bearing = r14;
        this.pitch = r16;
        this.fieldOfView = r18;
        this.projectionMatrix = r20;
        this.depthRange = r21;
        this.elevationData = r22;
        this.renderToTilesIDs = null;
        this.projection = r23;
    }
}
