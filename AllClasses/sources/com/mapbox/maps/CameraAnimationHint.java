package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CameraAnimationHint implements Serializable {
    private final List<CameraAnimationHintStage> stages;

    /* renamed from: com.mapbox.maps.CameraAnimationHint$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private List<CameraAnimationHintStage> stages;

        public Builder() {
        }

        public CameraAnimationHint build() {
            if (this.stages == null) goto L7;
            return new CameraAnimationHint(this.stages, null);
        L7:
            throw new NullPointerException("stages shouldn't be null");
        }

        public Builder stages(List<CameraAnimationHintStage> r12) {
            this.stages = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ CameraAnimationHint(List r12, AnonymousClass1 r22) {
        this(r12);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L14:
        return false;
    L8:
        if (CameraAnimationHint.class != r52.getClass()) goto L14;
        if (Objects.equals(this.stages, ((CameraAnimationHint) r52).stages) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public List<CameraAnimationHintStage> getStages() {
        return this.stages;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.stages});
    }

    public Builder toBuilder() {
        return new Builder().stages(this.stages);
    }

    public String toString() {
        return "[stages: " + RecordUtils.fieldToString(this.stages) + "]";
    }

    private CameraAnimationHint(List<CameraAnimationHintStage> r12) {
        this.stages = r12;
    }
}
