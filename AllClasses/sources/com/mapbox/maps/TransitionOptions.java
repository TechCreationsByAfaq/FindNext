package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TransitionOptions implements Serializable {
    private final Long delay;
    private final Long duration;
    private final Boolean enablePlacementTransitions;

    /* renamed from: com.mapbox.maps.TransitionOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Long delay;
        private Long duration;
        private Boolean enablePlacementTransitions;

        public Builder() {
        }

        public TransitionOptions build() {
            return new TransitionOptions(this.duration, this.delay, this.enablePlacementTransitions, null);
        }

        public Builder delay(Long r12) {
            this.delay = r12;
            return this;
        }

        public Builder duration(Long r12) {
            this.duration = r12;
            return this;
        }

        public Builder enablePlacementTransitions(Boolean r12) {
            this.enablePlacementTransitions = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ TransitionOptions(Long r12, Long r22, Boolean r32, AnonymousClass1 r42) {
        this(r12, r22, r32);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (TransitionOptions.class != r52.getClass()) goto L20;
        TransitionOptions r53 = (TransitionOptions) r52;
        if (Objects.equals(this.duration, r53.duration) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.delay, r53.delay) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.enablePlacementTransitions, r53.enablePlacementTransitions) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public Long getDelay() {
        return this.delay;
    }

    public Long getDuration() {
        return this.duration;
    }

    public Boolean getEnablePlacementTransitions() {
        return this.enablePlacementTransitions;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.duration, this.delay, this.enablePlacementTransitions});
    }

    public Builder toBuilder() {
        return new Builder().duration(this.duration).delay(this.delay).enablePlacementTransitions(this.enablePlacementTransitions);
    }

    public String toString() {
        return "[duration: " + RecordUtils.fieldToString(this.duration) + ", delay: " + RecordUtils.fieldToString(this.delay) + ", enablePlacementTransitions: " + RecordUtils.fieldToString(this.enablePlacementTransitions) + "]";
    }

    private TransitionOptions(Long r12, Long r22, Boolean r32) {
        this.duration = r12;
        this.delay = r22;
        this.enablePlacementTransitions = r32;
    }
}
