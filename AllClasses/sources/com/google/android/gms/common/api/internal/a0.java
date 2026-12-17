package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zau;

/* loaded from: classes.dex */
public final class a0 extends zau {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f10233a;

    public a0(b0 r12, Looper r22) {
        this.f10233a = r12;
        super(r22);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r6) {
        int r02 = r6.what;
        if (r02 != 0) goto L5;
        com.google.android.gms.common.api.t r62 = (com.google.android.gms.common.api.t) r6.obj;
        Object r03 = this.f10233a.f10239b;
        monitor-enter(r03);
        b0 r12 = this.f10233a.f10238a;     // Catch: Throwable -> L15
        com.google.android.gms.common.internal.I.g(r12);     // Catch: Throwable -> L15
        if (r62 != null) goto L17;
        r12.c(new Status(13, "Transform returned null", null, null));     // Catch: Throwable -> L15
    L18:
        monitor-exit(r03);     // Catch: Throwable -> L15
        return;
    L17:
        r12.b(r62);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r02 == 1) goto L8;
        Log.e("TransformedResultImpl", "TransformationResultHandler received unknown message type: " + r02);
        return;
    L8:
        RuntimeException r63 = (RuntimeException) r6.obj;
        Log.e("TransformedResultImpl", "Runtime exception on the transformation worker thread: ".concat(String.valueOf(r63.getMessage())));
        throw r63;
    }
}
