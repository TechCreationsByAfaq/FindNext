package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class MapRecorderOptions implements Serializable {
    private final boolean compressed;
    private final boolean loggingEnabled;
    private final Long timeWindow;

    /* renamed from: com.mapbox.maps.MapRecorderOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private boolean compressed;
        private boolean loggingEnabled;
        private Long timeWindow;

        public Builder() {
            this.loggingEnabled = false;
            this.compressed = true;
        }

        public MapRecorderOptions build() {
            return new MapRecorderOptions(this.timeWindow, this.loggingEnabled, this.compressed, null);
        }

        public Builder compressed(boolean r12) {
            this.compressed = r12;
            return this;
        }

        public Builder loggingEnabled(boolean r12) {
            this.loggingEnabled = r12;
            return this;
        }

        public Builder timeWindow(Long r12) {
            this.timeWindow = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ MapRecorderOptions(Long r12, boolean r22, boolean r32, AnonymousClass1 r42) {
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
        if (MapRecorderOptions.class != r52.getClass()) goto L20;
        MapRecorderOptions r53 = (MapRecorderOptions) r52;
        if (Objects.equals(this.timeWindow, r53.timeWindow) == true) goto L14;
        return false;
    L14:
        if (this.loggingEnabled == r53.loggingEnabled) goto L17;
        return false;
    L17:
        if (this.compressed == r53.compressed) goto L19;
        return false;
    L19:
        return true;
    }

    public boolean getCompressed() {
        return this.compressed;
    }

    public boolean getLoggingEnabled() {
        return this.loggingEnabled;
    }

    public Long getTimeWindow() {
        return this.timeWindow;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.timeWindow, Boolean.valueOf(this.loggingEnabled), Boolean.valueOf(this.compressed)});
    }

    public Builder toBuilder() {
        return new Builder().timeWindow(this.timeWindow).loggingEnabled(this.loggingEnabled).compressed(this.compressed);
    }

    public String toString() {
        return "[timeWindow: " + RecordUtils.fieldToString(this.timeWindow) + ", loggingEnabled: " + RecordUtils.fieldToString(Boolean.valueOf(this.loggingEnabled)) + ", compressed: " + RecordUtils.fieldToString(Boolean.valueOf(this.compressed)) + "]";
    }

    private MapRecorderOptions(Long r12, boolean r22, boolean r32) {
        this.timeWindow = r12;
        this.loggingEnabled = r22;
        this.compressed = r32;
    }

    private MapRecorderOptions(Long r12) {
        this.timeWindow = r12;
        this.loggingEnabled = false;
        this.compressed = true;
    }
}
