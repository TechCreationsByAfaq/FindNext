package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class ResourceDescription implements Serializable {
    private final TileDataDomain domain;
    private final String url;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public ResourceDescription(TileDataDomain r12, String r22) {
        this.domain = r12;
        this.url = r22;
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
        ResourceDescription r53 = (ResourceDescription) r52;
        if (Objects.equals(this.domain, r53.domain) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.url, r53.url) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public TileDataDomain getDomain() {
        return this.domain;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.domain, this.url});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[domain: ");
        r02.append(RecordUtils.fieldToString(this.domain));
        r02.append(", url: ");
        return r.s(this.url, r02, "]");
    }
}
