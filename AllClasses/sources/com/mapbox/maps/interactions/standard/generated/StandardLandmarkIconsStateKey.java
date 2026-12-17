package com.mapbox.maps.interactions.standard.generated;

import com.mapbox.maps.interactions.FeatureStateKey;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class StandardLandmarkIconsStateKey extends FeatureStateKey<StandardLandmarkIconsState> {
    public static final Companion Companion = null;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final StandardLandmarkIconsStateKey create(String r32) {
            l.g(r32, "key");
            return new StandardLandmarkIconsStateKey(r32, null);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public /* synthetic */ StandardLandmarkIconsStateKey(String r12, f r22) {
        this(r12);
    }

    private StandardLandmarkIconsStateKey(String r12) {
        super(r12);
    }
}
