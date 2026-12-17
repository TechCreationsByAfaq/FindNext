package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class StylePackError implements Serializable {
    private final String message;
    private final StylePackErrorType type;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public StylePackError(StylePackErrorType r12, String r22) {
        this.type = r12;
        this.message = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L17;
        StylePackError r53 = (StylePackError) r52;
        if (Objects.equals(this.type, r53.type) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.message, r53.message) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public String getMessage() {
        return this.message;
    }

    public StylePackErrorType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.type, this.message});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[type: ");
        r02.append(RecordUtils.fieldToString(this.type));
        r02.append(", message: ");
        return r.s(this.message, r02, "]");
    }
}
