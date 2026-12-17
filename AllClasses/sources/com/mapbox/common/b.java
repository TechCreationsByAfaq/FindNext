package com.mapbox.common;

import com.mapbox.bindgen.Expected;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10908a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f10909b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Expected f10910c;

    public /* synthetic */ b(Map.Entry r12, Expected r22, int r32) {
        this.f10908a = r32;
        this.f10909b = r12;
        this.f10910c = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f10908a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        LifecycleMonitorAndroid.a(this.f10909b, this.f10910c);
        return;
    L6:
        LifecycleMonitorAndroid.d(this.f10909b, this.f10910c);
    }
}
