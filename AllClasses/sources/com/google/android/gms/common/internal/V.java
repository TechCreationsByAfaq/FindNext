package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.internal.common.zzg;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class V extends AbstractC0878m {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f10379d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f10380e;

    /* renamed from: f, reason: collision with root package name */
    public volatile zzg f10381f;
    public final F2.a g;

    /* renamed from: h, reason: collision with root package name */
    public final long f10382h;

    /* renamed from: i, reason: collision with root package name */
    public final long f10383i;

    public V(Context r22, Looper r32) {
        this.f10379d = new HashMap();
        U r02 = new U(this);
        this.f10380e = r22.getApplicationContext();
        this.f10381f = new zzg(r32, r02);
        if (F2.a.f2251b != null) goto L15;
        Object r23 = F2.a.f2250a;
        monitor-enter(r23);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (F2.a.f2251b != null) goto L11;
        F2.a r33 = new F2.a();     // Catch: Throwable -> L9
        new ConcurrentHashMap();     // Catch: Throwable -> L9
        F2.a.f2251b = r33;     // Catch: Throwable -> L9
    L11:
        monitor-exit(r23);     // Catch: Throwable -> L9
    L15:
        F2.a r24 = F2.a.f2251b;
        I.g(r24);
        this.g = r24;
        this.f10382h = 5000;
        this.f10383i = 300000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0878m
    public final com.google.android.gms.common.a b(S r7, N r8, String r9, Executor r10) {
        HashMap r02 = this.f10379d;
        monitor-enter(r02);
        T r22 = (T) r02.get(r7);     // Catch: Throwable -> L9
        com.google.android.gms.common.a r32 = null;
        if (r10 != null) goto L7;
        r10 = null;
    L7:
        if (r22 != null) goto L11;
        r22 = new T(this, r7);     // Catch: Throwable -> L9
        r22.f10372a.put(r8, r8);     // Catch: Throwable -> L9
        r32 = r22.a(r9, r10);     // Catch: Throwable -> L9
        r02.put(r7, r22);     // Catch: Throwable -> L9
    L21:
        if (r22.f10374c == false) goto L25;
        com.google.android.gms.common.a r72 = com.google.android.gms.common.a.f10146e;     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r72;
    L25:
        if (r32 != null) goto L27;
        r32 = new com.google.android.gms.common.a(-1);     // Catch: Throwable -> L9
    L27:
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r32;
    L11:
        this.f10381f.removeMessages(0, r7);     // Catch: Throwable -> L9
        if (r22.f10372a.containsKey(r8) == true) goto L29;
        r22.f10372a.put(r8, r8);     // Catch: Throwable -> L9
        int r73 = r22.f10373b;     // Catch: Throwable -> L9
        if (r73 != 1) goto L16;
        r8.onServiceConnected(r22.f10377f, r22.f10375d);     // Catch: Throwable -> L9
        goto L21
    L16:
        if (r73 != 2) goto L21;
        r32 = r22.a(r9, r10);     // Catch: Throwable -> L9
        goto L21
    L29:
        String r74 = r7.toString();     // Catch: Throwable -> L9
        StringBuilder r102 = new StringBuilder(r74.length() + 81);     // Catch: Throwable -> L9
        r102.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");     // Catch: Throwable -> L9
        r102.append(r74);     // Catch: Throwable -> L9
        throw new IllegalStateException(r102.toString());     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }
}
