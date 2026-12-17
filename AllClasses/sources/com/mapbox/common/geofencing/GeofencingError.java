package com.mapbox.common.geofencing;

import K5.g;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class GeofencingError implements Serializable {
    private final String message;
    private final GeofencingErrorType type;

    public static final class Builder {
        private String message;
        private GeofencingErrorType type;

        public Builder() {
        }

        public static /* synthetic */ void getType$annotations() {
        }

        public final GeofencingError build() {
            GeofencingErrorType r02 = this.type;
            if (r02 == null) goto L11;
            if (this.message == null) goto L9;
            l.d(r02);
            String r22 = this.message;
            l.d(r22);
            return new GeofencingError(r02, r22, null);
        L9:
            throw new IllegalArgumentException("Could not build an instance of GeofencingError through GeofencingError.Builder because message was null.");
        L11:
            throw new IllegalArgumentException("Could not build an instance of GeofencingError through GeofencingError.Builder because type was null.");
        }

        public final String getMessage() {
            return this.message;
        }

        public final GeofencingErrorType getType() {
            return this.type;
        }

        /* renamed from: setMessage, reason: collision with other method in class */
        public final /* synthetic */ void m12setMessage(String r12) {
            this.message = r12;
        }

        /* renamed from: setType, reason: collision with other method in class */
        public final /* synthetic */ void m13setType(GeofencingErrorType r12) {
            this.type = r12;
        }

        public final Builder setMessage(String r22) {
            l.g(r22, "message");
            this.message = r22;
            return this;
        }

        public final Builder setType(GeofencingErrorType r22) {
            l.g(r22, "type");
            this.type = r22;
            return this;
        }
    }

    public /* synthetic */ GeofencingError(GeofencingErrorType r12, String r22, f r32) {
        this(r12, r22);
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public boolean equals(Object r32) {
        if ((r32 instanceof GeofencingError) == false) goto L9;
        GeofencingError r33 = (GeofencingError) r32;
        if (this.type != r33.type) goto L9;
        if (l.c(this.message, r33.message) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public final String getMessage() {
        return this.message;
    }

    public final GeofencingErrorType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.type, this.message});
    }

    public final Builder toBuilder() {
        return new Builder().setType(this.type).setMessage(this.message);
    }

    public String toString() {
        return g.b0("\n        GeofencingError(\n            type=" + this.type + ",\n            message=" + this.message + "\n        )\n    ");
    }

    private GeofencingError(GeofencingErrorType r12, String r22) {
        this.type = r12;
        this.message = r22;
    }
}
