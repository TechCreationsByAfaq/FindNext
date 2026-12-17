package com.mapbox.common.location;

import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class AndroidDeviceLocationProvider$getLastLocation$1$1 extends m implements B5.a {
    final /* synthetic */ GetLocationCallback $callback;
    final /* synthetic */ android.location.Location $location;

    public AndroidDeviceLocationProvider$getLastLocation$1$1(GetLocationCallback r12, android.location.Location r22) {
        this.$callback = r12;
        this.$location = r22;
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m16invoke();
        return C1514n.f14137a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m16invoke() {
        this.$callback.run(LocationServiceUtils.toCommonLocation(this.$location));
    }
}
