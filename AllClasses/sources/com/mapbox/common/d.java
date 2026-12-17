package com.mapbox.common;

import android.content.Context;
import android.os.Looper;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10915a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f10916b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Looper f10917c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.c f10918d;

    public /* synthetic */ d(Context r12, Looper r22, B5.c r32, int r42) {
        this.f10915a = r42;
        this.f10916b = r12;
        this.f10917c = r22;
        this.f10918d = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f10915a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        B5.c r02 = this.f10918d;
        LifecycleUtils.a(this.f10916b, this.f10917c, r02);
        return;
    L6:
        B5.c r03 = this.f10918d;
        LifecycleUtils.d(this.f10916b, this.f10917c, r03);
    }
}
