package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class PerFrameRenderingStatistics implements Serializable {
    private final DurationStatistics shadowMapDurationStatistics;
    private final List<GroupPerformanceStatistics> topRenderGroups;
    private final List<GroupPerformanceStatistics> topRenderLayers;
    private final DurationStatistics uploadDurationStatistics;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public PerFrameRenderingStatistics(List<GroupPerformanceStatistics> r12, List<GroupPerformanceStatistics> r22, DurationStatistics r32, DurationStatistics r42) {
        this.topRenderGroups = r12;
        this.topRenderLayers = r22;
        this.shadowMapDurationStatistics = r32;
        this.uploadDurationStatistics = r42;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L23:
        return false;
    L8:
        if (PerFrameRenderingStatistics.class != r52.getClass()) goto L23;
        PerFrameRenderingStatistics r53 = (PerFrameRenderingStatistics) r52;
        if (Objects.equals(this.topRenderGroups, r53.topRenderGroups) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.topRenderLayers, r53.topRenderLayers) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.shadowMapDurationStatistics, r53.shadowMapDurationStatistics) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.uploadDurationStatistics, r53.uploadDurationStatistics) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public DurationStatistics getShadowMapDurationStatistics() {
        return this.shadowMapDurationStatistics;
    }

    public List<GroupPerformanceStatistics> getTopRenderGroups() {
        return this.topRenderGroups;
    }

    public List<GroupPerformanceStatistics> getTopRenderLayers() {
        return this.topRenderLayers;
    }

    public DurationStatistics getUploadDurationStatistics() {
        return this.uploadDurationStatistics;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.topRenderGroups, this.topRenderLayers, this.shadowMapDurationStatistics, this.uploadDurationStatistics});
    }

    public String toString() {
        return "[topRenderGroups: " + RecordUtils.fieldToString(this.topRenderGroups) + ", topRenderLayers: " + RecordUtils.fieldToString(this.topRenderLayers) + ", shadowMapDurationStatistics: " + RecordUtils.fieldToString(this.shadowMapDurationStatistics) + ", uploadDurationStatistics: " + RecordUtils.fieldToString(this.uploadDurationStatistics) + "]";
    }
}
