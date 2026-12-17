package com.mapbox.common;

import java.util.List;

/* loaded from: classes.dex */
public interface SdkInfoRegistryInterface {
    List<SdkInformation> getSdkInformation();

    void registerSdkInformation(SdkInformation r12);
}
