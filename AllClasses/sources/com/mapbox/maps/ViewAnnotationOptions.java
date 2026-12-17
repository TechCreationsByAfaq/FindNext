package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ViewAnnotationOptions implements Serializable {
    private final Boolean allowOverlap;
    private final Boolean allowOverlapWithPuck;
    private final Boolean allowZElevate;
    private final AnnotatedFeature annotatedFeature;
    private final Double height;
    private final Boolean ignoreCameraPadding;
    private final Float maxZoom;
    private final Float minZoom;
    private final Long priority;
    private final Boolean selected;
    private final List<ViewAnnotationAnchorConfig> variableAnchors;
    private final Boolean visible;
    private final Double width;

    /* renamed from: com.mapbox.maps.ViewAnnotationOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Boolean allowOverlap;
        private Boolean allowOverlapWithPuck;
        private Boolean allowZElevate;
        private AnnotatedFeature annotatedFeature;
        private Double height;
        private Boolean ignoreCameraPadding;
        private Float maxZoom;
        private Float minZoom;
        private Long priority;
        private Boolean selected;
        private List<ViewAnnotationAnchorConfig> variableAnchors;
        private Boolean visible;
        private Double width;

        public Builder() {
        }

        public Builder allowOverlap(Boolean r12) {
            this.allowOverlap = r12;
            return this;
        }

        public Builder allowOverlapWithPuck(Boolean r12) {
            this.allowOverlapWithPuck = r12;
            return this;
        }

        public Builder allowZElevate(Boolean r12) {
            this.allowZElevate = r12;
            return this;
        }

        public Builder annotatedFeature(AnnotatedFeature r12) {
            this.annotatedFeature = r12;
            return this;
        }

        public ViewAnnotationOptions build() {
            return new ViewAnnotationOptions(this.annotatedFeature, this.width, this.height, this.allowOverlap, this.allowOverlapWithPuck, this.allowZElevate, this.visible, this.variableAnchors, this.selected, this.priority, this.ignoreCameraPadding, this.minZoom, this.maxZoom, null);
        }

        public Builder height(Double r12) {
            this.height = r12;
            return this;
        }

        public Builder ignoreCameraPadding(Boolean r12) {
            this.ignoreCameraPadding = r12;
            return this;
        }

        public Builder maxZoom(Float r12) {
            this.maxZoom = r12;
            return this;
        }

        public Builder minZoom(Float r12) {
            this.minZoom = r12;
            return this;
        }

        public Builder priority(Long r12) {
            this.priority = r12;
            return this;
        }

        @Deprecated
        public Builder selected(Boolean r12) {
            this.selected = r12;
            return this;
        }

        public Builder variableAnchors(List<ViewAnnotationAnchorConfig> r12) {
            this.variableAnchors = r12;
            return this;
        }

        public Builder visible(Boolean r12) {
            this.visible = r12;
            return this;
        }

        public Builder width(Double r12) {
            this.width = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ ViewAnnotationOptions(AnnotatedFeature r12, Double r22, Double r32, Boolean r42, Boolean r52, Boolean r6, Boolean r7, List r8, Boolean r9, Long r10, Boolean r11, Float r122, Float r13, AnonymousClass1 r14) {
        this(r12, r22, r32, r42, r52, r6, r7, r8, r9, r10, r11, r122, r13);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L50:
        return false;
    L8:
        if (ViewAnnotationOptions.class != r52.getClass()) goto L50;
        ViewAnnotationOptions r53 = (ViewAnnotationOptions) r52;
        if (Objects.equals(this.annotatedFeature, r53.annotatedFeature) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.width, r53.width) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.height, r53.height) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.allowOverlap, r53.allowOverlap) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.allowOverlapWithPuck, r53.allowOverlapWithPuck) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.allowZElevate, r53.allowZElevate) == true) goto L29;
        return false;
    L29:
        if (Objects.equals(this.visible, r53.visible) == true) goto L32;
        return false;
    L32:
        if (Objects.equals(this.variableAnchors, r53.variableAnchors) == true) goto L35;
        return false;
    L35:
        if (Objects.equals(this.selected, r53.selected) == true) goto L38;
        return false;
    L38:
        if (Objects.equals(this.priority, r53.priority) == true) goto L41;
        return false;
    L41:
        if (Objects.equals(this.ignoreCameraPadding, r53.ignoreCameraPadding) == true) goto L44;
        return false;
    L44:
        if (Objects.equals(this.minZoom, r53.minZoom) == true) goto L47;
        return false;
    L47:
        if (Objects.equals(this.maxZoom, r53.maxZoom) == true) goto L49;
        return false;
    L49:
        return true;
    }

    public Boolean getAllowOverlap() {
        return this.allowOverlap;
    }

    public Boolean getAllowOverlapWithPuck() {
        return this.allowOverlapWithPuck;
    }

    public Boolean getAllowZElevate() {
        return this.allowZElevate;
    }

    public AnnotatedFeature getAnnotatedFeature() {
        return this.annotatedFeature;
    }

    public Double getHeight() {
        return this.height;
    }

    public Boolean getIgnoreCameraPadding() {
        return this.ignoreCameraPadding;
    }

    public Float getMaxZoom() {
        return this.maxZoom;
    }

    public Float getMinZoom() {
        return this.minZoom;
    }

    public Long getPriority() {
        return this.priority;
    }

    @Deprecated
    public Boolean getSelected() {
        return this.selected;
    }

    public List<ViewAnnotationAnchorConfig> getVariableAnchors() {
        return this.variableAnchors;
    }

    public Boolean getVisible() {
        return this.visible;
    }

    public Double getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.annotatedFeature, this.width, this.height, this.allowOverlap, this.allowOverlapWithPuck, this.allowZElevate, this.visible, this.variableAnchors, this.selected, this.priority, this.ignoreCameraPadding, this.minZoom, this.maxZoom});
    }

    public Builder toBuilder() {
        return new Builder().annotatedFeature(this.annotatedFeature).width(this.width).height(this.height).allowOverlap(this.allowOverlap).allowOverlapWithPuck(this.allowOverlapWithPuck).allowZElevate(this.allowZElevate).visible(this.visible).variableAnchors(this.variableAnchors).selected(this.selected).priority(this.priority).ignoreCameraPadding(this.ignoreCameraPadding).minZoom(this.minZoom).maxZoom(this.maxZoom);
    }

    public String toString() {
        return "[annotatedFeature: " + RecordUtils.fieldToString(this.annotatedFeature) + ", width: " + RecordUtils.fieldToString(this.width) + ", height: " + RecordUtils.fieldToString(this.height) + ", allowOverlap: " + RecordUtils.fieldToString(this.allowOverlap) + ", allowOverlapWithPuck: " + RecordUtils.fieldToString(this.allowOverlapWithPuck) + ", allowZElevate: " + RecordUtils.fieldToString(this.allowZElevate) + ", visible: " + RecordUtils.fieldToString(this.visible) + ", variableAnchors: " + RecordUtils.fieldToString(this.variableAnchors) + ", selected: " + RecordUtils.fieldToString(this.selected) + ", priority: " + RecordUtils.fieldToString(this.priority) + ", ignoreCameraPadding: " + RecordUtils.fieldToString(this.ignoreCameraPadding) + ", minZoom: " + RecordUtils.fieldToString(this.minZoom) + ", maxZoom: " + RecordUtils.fieldToString(this.maxZoom) + "]";
    }

    private ViewAnnotationOptions(AnnotatedFeature r12, Double r22, Double r32, Boolean r42, Boolean r52, Boolean r6, Boolean r7, List<ViewAnnotationAnchorConfig> r8, Boolean r9, Long r10, Boolean r11, Float r122, Float r13) {
        this.annotatedFeature = r12;
        this.width = r22;
        this.height = r32;
        this.allowOverlap = r42;
        this.allowOverlapWithPuck = r52;
        this.allowZElevate = r6;
        this.visible = r7;
        this.variableAnchors = r8;
        this.selected = r9;
        this.priority = r10;
        this.ignoreCameraPadding = r11;
        this.minZoom = r122;
        this.maxZoom = r13;
    }
}
