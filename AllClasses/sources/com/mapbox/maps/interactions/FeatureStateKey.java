package com.mapbox.maps.interactions;

import com.mapbox.maps.interactions.FeatureState;
import java.util.Objects;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public class FeatureStateKey<FS extends FeatureState> {
    public static final Companion Companion = null;
    private final String key;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final FeatureStateKey<FeatureState> create(String r22) {
            l.g(r22, "key");
            return new FeatureStateKey(r22);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public FeatureStateKey(String r22) {
        l.g(r22, "key");
        this.key = r22;
    }

    public static final FeatureStateKey<FeatureState> create(String r12) {
        return Companion.create(r12);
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
        l.e(r32, "null cannot be cast to non-null type com.mapbox.maps.interactions.FeatureStateKey<*>");
        return l.c(this.key, ((FeatureStateKey) r32).key);
    L8:
        r12 = null;
        goto L10
    }

    public final String getKey() {
        return this.key;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.key});
    }
}
