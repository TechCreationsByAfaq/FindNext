package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class MapPlayerOptions implements Serializable {
    private final boolean avoidPlaybackPauses;
    private final int playbackCount;
    private final double playbackSpeedMultiplier;

    /* renamed from: com.mapbox.maps.MapPlayerOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private boolean avoidPlaybackPauses;
        private int playbackCount;
        private double playbackSpeedMultiplier;

        public Builder() {
            this.playbackCount = 1;
            this.playbackSpeedMultiplier = 1.0d;
            this.avoidPlaybackPauses = false;
        }

        public Builder avoidPlaybackPauses(boolean r12) {
            this.avoidPlaybackPauses = r12;
            return this;
        }

        public MapPlayerOptions build() {
            return new MapPlayerOptions(this.playbackCount, this.playbackSpeedMultiplier, this.avoidPlaybackPauses, null);
        }

        public Builder playbackCount(int r12) {
            this.playbackCount = r12;
            return this;
        }

        public Builder playbackSpeedMultiplier(double r12) {
            this.playbackSpeedMultiplier = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ MapPlayerOptions(int r12, double r22, boolean r42, AnonymousClass1 r52) {
        this(r12, r22, r42);
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L20:
        return false;
    L8:
        if (MapPlayerOptions.class != r7.getClass()) goto L20;
        MapPlayerOptions r72 = (MapPlayerOptions) r7;
        if (this.playbackCount == r72.playbackCount) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.playbackSpeedMultiplier, r72.playbackSpeedMultiplier) == true) goto L17;
        return false;
    L17:
        if (this.avoidPlaybackPauses == r72.avoidPlaybackPauses) goto L19;
        return false;
    L19:
        return true;
    }

    public boolean getAvoidPlaybackPauses() {
        return this.avoidPlaybackPauses;
    }

    public int getPlaybackCount() {
        return this.playbackCount;
    }

    public double getPlaybackSpeedMultiplier() {
        return this.playbackSpeedMultiplier;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.playbackCount), Double.valueOf(this.playbackSpeedMultiplier), Boolean.valueOf(this.avoidPlaybackPauses)});
    }

    public Builder toBuilder() {
        return new Builder().playbackCount(this.playbackCount).playbackSpeedMultiplier(this.playbackSpeedMultiplier).avoidPlaybackPauses(this.avoidPlaybackPauses);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[playbackCount: ");
        r02.append(RecordUtils.fieldToString(Integer.valueOf(this.playbackCount)));
        r02.append(", playbackSpeedMultiplier: ");
        r.x(this.playbackSpeedMultiplier, r02, ", avoidPlaybackPauses: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.avoidPlaybackPauses)));
        r02.append("]");
        return r02.toString();
    }

    private MapPlayerOptions(int r12, double r22, boolean r42) {
        this.playbackCount = r12;
        this.playbackSpeedMultiplier = r22;
        this.avoidPlaybackPauses = r42;
    }

    private MapPlayerOptions() {
        this.playbackCount = 1;
        this.playbackSpeedMultiplier = 1.0d;
        this.avoidPlaybackPauses = false;
    }
}
