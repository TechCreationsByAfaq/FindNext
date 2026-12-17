package com.mapbox.common.location;

import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class ProxyGoogleFusedLocationProviderClient$Companion$available$2 extends m implements B5.a {
    public static final ProxyGoogleFusedLocationProviderClient$Companion$available$2 INSTANCE = null;

    static {
        INSTANCE = new ProxyGoogleFusedLocationProviderClient$Companion$available$2();
    }

    public ProxyGoogleFusedLocationProviderClient$Companion$available$2() {
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // B5.a
    public final Boolean invoke() {
        return Boolean.valueOf(GoogleDeviceLocationProviderKt.getGooglePlayServicesHelper().isGooglePlayServicesLocationAvailable());
    }
}
