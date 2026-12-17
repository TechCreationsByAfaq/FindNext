package com.mapbox.common.location;

import com.google.android.gms.tasks.OnSuccessListener;
import com.mapbox.common.module.cronet.LazyEngine;
import com.mapbox.common.movement.GoogleActivityRecognition;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10925a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.c f10926b;

    public /* synthetic */ a(B5.c r12, int r22) {
        this.f10925a = r22;
        this.f10926b = r12;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object r22) {
        switch(this.f10925a) {
            case 0: goto L14;
            case 1: goto L12;
            case 2: goto L10;
            case 3: goto L8;
            case 4: goto L6;
            default: goto L4;
        };
    L4:
        GoogleActivityRecognition.Companion.b(this.f10926b, r22);
        return;
    L6:
        LazyEngine.a(this.f10926b, r22);
        return;
    L8:
        GoogleDeviceLocationProvider.g(this.f10926b, r22);
        return;
    L10:
        GoogleDeviceLocationProvider.c(this.f10926b, r22);
        return;
    L12:
        GoogleDeviceLocationProvider.e(this.f10926b, r22);
        return;
    L14:
        GoogleDeviceLocationProvider.j(this.f10926b, r22);
    }
}
