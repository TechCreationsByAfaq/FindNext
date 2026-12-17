package com.mapbox.common.location;

import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class GoogleDeviceLocationProvider$getLastLocation$1$1$1$1 extends m implements B5.a {
    final /* synthetic */ GetLocationCallback $callback;
    final /* synthetic */ android.location.Location $location;

    public GoogleDeviceLocationProvider$getLastLocation$1$1$1$1(GetLocationCallback r12, android.location.Location r22) {
        this.$callback = r12;
        this.$location = r22;
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m20invoke();
        return C1514n.f14137a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m20invoke() {
        GetLocationCallback r02 = this.$callback;
        android.location.Location r12 = this.$location;
        l.f(r12, "location");
        r02.run(LocationServiceUtils.toCommonLocation(r12));
    }
}
