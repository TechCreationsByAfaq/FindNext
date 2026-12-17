package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes.dex */
public final class M extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public Context f10203a;

    /* renamed from: b, reason: collision with root package name */
    public final L f10204b;

    public M(L r12) {
        this.f10204b = r12;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r32, Intent r42) {
        Uri r33 = r42.getData();
        if (r33 == null) goto L5;
        String r34 = r33.getSchemeSpecificPart();
    L7:
        if ("com.google.android.gms".equals(r34) == false) goto L22;
        j0 r35 = (j0) this.f10204b;
        l0 r02 = (l0) r35.f10279b.f10282c;
        r02.f10285b.set(null);
        r02.b();
        Dialog r36 = r35.f10278a;
        if (r36.isShowing() == false) goto L11;
        r36.dismiss();
    L11:
        monitor-enter(this);
        Context r37 = this.f10203a;     // Catch: Throwable -> L15
        if (r37 == null) goto L17;
        r37.unregisterReceiver(this);     // Catch: Throwable -> L15
    L17:
        this.f10203a = null;     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    L22:
        return;
    L5:
        r34 = null;
        goto L7
    }
}
