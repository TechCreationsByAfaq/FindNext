package com.mapbox.common.location;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class IncompatibleGooglePlayServicesActivityRecognitionVersion extends Exception {
    public IncompatibleGooglePlayServicesActivityRecognitionVersion(Exception r22) {
        l.g(r22, "cause");
        super("Incompatible Google Play Services activity recognition version found. Please check https://docs.mapbox.com/android/maps/guides/user-location/ for more details.", r22);
    }
}
