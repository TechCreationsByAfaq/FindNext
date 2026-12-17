package com.mapbox.maps.interactions;

import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.FeaturesetDescriptor;
import com.mapbox.maps.FeaturesetFeatureId;
import com.mapbox.maps.interactions.FeatureState;
import com.mapbox.maps.interactions.FeaturesetFeature;
import java.util.Objects;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class TypedFeaturesetDescriptor<FS extends FeatureState, FF extends FeaturesetFeature<FS>> {
    public static final Companion Companion = null;
    public static final String DEFAULT_IMPORT_ID = "basemap";

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    public static final class Featureset extends TypedFeaturesetDescriptor<FeatureState, FeaturesetFeature<FeatureState>> {
        private final String featuresetId;
        private final String importId;

        /* JADX WARN: Multi-variable type inference failed */
        public Featureset(String r32) {
            l.g(r32, "featuresetId");
            this(r32, null, 2, 0 == true ? 1 : 0);
        }

        public boolean equals(Object r52) {
            if (this != r52) goto L5;
            return true;
        L5:
            if (r52 == null) goto L7;
            Class<?> r12 = r52.getClass();
        L9:
            if (Featureset.class.equals(r12) == true) goto L11;
            return false;
        L11:
            l.e(r52, "null cannot be cast to non-null type com.mapbox.maps.interactions.TypedFeaturesetDescriptor.Featureset");
            Featureset r53 = (Featureset) r52;
            if (l.c(this.featuresetId, r53.featuresetId) == true) goto L15;
            return false;
        L15:
            if (l.c(this.importId, r53.importId) == true) goto L17;
            return false;
        L17:
            return true;
        L7:
            r12 = null;
            goto L9
        }

        @Override // com.mapbox.maps.interactions.TypedFeaturesetDescriptor
        public FeatureState getFeatureState(Value r22) {
            l.g(r22, "rawState");
            return new FeatureState(r22);
        }

        @Override // com.mapbox.maps.interactions.TypedFeaturesetDescriptor
        public FeaturesetFeature<FeatureState> getFeaturesetFeature(Feature r32, String r42, Value r52) {
            l.g(r32, "feature");
            l.g(r52, "rawState");
            String r02 = r32.id();
            if (r02 == null) goto L6;
            return new FeaturesetFeature(new FeaturesetFeatureId(r02, r42), this, getFeatureState(r52), r32);
        L6:
            return new FeaturesetFeature(null, this, getFeatureState(r52), r32);
        }

        public final String getFeaturesetId() {
            return this.featuresetId;
        }

        public final String getImportId() {
            return this.importId;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.featuresetId, this.importId});
        }

        @Override // com.mapbox.maps.interactions.TypedFeaturesetDescriptor
        public FeaturesetDescriptor toFeaturesetDescriptor() {
            return new FeaturesetDescriptor(this.featuresetId, this.importId, null);
        }

        public /* synthetic */ Featureset(String r12, String r22, int r32, f r42) {
            if ((r32 & 2) == 0) goto L5;
            r22 = null;
        L5:
            this(r12, r22);
        }

        public Featureset(String r22, String r32) {
            l.g(r22, "featuresetId");
            this.featuresetId = r22;
            this.importId = r32;
        }
    }

    public static final class Layer extends TypedFeaturesetDescriptor<FeatureState, FeaturesetFeature<FeatureState>> {
        private final String layerId;

        public Layer(String r22) {
            l.g(r22, "layerId");
            this.layerId = r22;
        }

        public boolean equals(Object r32) {
            if (this != r32) goto L5;
            return true;
        L5:
            if (r32 == null) goto L7;
            Class<?> r02 = r32.getClass();
        L9:
            if (Layer.class.equals(r02) == true) goto L12;
            return false;
        L12:
            l.e(r32, "null cannot be cast to non-null type com.mapbox.maps.interactions.TypedFeaturesetDescriptor.Layer");
            return l.c(this.layerId, ((Layer) r32).layerId);
        L7:
            r02 = null;
            goto L9
        }

        @Override // com.mapbox.maps.interactions.TypedFeaturesetDescriptor
        public FeatureState getFeatureState(Value r22) {
            l.g(r22, "rawState");
            return new FeatureState(r22);
        }

        @Override // com.mapbox.maps.interactions.TypedFeaturesetDescriptor
        public FeaturesetFeature<FeatureState> getFeaturesetFeature(Feature r32, String r42, Value r52) {
            l.g(r32, "feature");
            l.g(r52, "rawState");
            String r02 = r32.id();
            if (r02 == null) goto L6;
            return new FeaturesetFeature(new FeaturesetFeatureId(r02, r42), this, getFeatureState(r52), r32);
        L6:
            return new FeaturesetFeature(null, this, getFeatureState(r52), r32);
        }

        public final String getLayerId() {
            return this.layerId;
        }

        public int hashCode() {
            return this.layerId.hashCode();
        }

        @Override // com.mapbox.maps.interactions.TypedFeaturesetDescriptor
        public FeaturesetDescriptor toFeaturesetDescriptor() {
            return new FeaturesetDescriptor(null, null, this.layerId);
        }
    }

    static {
        Companion = new Companion(null);
    }

    public TypedFeaturesetDescriptor() {
    }

    public abstract FS getFeatureState(Value r12);

    public abstract FF getFeaturesetFeature(Feature r12, String r22, Value r32);

    public abstract FeaturesetDescriptor toFeaturesetDescriptor();
}
