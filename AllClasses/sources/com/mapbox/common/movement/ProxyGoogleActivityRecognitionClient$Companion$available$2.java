package com.mapbox.common.movement;

import B5.a;
import com.mapbox.common.location.GoogleDeviceLocationProviderKt;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class ProxyGoogleActivityRecognitionClient$Companion$available$2 extends m implements a {
    public static final ProxyGoogleActivityRecognitionClient$Companion$available$2 INSTANCE = null;

    static {
        INSTANCE = new ProxyGoogleActivityRecognitionClient$Companion$available$2();
    }

    public ProxyGoogleActivityRecognitionClient$Companion$available$2() {
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // B5.a
    public final Boolean invoke() {
        return Boolean.valueOf(GoogleDeviceLocationProviderKt.getGooglePlayServicesHelper().isGooglePlayActivityRecognitionAvailable());
    }
}
