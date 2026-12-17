package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.common.api.internal.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C0844d implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: e, reason: collision with root package name */
    public static final ComponentCallbacks2C0844d f10241e = null;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f10242a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f10243b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f10244c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10245d;

    static {
        f10241e = new ComponentCallbacks2C0844d();
    }

    public ComponentCallbacks2C0844d() {
        this.f10242a = new AtomicBoolean();
        this.f10243b = new AtomicBoolean();
        this.f10244c = new ArrayList();
        this.f10245d = false;
    }

    public static void b(Application r22) {
        ComponentCallbacks2C0844d r02 = f10241e;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r02.f10245d == true) goto L9;
        r22.registerActivityLifecycleCallbacks(r02);     // Catch: Throwable -> L7
        r22.registerComponentCallbacks(r02);     // Catch: Throwable -> L7
        r02.f10245d = true;     // Catch: Throwable -> L7
    L9:
        monitor-exit(r02);     // Catch: Throwable -> L7
    }

    public final void a(InterfaceC0843c r32) {
        ComponentCallbacks2C0844d r02 = f10241e;
        monitor-enter(r02);
        this.f10244c.add(r32);     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void c(boolean r42) {
        ComponentCallbacks2C0844d r02 = f10241e;
        monitor-enter(r02);
        Iterator r12 = this.f10244c.iterator();     // Catch: Throwable -> L8
    L6:
        if (r12.hasNext() == false) goto L10;
        ((InterfaceC0843c) r12.next()).a(r42);     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r32, Bundle r42) {
        AtomicBoolean r33 = this.f10243b;
        boolean r43 = this.f10242a.compareAndSet(true, false);
        r33.set(true);
        if (r43 == false) goto L6;
        c(false);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r12) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r12) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r42) {
        AtomicBoolean r43 = this.f10243b;
        boolean r02 = this.f10242a.compareAndSet(true, false);
        r43.set(true);
        if (r02 == false) goto L6;
        c(false);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r12, Bundle r22) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r12) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r12) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration r12) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r32) {
        if (r32 == 20) goto L5;
        return;
    L5:
        if (this.f10242a.compareAndSet(false, true) == false) goto L9;
        this.f10243b.set(true);
        c(true);
        return;
    }
}
