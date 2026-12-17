package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public class CrashEvent implements Serializable {
    private final String appStartDate;
    private final HashMap<String, String> customData;
    private final boolean isSilent;
    private final String threadDetails;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public CrashEvent(boolean r12, String r22, String r32, HashMap<String, String> r42) {
        this.isSilent = r12;
        this.threadDetails = r22;
        this.appStartDate = r32;
        this.customData = r42;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L23:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L23;
        CrashEvent r53 = (CrashEvent) r52;
        if (this.isSilent == r53.isSilent) goto L14;
        return false;
    L14:
        if (Objects.equals(this.threadDetails, r53.threadDetails) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.appStartDate, r53.appStartDate) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.customData, r53.customData) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public String getAppStartDate() {
        return this.appStartDate;
    }

    public HashMap<String, String> getCustomData() {
        return this.customData;
    }

    public boolean getIsSilent() {
        return this.isSilent;
    }

    public String getThreadDetails() {
        return this.threadDetails;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.isSilent), this.threadDetails, this.appStartDate, this.customData});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[isSilent: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.isSilent)));
        r02.append(", threadDetails: ");
        r.z(this.threadDetails, r02, ", appStartDate: ");
        r.z(this.appStartDate, r02, ", customData: ");
        r02.append(RecordUtils.fieldToString(this.customData));
        r02.append("]");
        return r02.toString();
    }
}
