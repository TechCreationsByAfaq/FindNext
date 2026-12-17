package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class RuntimeStylingOptions implements Serializable {
    private final StyleManagerCallback canceledCallback;
    private final StyleManagerCallback completedCallback;
    private final StyleManagerErrorCallback errorCallback;
    private final StyleManagerCallback imagesCallback;
    private final StyleManagerCallback layersCallback;
    private final StyleManagerCallback sourcesCallback;

    /* renamed from: com.mapbox.maps.RuntimeStylingOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private StyleManagerCallback canceledCallback;
        private StyleManagerCallback completedCallback;
        private StyleManagerErrorCallback errorCallback;
        private StyleManagerCallback imagesCallback;
        private StyleManagerCallback layersCallback;
        private StyleManagerCallback sourcesCallback;

        public Builder() {
        }

        public RuntimeStylingOptions build() {
            return new RuntimeStylingOptions(this.sourcesCallback, this.layersCallback, this.imagesCallback, this.completedCallback, this.canceledCallback, this.errorCallback, null);
        }

        public Builder canceledCallback(StyleManagerCallback r12) {
            this.canceledCallback = r12;
            return this;
        }

        public Builder completedCallback(StyleManagerCallback r12) {
            this.completedCallback = r12;
            return this;
        }

        public Builder errorCallback(StyleManagerErrorCallback r12) {
            this.errorCallback = r12;
            return this;
        }

        public Builder imagesCallback(StyleManagerCallback r12) {
            this.imagesCallback = r12;
            return this;
        }

        public Builder layersCallback(StyleManagerCallback r12) {
            this.layersCallback = r12;
            return this;
        }

        public Builder sourcesCallback(StyleManagerCallback r12) {
            this.sourcesCallback = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ RuntimeStylingOptions(StyleManagerCallback r12, StyleManagerCallback r22, StyleManagerCallback r32, StyleManagerCallback r42, StyleManagerCallback r52, StyleManagerErrorCallback r6, AnonymousClass1 r7) {
        this(r12, r22, r32, r42, r52, r6);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L29:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L29;
        RuntimeStylingOptions r53 = (RuntimeStylingOptions) r52;
        if (Objects.equals(this.sourcesCallback, r53.sourcesCallback) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.layersCallback, r53.layersCallback) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.imagesCallback, r53.imagesCallback) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.completedCallback, r53.completedCallback) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.canceledCallback, r53.canceledCallback) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.errorCallback, r53.errorCallback) == true) goto L28;
        return false;
    L28:
        return true;
    }

    public StyleManagerCallback getCanceledCallback() {
        return this.canceledCallback;
    }

    public StyleManagerCallback getCompletedCallback() {
        return this.completedCallback;
    }

    public StyleManagerErrorCallback getErrorCallback() {
        return this.errorCallback;
    }

    public StyleManagerCallback getImagesCallback() {
        return this.imagesCallback;
    }

    public StyleManagerCallback getLayersCallback() {
        return this.layersCallback;
    }

    public StyleManagerCallback getSourcesCallback() {
        return this.sourcesCallback;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.sourcesCallback, this.layersCallback, this.imagesCallback, this.completedCallback, this.canceledCallback, this.errorCallback});
    }

    public Builder toBuilder() {
        return new Builder().sourcesCallback(this.sourcesCallback).layersCallback(this.layersCallback).imagesCallback(this.imagesCallback).completedCallback(this.completedCallback).canceledCallback(this.canceledCallback).errorCallback(this.errorCallback);
    }

    public String toString() {
        return "[sourcesCallback: " + RecordUtils.fieldToString(this.sourcesCallback) + ", layersCallback: " + RecordUtils.fieldToString(this.layersCallback) + ", imagesCallback: " + RecordUtils.fieldToString(this.imagesCallback) + ", completedCallback: " + RecordUtils.fieldToString(this.completedCallback) + ", canceledCallback: " + RecordUtils.fieldToString(this.canceledCallback) + ", errorCallback: " + RecordUtils.fieldToString(this.errorCallback) + "]";
    }

    private RuntimeStylingOptions(StyleManagerCallback r12, StyleManagerCallback r22, StyleManagerCallback r32, StyleManagerCallback r42, StyleManagerCallback r52, StyleManagerErrorCallback r6) {
        this.sourcesCallback = r12;
        this.layersCallback = r22;
        this.imagesCallback = r32;
        this.completedCallback = r42;
        this.canceledCallback = r52;
        this.errorCallback = r6;
    }
}
