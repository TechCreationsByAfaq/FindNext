package com.mapbox.maps.interactions.standard.generated;

import com.mapbox.maps.interactions.FeatureStateKey;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class StandardBuildingsStateKey extends FeatureStateKey<StandardBuildingsState> {
    public static final Companion Companion = null;
    private static final StandardBuildingsStateKey HIGHLIGHT = null;
    private static final StandardBuildingsStateKey SELECT = null;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final StandardBuildingsStateKey create(String r32) {
            l.g(r32, "key");
            return new StandardBuildingsStateKey(r32, null);
        }

        public final StandardBuildingsStateKey getHIGHLIGHT() {
            return StandardBuildingsStateKey.access$getHIGHLIGHT$cp();
        }

        public final StandardBuildingsStateKey getSELECT() {
            return StandardBuildingsStateKey.access$getSELECT$cp();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        HIGHLIGHT = new StandardBuildingsStateKey("highlight");
        SELECT = new StandardBuildingsStateKey("select");
    }

    public /* synthetic */ StandardBuildingsStateKey(String r12, f r22) {
        this(r12);
    }

    public static final /* synthetic */ StandardBuildingsStateKey access$getHIGHLIGHT$cp() {
        return HIGHLIGHT;
    }

    public static final /* synthetic */ StandardBuildingsStateKey access$getSELECT$cp() {
        return SELECT;
    }

    private StandardBuildingsStateKey(String r12) {
        super(r12);
    }
}
