package com.mapbox.common;

import com.mapbox.common.Reachability;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10919a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f10920b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10921c;

    public /* synthetic */ e(int r12, Object r22, boolean r32) {
        this.f10919a = r12;
        this.f10921c = r22;
        this.f10920b = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f10919a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        LifecycleUtils.f((B5.c) this.f10921c, this.f10920b);
        return;
    L6:
        Reachability.ReachabilityOfflineSwitchObserver.a((Reachability.ReachabilityOfflineSwitchObserver) this.f10921c, this.f10920b);
    }
}
