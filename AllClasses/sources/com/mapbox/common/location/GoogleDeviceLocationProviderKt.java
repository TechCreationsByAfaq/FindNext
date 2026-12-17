package com.mapbox.common.location;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class GoogleDeviceLocationProviderKt {
    private static GooglePlayServicesHelper googlePlayServicesHelper;

    static {
        googlePlayServicesHelper = new GoogleDeviceLocationProviderKt$googlePlayServicesHelper$1();
    }

    public static final GooglePlayServicesHelper getGooglePlayServicesHelper() {
        return googlePlayServicesHelper;
    }

    public static final void setGooglePlayServicesHelper(GooglePlayServicesHelper r12) {
        l.g(r12, "<set-?>");
        googlePlayServicesHelper = r12;
    }
}
