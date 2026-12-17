package com.google.android.gms.common.internal;

import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Message;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.common.internal.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0878m {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f10421a = null;

    /* renamed from: b, reason: collision with root package name */
    public static V f10422b;

    /* renamed from: c, reason: collision with root package name */
    public static HandlerThread f10423c;

    static {
        f10421a = new Object();
    }

    public static HandlerThread a() {
        Object r02 = f10421a;
        monitor-enter(r02);
        HandlerThread r12 = f10423c;     // Catch: Throwable -> L8
        if (r12 == null) goto L10;
        monitor-exit(r02);     // Catch: Throwable -> L8
        return r12;
    L10:
        HandlerThread r13 = new HandlerThread("GoogleApiHandler", 9);     // Catch: Throwable -> L8
        f10423c = r13;     // Catch: Throwable -> L8
        r13.start();     // Catch: Throwable -> L8
        HandlerThread r14 = f10423c;     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        return r14;
    L8:
        th = move-exception;
        throw th;
    }

    public abstract com.google.android.gms.common.a b(S r12, N r22, String r32, Executor r42);

    public final void c(String r42, String r52, ServiceConnection r6, boolean r7) {
        S r02 = new S(r42, r52, r7);
        V r43 = (V) this;
        I.h(r6, "ServiceConnection must not be null");
        HashMap r53 = r43.f10379d;
        monitor-enter(r53);
        T r22 = (T) r53.get(r02);     // Catch: Throwable -> L11
        if (r22 != null) goto L7;
        String r62 = r02.toString();     // Catch: Throwable -> L11
        StringBuilder r03 = new StringBuilder(r62.length() + 50);     // Catch: Throwable -> L11
        r03.append("Nonexistent connection status for service config: ");     // Catch: Throwable -> L11
        r03.append(r62);     // Catch: Throwable -> L11
        throw new IllegalStateException(r03.toString());     // Catch: Throwable -> L11
    L7:
        if (r22.f10372a.containsKey(r6) == false) goto L15;
        r22.f10372a.remove(r6);     // Catch: Throwable -> L11
        if (r22.f10372a.isEmpty() == false) goto L13;
        Message r63 = r43.f10381f.obtainMessage(0, r02);     // Catch: Throwable -> L11
        r43.f10381f.sendMessageDelayed(r63, r43.f10382h);     // Catch: Throwable -> L11
    L13:
        monitor-exit(r53);     // Catch: Throwable -> L11
        return;
    L15:
        String r64 = r02.toString();     // Catch: Throwable -> L11
        StringBuilder r12 = new StringBuilder(r64.length() + 76);     // Catch: Throwable -> L11
        r12.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");     // Catch: Throwable -> L11
        r12.append(r64);     // Catch: Throwable -> L11
        throw new IllegalStateException(r12.toString());     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }
}
