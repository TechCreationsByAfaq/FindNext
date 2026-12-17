package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class TurnstileEvent implements Serializable {
    private final UserSKUIdentifier skuId;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TurnstileEvent(UserSKUIdentifier r12) {
        this.skuId = r12;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L14:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L14;
        if (Objects.equals(this.skuId, ((TurnstileEvent) r52).skuId) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public UserSKUIdentifier getSkuId() {
        return this.skuId;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.skuId});
    }

    public String toString() {
        return "[skuId: " + RecordUtils.fieldToString(this.skuId) + "]";
    }
}
