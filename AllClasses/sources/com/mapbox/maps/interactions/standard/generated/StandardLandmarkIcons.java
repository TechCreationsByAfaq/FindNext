package com.mapbox.maps.interactions.standard.generated;

import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.FeaturesetDescriptor;
import com.mapbox.maps.FeaturesetFeatureId;
import com.mapbox.maps.interactions.FeatureState;
import com.mapbox.maps.interactions.FeaturesetFeature;
import com.mapbox.maps.interactions.TypedFeaturesetDescriptor;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class StandardLandmarkIcons extends TypedFeaturesetDescriptor<StandardLandmarkIconsState, StandardLandmarkIconsFeature> {
    public static final Companion Companion = null;
    public static final String FEATURESET_ID = "landmark-icons";
    private final String importId;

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

    /* JADX WARN: Multi-variable type inference failed */
    public StandardLandmarkIcons() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public boolean equals(Object r32) {
        if (this != r32) goto L5;
        return true;
    L5:
        if (r32 == null) goto L7;
        Class<?> r02 = r32.getClass();
    L9:
        if (StandardLandmarkIcons.class.equals(r02) == true) goto L12;
        return false;
    L12:
        l.e(r32, "null cannot be cast to non-null type com.mapbox.maps.interactions.standard.generated.StandardLandmarkIcons");
        return l.c(this.importId, ((StandardLandmarkIcons) r32).importId);
    L7:
        r02 = null;
        goto L9
    }

    @Override // com.mapbox.maps.interactions.TypedFeaturesetDescriptor
    public /* bridge */ /* synthetic */ FeatureState getFeatureState(Value r12) {
        return getFeatureState(r12);
    }

    @Override // com.mapbox.maps.interactions.TypedFeaturesetDescriptor
    public /* bridge */ /* synthetic */ FeaturesetFeature getFeaturesetFeature(Feature r12, String r22, Value r32) {
        return getFeaturesetFeature(r12, r22, r32);
    }

    public final String getImportId() {
        return this.importId;
    }

    public int hashCode() {
        String r02 = this.importId;
        if (r02 != null) goto L7;
        return 0;
    L7:
        return r02.hashCode();
    }

    @Override // com.mapbox.maps.interactions.TypedFeaturesetDescriptor
    public FeaturesetDescriptor toFeaturesetDescriptor() {
        String r12 = this.importId;
        if (r12 != null) goto L6;
        r12 = TypedFeaturesetDescriptor.DEFAULT_IMPORT_ID;
    L6:
        return new FeaturesetDescriptor(FEATURESET_ID, r12, null);
    }

    public /* synthetic */ StandardLandmarkIcons(String r12, int r22, f r32) {
        if ((r22 & 1) == 0) goto L5;
        r12 = null;
    L5:
        this(r12);
    }

    @Override // com.mapbox.maps.interactions.TypedFeaturesetDescriptor
    public StandardLandmarkIconsState getFeatureState(Value r22) {
        l.g(r22, "rawState");
        return new StandardLandmarkIconsState(r22);
    }

    @Override // com.mapbox.maps.interactions.TypedFeaturesetDescriptor
    public StandardLandmarkIconsFeature getFeaturesetFeature(Feature r42, String r52, Value r6) {
        l.g(r42, "feature");
        l.g(r6, "rawState");
        String r02 = r42.id();
        if (r02 == null) goto L6;
        return new StandardLandmarkIconsFeature(new FeaturesetFeatureId(r02, r52), this.importId, r42, getFeatureState(r6));
    L6:
        return new StandardLandmarkIconsFeature(null, this.importId, r42, getFeatureState(r6));
    }

    public StandardLandmarkIcons(String r12) {
        this.importId = r12;
    }
}
