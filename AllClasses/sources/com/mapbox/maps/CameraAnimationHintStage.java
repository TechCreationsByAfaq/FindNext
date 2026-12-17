package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CameraAnimationHintStage implements Serializable {
    private final CameraOptions camera;
    private final long progress;

    /* renamed from: com.mapbox.maps.CameraAnimationHintStage$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private CameraOptions camera;
        private long progress;

        public Builder() {
        }

        public CameraAnimationHintStage build() {
            if (this.camera == null) goto L7;
            return new CameraAnimationHintStage(this.progress, this.camera, null);
        L7:
            throw new NullPointerException("camera shouldn't be null");
        }

        public Builder camera(CameraOptions r12) {
            this.camera = r12;
            return this;
        }

        public Builder progress(long r12) {
            this.progress = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ CameraAnimationHintStage(long r12, CameraOptions r32, AnonymousClass1 r42) {
        this(r12, r32);
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L17:
        return false;
    L8:
        if (CameraAnimationHintStage.class != r7.getClass()) goto L17;
        CameraAnimationHintStage r72 = (CameraAnimationHintStage) r7;
        if (this.progress == r72.progress) goto L14;
        return false;
    L14:
        if (Objects.equals(this.camera, r72.camera) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public CameraOptions getCamera() {
        return this.camera;
    }

    public long getProgress() {
        return this.progress;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.progress), this.camera});
    }

    public Builder toBuilder() {
        return new Builder().progress(this.progress).camera(this.camera);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[progress: ");
        r.y(this.progress, r02, ", camera: ");
        r02.append(RecordUtils.fieldToString(this.camera));
        r02.append("]");
        return r02.toString();
    }

    private CameraAnimationHintStage(long r12, CameraOptions r32) {
        this.progress = r12;
        this.camera = r32;
    }
}
