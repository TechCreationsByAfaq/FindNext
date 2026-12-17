package com.mapbox.common.location;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.mapbox.common.location.BaseDeviceLocationProvider;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements OnFailureListener, OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f10927a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10928b;

    public /* synthetic */ b(Object r12, Object r22) {
        this.f10927a = r12;
        this.f10928b = r22;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task r32) {
        GoogleDeviceLocationProvider.h((BaseDeviceLocationProvider.LocationCancelable) this.f10927a, (GetLocationCallback) this.f10928b, r32);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception r32) {
        GoogleDeviceLocationProvider.b((PermissionStatus) this.f10927a, (GoogleDeviceLocationProvider) this.f10928b, r32);
    }
}
