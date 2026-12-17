package com.google.android.gms.common.api.internal;

import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zau;

/* renamed from: com.google.android.gms.common.api.internal.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC0847g extends zau {
    public final void a(com.google.android.gms.common.api.w r22, com.google.android.gms.common.api.v r32) {
        int r02 = BasePendingResult.zad;
        com.google.android.gms.common.internal.I.g(r22);
        sendMessage(obtainMessage(1, new Pair(r22, r32)));
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r42) {
        int r02 = r42.what;
        if (r02 != 1) goto L5;
        Pair r43 = (Pair) r42.obj;
        com.google.android.gms.common.api.w r03 = (com.google.android.gms.common.api.w) r43.first;
        com.google.android.gms.common.api.v r44 = (com.google.android.gms.common.api.v) r43.second;
        b0 r04 = (b0) r03;     // Catch: RuntimeException -> L22
        Object r12 = r04.f10239b;     // Catch: RuntimeException -> L22
        monitor-enter(r12);     // Catch: RuntimeException -> L22
    L19:
        th = move-exception;
        throw th;     // Catch: RuntimeException -> L22
    L14:
        if (r44.getStatus().b() == false) goto L16;
        com.google.android.gms.common.api.p r05 = (com.google.android.gms.common.api.p) r04.f10240c.get();     // Catch: Throwable -> L19
    L17:
        monitor-exit(r12);     // Catch: Throwable -> L19
        return;
    L16:
        r04.c(r44.getStatus());     // Catch: Throwable -> L19
    L22:
        e = move-exception;
        BasePendingResult.zal(r44);
        throw e;
    L5:
        if (r02 == 2) goto L8;
        Log.wtf("BasePendingResult", f5.f.q(r02, "Don't know how to handle message: "), new Exception());
        return;
    L8:
        ((BasePendingResult) r42.obj).forceFailureUnlessReady(Status.f10161m);
    }
}
