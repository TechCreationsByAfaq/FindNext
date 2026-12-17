package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CumulativeRenderingStatistics implements Serializable {
    private final Long drawCalls;
    private final Long fboSwitchCount;
    private final Long graphicsPrograms;
    private final Double graphicsProgramsCreationTimeMillis;
    private final Long textureBytes;
    private final Long vertexBytes;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public CumulativeRenderingStatistics(Long r12, Long r22, Long r32, Long r42, Double r52, Long r6) {
        this.drawCalls = r12;
        this.textureBytes = r22;
        this.vertexBytes = r32;
        this.graphicsPrograms = r42;
        this.graphicsProgramsCreationTimeMillis = r52;
        this.fboSwitchCount = r6;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L29:
        return false;
    L8:
        if (CumulativeRenderingStatistics.class != r52.getClass()) goto L29;
        CumulativeRenderingStatistics r53 = (CumulativeRenderingStatistics) r52;
        if (Objects.equals(this.drawCalls, r53.drawCalls) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.textureBytes, r53.textureBytes) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.vertexBytes, r53.vertexBytes) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.graphicsPrograms, r53.graphicsPrograms) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.graphicsProgramsCreationTimeMillis, r53.graphicsProgramsCreationTimeMillis) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.fboSwitchCount, r53.fboSwitchCount) == true) goto L28;
        return false;
    L28:
        return true;
    }

    public Long getDrawCalls() {
        return this.drawCalls;
    }

    public Long getFboSwitchCount() {
        return this.fboSwitchCount;
    }

    public Long getGraphicsPrograms() {
        return this.graphicsPrograms;
    }

    public Double getGraphicsProgramsCreationTimeMillis() {
        return this.graphicsProgramsCreationTimeMillis;
    }

    public Long getTextureBytes() {
        return this.textureBytes;
    }

    public Long getVertexBytes() {
        return this.vertexBytes;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.drawCalls, this.textureBytes, this.vertexBytes, this.graphicsPrograms, this.graphicsProgramsCreationTimeMillis, this.fboSwitchCount});
    }

    public String toString() {
        return "[drawCalls: " + RecordUtils.fieldToString(this.drawCalls) + ", textureBytes: " + RecordUtils.fieldToString(this.textureBytes) + ", vertexBytes: " + RecordUtils.fieldToString(this.vertexBytes) + ", graphicsPrograms: " + RecordUtils.fieldToString(this.graphicsPrograms) + ", graphicsProgramsCreationTimeMillis: " + RecordUtils.fieldToString(this.graphicsProgramsCreationTimeMillis) + ", fboSwitchCount: " + RecordUtils.fieldToString(this.fboSwitchCount) + "]";
    }
}
