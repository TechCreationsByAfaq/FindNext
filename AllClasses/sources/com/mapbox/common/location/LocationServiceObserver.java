package com.mapbox.common.location;

/* loaded from: classes.dex */
public interface LocationServiceObserver {
    void onAccuracyAuthorizationChanged(AccuracyAuthorization r12);

    void onAvailabilityChanged(boolean r12);

    void onPermissionStatusChanged(PermissionStatus r12);
}
