package com.mapbox.maps.interactions;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLogger;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public class FeatureState {
    public static final Companion Companion = null;
    public static final String TAG = "FeatureState";
    private final Value internalState;

    public static class Builder {
        private final HashMap<String, Value> rawStateMap;

        public Builder() {
            this.rawStateMap = new HashMap();
        }

        public final Builder addBooleanState(String r32, boolean r42) {
            l.g(r32, "stateName");
            HashMap<String, Value> r02 = this.rawStateMap;
            Value r43 = Value.valueOf(r42);
            l.f(r43, "valueOf(value)");
            r02.put(r32, r43);
            return this;
        }

        public final Builder addDoubleState(String r22, double r32) {
            l.g(r22, "stateName");
            HashMap<String, Value> r02 = this.rawStateMap;
            Value r33 = Value.valueOf(r32);
            l.f(r33, "valueOf(value)");
            r02.put(r22, r33);
            return this;
        }

        public final Builder addLongState(String r22, long r32) {
            l.g(r22, "stateName");
            HashMap<String, Value> r02 = this.rawStateMap;
            Value r33 = Value.valueOf(r32);
            l.f(r33, "valueOf(value)");
            r02.put(r22, r33);
            return this;
        }

        public final Builder addStringState(String r32, String r42) {
            l.g(r32, "stateName");
            l.g(r42, "value");
            HashMap<String, Value> r02 = this.rawStateMap;
            Value r43 = Value.valueOf(r42);
            l.f(r43, "valueOf(value)");
            r02.put(r32, r43);
            return this;
        }

        public FeatureState build() {
            if (this.rawStateMap.isEmpty() == false) goto L6;
            MapboxLogger.logW(FeatureState.TAG, "Constructing an empty FeatureState. Is this intended?");
        L6:
            return new FeatureState(new Value(this.rawStateMap));
        }

        public final HashMap<String, Value> getRawStateMap() {
            return this.rawStateMap;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public FeatureState(Value r22) {
        l.g(r22, "internalState");
        this.internalState = r22;
    }

    public final String asJsonString() {
        String r02 = getInternalState().toJson();
        l.f(r02, "internalState.toJson()");
        return r02;
    }

    public boolean equals(Object r32) {
        if (this != r32) goto L5;
        return true;
    L5:
        Class<?> r02 = getClass();
        if (r32 == null) goto L8;
        Class<?> r12 = r32.getClass();
    L10:
        if (r02.equals(r12) == true) goto L13;
        return false;
    L13:
        l.e(r32, "null cannot be cast to non-null type com.mapbox.maps.interactions.FeatureState");
        return l.c(getInternalState(), ((FeatureState) r32).getInternalState());
    L8:
        r12 = null;
        goto L10
    }

    public final Boolean getBooleanState(String r32) {
        l.g(r32, "stateName");
        Object r02 = getInternalState().getContents();
        l.e(r02, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, com.mapbox.bindgen.Value> }");
        Value r33 = (Value) ((HashMap) r02).get(r32);
        if (r33 == null) goto L5;
        Object r34 = r33.getContents();
    L7:
        if ((r34 instanceof Boolean) == true) goto L9;
        return null;
    L9:
        return (Boolean) r34;
    L5:
        r34 = null;
        goto L7
    }

    public final Double getDoubleState(String r32) {
        l.g(r32, "stateName");
        Object r02 = getInternalState().getContents();
        l.e(r02, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, com.mapbox.bindgen.Value> }");
        Value r33 = (Value) ((HashMap) r02).get(r32);
        if (r33 == null) goto L5;
        Object r34 = r33.getContents();
    L7:
        if ((r34 instanceof Double) == true) goto L9;
        return null;
    L9:
        return (Double) r34;
    L5:
        r34 = null;
        goto L7
    }

    public Value getInternalState() {
        return this.internalState;
    }

    public final Long getLongState(String r32) {
        l.g(r32, "stateName");
        Object r02 = getInternalState().getContents();
        l.e(r02, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, com.mapbox.bindgen.Value> }");
        Value r33 = (Value) ((HashMap) r02).get(r32);
        if (r33 == null) goto L5;
        Object r34 = r33.getContents();
    L7:
        if ((r34 instanceof Long) == true) goto L9;
        return null;
    L9:
        return (Long) r34;
    L5:
        r34 = null;
        goto L7
    }

    public final String getStringState(String r32) {
        l.g(r32, "stateName");
        Object r02 = getInternalState().getContents();
        l.e(r02, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, com.mapbox.bindgen.Value> }");
        Value r33 = (Value) ((HashMap) r02).get(r32);
        if (r33 == null) goto L5;
        Object r34 = r33.getContents();
    L7:
        if ((r34 instanceof String) == true) goto L9;
        return null;
    L9:
        return (String) r34;
    L5:
        r34 = null;
        goto L7
    }

    public int hashCode() {
        return Objects.hash(new Object[]{getInternalState()});
    }

    public String toString() {
        return "FeatureStateValue(state=" + getInternalState().toJson() + ')';
    }
}
