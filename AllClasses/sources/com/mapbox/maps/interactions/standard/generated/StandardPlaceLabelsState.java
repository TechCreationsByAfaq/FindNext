package com.mapbox.maps.interactions.standard.generated;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.interactions.FeatureState;
import java.util.HashMap;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class StandardPlaceLabelsState extends FeatureState {
    private final Value internalState;

    public static final class Builder extends FeatureState.Builder {
        public Builder() {
        }

        @Override // com.mapbox.maps.interactions.FeatureState.Builder
        public /* bridge */ /* synthetic */ FeatureState build() {
            return build();
        }

        public final Builder hide(boolean r32) {
            HashMap<String, Value> r02 = getRawStateMap();
            Value r33 = Value.valueOf(r32);
            l.f(r33, "valueOf(hide)");
            r02.put("hide", r33);
            return this;
        }

        public final Builder highlight(boolean r32) {
            HashMap<String, Value> r02 = getRawStateMap();
            Value r33 = Value.valueOf(r32);
            l.f(r33, "valueOf(highlight)");
            r02.put("highlight", r33);
            return this;
        }

        public final Builder select(boolean r32) {
            HashMap<String, Value> r02 = getRawStateMap();
            Value r33 = Value.valueOf(r32);
            l.f(r33, "valueOf(select)");
            r02.put("select", r33);
            return this;
        }

        @Override // com.mapbox.maps.interactions.FeatureState.Builder
        public StandardPlaceLabelsState build() {
            if (getRawStateMap().isEmpty() == false) goto L6;
            MapboxLogger.logW(FeatureState.TAG, "Constructing an empty StandardPlaceLabelsState. Is this intended?");
        L6:
            return new StandardPlaceLabelsState(new Value(getRawStateMap()));
        }
    }

    public StandardPlaceLabelsState(Value r22) {
        l.g(r22, "internalState");
        super(r22);
        this.internalState = r22;
    }

    public static /* synthetic */ void getHide$annotations() {
    }

    public static /* synthetic */ void getHighlight$annotations() {
    }

    public static /* synthetic */ void getSelect$annotations() {
    }

    public final Boolean getHide() {
        Object r02 = getInternalState().getContents();
        l.e(r02, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, com.mapbox.bindgen.Value> }");
        Value r03 = (Value) ((HashMap) r02).get("hide");
        if (r03 == null) goto L5;
        Object r04 = r03.getContents();
    L7:
        if ((r04 instanceof Boolean) == true) goto L9;
        return null;
    L9:
        return (Boolean) r04;
    L5:
        r04 = null;
        goto L7
    }

    public final Boolean getHighlight() {
        Object r02 = getInternalState().getContents();
        l.e(r02, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, com.mapbox.bindgen.Value> }");
        Value r03 = (Value) ((HashMap) r02).get("highlight");
        if (r03 == null) goto L5;
        Object r04 = r03.getContents();
    L7:
        if ((r04 instanceof Boolean) == true) goto L9;
        return null;
    L9:
        return (Boolean) r04;
    L5:
        r04 = null;
        goto L7
    }

    @Override // com.mapbox.maps.interactions.FeatureState
    public Value getInternalState() {
        return this.internalState;
    }

    public final Boolean getSelect() {
        Object r02 = getInternalState().getContents();
        l.e(r02, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, com.mapbox.bindgen.Value> }");
        Value r03 = (Value) ((HashMap) r02).get("select");
        if (r03 == null) goto L5;
        Object r04 = r03.getContents();
    L7:
        if ((r04 instanceof Boolean) == true) goto L9;
        return null;
    L9:
        return (Boolean) r04;
    L5:
        r04 = null;
        goto L7
    }
}
