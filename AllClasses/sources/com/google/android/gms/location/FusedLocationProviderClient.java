package com.google.android.gms.location;

import Q2.C0451f;
import Q2.C0455j;
import Q2.InterfaceC0454i;
import Q2.n;
import Q2.o;
import Q2.p;
import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.common.api.internal.C0842b;
import com.google.android.gms.common.api.q;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public interface FusedLocationProviderClient extends q {

    @Deprecated
    public static final String KEY_MOCK_LOCATION = "mockLocation";

    @Deprecated
    public static final String KEY_VERTICAL_ACCURACY = "verticalAccuracy";

    Task<Void> flushLocations();

    @Override // com.google.android.gms.common.api.q
    /* synthetic */ C0842b getApiKey();

    Task<Location> getCurrentLocation(int r12, CancellationToken r22);

    Task<Location> getCurrentLocation(C0451f r12, CancellationToken r22);

    Task<Location> getLastLocation();

    Task<Location> getLastLocation(n r12);

    Task<LocationAvailability> getLocationAvailability();

    @Deprecated
    Task<Void> removeDeviceOrientationUpdates(InterfaceC0454i r12);

    Task<Void> removeLocationUpdates(o r12);

    Task<Void> removeLocationUpdates(p r12);

    Task<Void> removeLocationUpdates(PendingIntent r12);

    @Deprecated
    Task<Void> requestDeviceOrientationUpdates(C0455j r12, InterfaceC0454i r22, Looper r32);

    @Deprecated
    Task<Void> requestDeviceOrientationUpdates(C0455j r12, Executor r22, InterfaceC0454i r32);

    Task<Void> requestLocationUpdates(LocationRequest r12, o r22, Looper r32);

    Task<Void> requestLocationUpdates(LocationRequest r12, p r22, Looper r32);

    Task<Void> requestLocationUpdates(LocationRequest r12, PendingIntent r22);

    Task<Void> requestLocationUpdates(LocationRequest r12, Executor r22, o r32);

    Task<Void> requestLocationUpdates(LocationRequest r12, Executor r22, p r32);

    Task<Void> setMockLocation(Location r12);

    Task<Void> setMockMode(boolean r12);
}
