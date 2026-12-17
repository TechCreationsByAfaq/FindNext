package com.mapbox.maps.interactions.standard.generated;

import com.mapbox.maps.interactions.FeatureStateKey;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class StandardPoiStateKey extends FeatureStateKey<StandardPoiState> {
    public static final Companion Companion = null;
    private static final StandardPoiStateKey HIDE = null;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final StandardPoiStateKey create(String r32) {
            l.g(r32, "key");
            return new StandardPoiStateKey(r32, null);
        }

        public final StandardPoiStateKey getHIDE() {
            return StandardPoiStateKey.access$getHIDE$cp();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        HIDE = new StandardPoiStateKey("hide");
    }

    public /* synthetic */ StandardPoiStateKey(String r12, f r22) {
        this(r12);
    }

    public static final /* synthetic */ StandardPoiStateKey access$getHIDE$cp() {
        return HIDE;
    }

    private StandardPoiStateKey(String r12) {
        super(r12);
    }
}
