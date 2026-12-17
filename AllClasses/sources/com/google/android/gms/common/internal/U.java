package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class U implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V f10378a;

    public /* synthetic */ U(V r12) {
        Objects.requireNonNull(r12);
        this.f10378a = r12;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r9) {
        int r02 = r9.what;
        if (r02 == 0) goto L24;
        if (r02 == 1) goto L6;
        return false;
    L6:
        V r03 = this.f10378a;
        HashMap r42 = r03.f10379d;
        monitor-enter(r42);
        S r92 = (S) r9.obj;     // Catch: Throwable -> L17
        T r04 = (T) r03.f10379d.get(r92);     // Catch: Throwable -> L17
        if (r04 != null) goto L11;
    L20:
        monitor-exit(r42);     // Catch: Throwable -> L17
        return true;
    L11:
        if (r04.f10373b != 3) goto L20;
        String r52 = String.valueOf(r92);     // Catch: Throwable -> L17
        StringBuilder r7 = new StringBuilder(r52.length() + 47);     // Catch: Throwable -> L17
        r7.append("Timeout waiting for ServiceConnection callback ");     // Catch: Throwable -> L17
        r7.append(r52);     // Catch: Throwable -> L17
        Log.e("GmsClientSupervisor", r7.toString(), new Exception());     // Catch: Throwable -> L17
        ComponentName r12 = r04.f10377f;     // Catch: Throwable -> L17
        if (r12 != null) goto L15;
        r92.getClass();     // Catch: Throwable -> L17
        r12 = null;
    L15:
        if (r12 != null) goto L19;
        String r93 = r92.f10370b;     // Catch: Throwable -> L17
        I.g(r93);     // Catch: Throwable -> L17
        r12 = new ComponentName(r93, "unknown");     // Catch: Throwable -> L17
    L19:
        r04.onServiceDisconnected(r12);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    L24:
        V r05 = this.f10378a;
        HashMap r13 = r05.f10379d;
        monitor-enter(r13);
        S r94 = (S) r9.obj;     // Catch: Throwable -> L34
        T r43 = (T) r05.f10379d.get(r94);     // Catch: Throwable -> L34
        if (r43 != null) goto L29;
    L36:
        monitor-exit(r13);     // Catch: Throwable -> L34
        return true;
    L29:
        if (r43.f10372a.isEmpty() == false) goto L36;
        if (r43.f10374c == false) goto L33;
        S r53 = r43.f10376e;     // Catch: Throwable -> L34
        V r6 = r43.g;     // Catch: Throwable -> L34
        r6.f10381f.removeMessages(1, r53);     // Catch: Throwable -> L34
        r6.g.a(r6.f10380e, r43);     // Catch: Throwable -> L34
        r43.f10374c = false;     // Catch: Throwable -> L34
        r43.f10373b = 2;     // Catch: Throwable -> L34
    L33:
        r05.f10379d.remove(r94);     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        throw th;
    }
}
