package com.mapbox.common.location;

import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class AndroidDeviceLocationProvider$getLastLocation$3$1 extends m implements B5.a {
    final /* synthetic */ GetLocationCallback $callback;

    public AndroidDeviceLocationProvider$getLastLocation$3$1(GetLocationCallback r12) {
        this.$callback = r12;
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m18invoke();
        return C1514n.f14137a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m18invoke() {
        this.$callback.run(null);
    }
}
