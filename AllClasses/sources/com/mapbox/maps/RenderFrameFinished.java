package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class RenderFrameFinished implements Serializable {
    private final boolean needsRepaint;
    private final boolean placementChanged;
    private final RenderModeType renderMode;
    private final EventTimeInterval timeInterval;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public RenderFrameFinished(RenderModeType r12, boolean r22, boolean r32, EventTimeInterval r42) {
        this.renderMode = r12;
        this.needsRepaint = r22;
        this.placementChanged = r32;
        this.timeInterval = r42;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L23:
        return false;
    L8:
        if (RenderFrameFinished.class != r52.getClass()) goto L23;
        RenderFrameFinished r53 = (RenderFrameFinished) r52;
        if (Objects.equals(this.renderMode, r53.renderMode) == true) goto L14;
        return false;
    L14:
        if (this.needsRepaint == r53.needsRepaint) goto L17;
        return false;
    L17:
        if (this.placementChanged == r53.placementChanged) goto L20;
        return false;
    L20:
        if (Objects.equals(this.timeInterval, r53.timeInterval) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public boolean getNeedsRepaint() {
        return this.needsRepaint;
    }

    public boolean getPlacementChanged() {
        return this.placementChanged;
    }

    public RenderModeType getRenderMode() {
        return this.renderMode;
    }

    public EventTimeInterval getTimeInterval() {
        return this.timeInterval;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.renderMode, Boolean.valueOf(this.needsRepaint), Boolean.valueOf(this.placementChanged), this.timeInterval});
    }

    public String toString() {
        return "[renderMode: " + RecordUtils.fieldToString(this.renderMode) + ", needsRepaint: " + RecordUtils.fieldToString(Boolean.valueOf(this.needsRepaint)) + ", placementChanged: " + RecordUtils.fieldToString(Boolean.valueOf(this.placementChanged)) + ", timeInterval: " + RecordUtils.fieldToString(this.timeInterval) + "]";
    }
}
