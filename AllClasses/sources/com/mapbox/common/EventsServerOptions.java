package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class EventsServerOptions implements Serializable {
    private final DeferredDeliveryServiceOptions deferredDeliveryServiceOptions;
    private final SdkInformation sdkInformation;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public EventsServerOptions(SdkInformation r12, DeferredDeliveryServiceOptions r22) {
        this.sdkInformation = r12;
        this.deferredDeliveryServiceOptions = r22;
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
        EventsServerOptions r53 = (EventsServerOptions) r52;
        if (Objects.equals(this.sdkInformation, r53.sdkInformation) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.deferredDeliveryServiceOptions, r53.deferredDeliveryServiceOptions) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public DeferredDeliveryServiceOptions getDeferredDeliveryServiceOptions() {
        return this.deferredDeliveryServiceOptions;
    }

    public SdkInformation getSdkInformation() {
        return this.sdkInformation;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.sdkInformation, this.deferredDeliveryServiceOptions});
    }

    public String toString() {
        return "[sdkInformation: " + RecordUtils.fieldToString(this.sdkInformation) + ", deferredDeliveryServiceOptions: " + RecordUtils.fieldToString(this.deferredDeliveryServiceOptions) + "]";
    }
}
