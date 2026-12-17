package com.mapbox.common.location;

import android.os.Looper;
import com.mapbox.common.Cancelable;

/* loaded from: classes.dex */
public interface LocationProvider {
    void addLocationObserver(LocationObserver r12);

    void addLocationObserver(LocationObserver r12, Looper r22);

    Cancelable getLastLocation(GetLocationCallback r12);

    void removeLocationObserver(LocationObserver r12);
}
