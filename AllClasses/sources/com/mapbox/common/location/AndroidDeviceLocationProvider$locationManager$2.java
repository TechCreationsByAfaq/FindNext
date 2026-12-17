package com.mapbox.common.location;

import android.content.Context;
import android.location.LocationManager;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class AndroidDeviceLocationProvider$locationManager$2 extends m implements B5.a {
    final /* synthetic */ Context $context;

    public AndroidDeviceLocationProvider$locationManager$2(Context r12) {
        this.$context = r12;
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // B5.a
    public final LocationManager invoke() {
        Object r02 = this.$context.getSystemService("location");
        l.e(r02, "null cannot be cast to non-null type android.location.LocationManager");
        return (LocationManager) r02;
    }
}
