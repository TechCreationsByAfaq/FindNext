package com.mapbox.maps.interactions.standard.generated;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.interactions.FeatureState;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class StandardLandmarkIconsState extends FeatureState {
    private final Value internalState;

    public static final class Builder extends FeatureState.Builder {
        public Builder() {
        }

        @Override // com.mapbox.maps.interactions.FeatureState.Builder
        public /* bridge */ /* synthetic */ FeatureState build() {
            return build();
        }

        @Override // com.mapbox.maps.interactions.FeatureState.Builder
        public StandardLandmarkIconsState build() {
            if (getRawStateMap().isEmpty() == false) goto L6;
            MapboxLogger.logW(FeatureState.TAG, "Constructing an empty StandardLandmarkIconsState. Is this intended?");
        L6:
            return new StandardLandmarkIconsState(new Value(getRawStateMap()));
        }
    }

    public StandardLandmarkIconsState(Value r22) {
        l.g(r22, "internalState");
        super(r22);
        this.internalState = r22;
    }

    @Override // com.mapbox.maps.interactions.FeatureState
    public Value getInternalState() {
        return this.internalState;
    }
}
