package com.mapbox.maps.interactions.standard.generated;

import com.mapbox.maps.interactions.FeatureStateKey;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class StandardPlaceLabelsStateKey extends FeatureStateKey<StandardPlaceLabelsState> {
    public static final Companion Companion = null;
    private static final StandardPlaceLabelsStateKey HIDE = null;
    private static final StandardPlaceLabelsStateKey HIGHLIGHT = null;
    private static final StandardPlaceLabelsStateKey SELECT = null;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final StandardPlaceLabelsStateKey create(String r32) {
            l.g(r32, "key");
            return new StandardPlaceLabelsStateKey(r32, null);
        }

        public final StandardPlaceLabelsStateKey getHIDE() {
            return StandardPlaceLabelsStateKey.access$getHIDE$cp();
        }

        public final StandardPlaceLabelsStateKey getHIGHLIGHT() {
            return StandardPlaceLabelsStateKey.access$getHIGHLIGHT$cp();
        }

        public final StandardPlaceLabelsStateKey getSELECT() {
            return StandardPlaceLabelsStateKey.access$getSELECT$cp();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        HIDE = new StandardPlaceLabelsStateKey("hide");
        HIGHLIGHT = new StandardPlaceLabelsStateKey("highlight");
        SELECT = new StandardPlaceLabelsStateKey("select");
    }

    public /* synthetic */ StandardPlaceLabelsStateKey(String r12, f r22) {
        this(r12);
    }

    public static final /* synthetic */ StandardPlaceLabelsStateKey access$getHIDE$cp() {
        return HIDE;
    }

    public static final /* synthetic */ StandardPlaceLabelsStateKey access$getHIGHLIGHT$cp() {
        return HIGHLIGHT;
    }

    public static final /* synthetic */ StandardPlaceLabelsStateKey access$getSELECT$cp() {
        return SELECT;
    }

    private StandardPlaceLabelsStateKey(String r12) {
        super(r12);
    }
}
