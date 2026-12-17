package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Message;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class T implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f10372a;

    /* renamed from: b, reason: collision with root package name */
    public int f10373b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10374c;

    /* renamed from: d, reason: collision with root package name */
    public IBinder f10375d;

    /* renamed from: e, reason: collision with root package name */
    public final S f10376e;

    /* renamed from: f, reason: collision with root package name */
    public ComponentName f10377f;
    public final /* synthetic */ V g;

    public T(V r12, S r22) {
        Objects.requireNonNull(r12);
        this.g = r12;
        this.f10376e = r22;
        this.f10372a = new HashMap();
        this.f10373b = 2;
    }

    public final com.google.android.gms.common.a a(String r10, Executor r11) {
        Intent r52 = K.a(this.g.f10380e, this.f10376e);     // Catch: J -> L19
        this.f10373b = 3;
        StrictMode.VmPolicy r02 = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT < 31) goto L27;
        StrictMode.setVmPolicy(G2.g.a(new StrictMode.VmPolicy.Builder(r02)).build());
    L27:
        V r12 = this.g;     // Catch: Throwable -> L10
        F2.a r22 = r12.g;     // Catch: Throwable -> L10
        Context r32 = r12.f10380e;     // Catch: Throwable -> L10
        S r8 = this.f10376e;     // Catch: Throwable -> L10
        boolean r102 = r22.b(r32, r10, r52, this, r11);     // Catch: Throwable -> L10
        this.f10374c = r102;     // Catch: Throwable -> L10
        if (r102 == false) goto L13;
        Message r103 = r12.f10381f.obtainMessage(1, r8);     // Catch: Throwable -> L10
        r12.f10381f.sendMessageDelayed(r103, r12.f10383i);     // Catch: Throwable -> L10
        com.google.android.gms.common.a r104 = com.google.android.gms.common.a.f10146e;     // Catch: Throwable -> L10
    L9:
        StrictMode.setVmPolicy(r02);
        return r104;
    L13:
        this.f10373b = 2;     // Catch: Throwable -> L10
        r12.g.a(r12.f10380e, this);     // Catch: Throwable -> L10 IllegalArgumentException -> L22
    L15:
        r104 = new com.google.android.gms.common.a(16);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        StrictMode.setVmPolicy(r02);
        throw th;
    L19:
        e = move-exception;
        return e.f10357a;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName r12) {
        onServiceDisconnected(r12);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r52, IBinder r6) {
        V r02 = this.g;
        HashMap r12 = r02.f10379d;
        monitor-enter(r12);
        r02.f10381f.removeMessages(1, this.f10376e);     // Catch: Throwable -> L8
        this.f10375d = r6;     // Catch: Throwable -> L8
        this.f10377f = r52;     // Catch: Throwable -> L8
        Iterator r03 = this.f10372a.values().iterator();     // Catch: Throwable -> L8
    L6:
        if (r03.hasNext() == false) goto L10;
        ((ServiceConnection) r03.next()).onServiceConnected(r52, r6);     // Catch: Throwable -> L8
        goto L6
    L10:
        this.f10373b = 1;     // Catch: Throwable -> L8
        monitor-exit(r12);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r52) {
        V r02 = this.g;
        HashMap r12 = r02.f10379d;
        monitor-enter(r12);
        r02.f10381f.removeMessages(1, this.f10376e);     // Catch: Throwable -> L8
        this.f10375d = null;     // Catch: Throwable -> L8
        this.f10377f = r52;     // Catch: Throwable -> L8
        Iterator r03 = this.f10372a.values().iterator();     // Catch: Throwable -> L8
    L6:
        if (r03.hasNext() == false) goto L10;
        ((ServiceConnection) r03.next()).onServiceDisconnected(r52);     // Catch: Throwable -> L8
        goto L6
    L10:
        this.f10373b = 2;     // Catch: Throwable -> L8
        monitor-exit(r12);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
