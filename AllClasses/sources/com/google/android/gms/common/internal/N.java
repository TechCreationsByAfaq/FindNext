package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* loaded from: classes.dex */
public final class N implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final int f10362a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0871f f10363b;

    public N(AbstractC0871f r12, int r22) {
        Objects.requireNonNull(r12);
        this.f10363b = r12;
        this.f10362a = r22;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r42, IBinder r52) {
        AbstractC0871f r43 = this.f10363b;
        if (r52 != null) goto L6;
        r43.zzf(16);
        return;
    L6:
        Object r02 = r43.zzh();
        monitor-enter(r02);
        IInterface r12 = r52.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");     // Catch: Throwable -> L13
        if (r12 != null) goto L11;
    L15:
        r r13 = new H(r52);     // Catch: Throwable -> L13
    L16:
        r43.zzi(r13);     // Catch: Throwable -> L13
        monitor-exit(r02);     // Catch: Throwable -> L13
        this.f10363b.zzb(0, null, this.f10362a);
        return;
    L11:
        if ((r12 instanceof r) == false) goto L15;
        r13 = (r) r12;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r42) {
        AbstractC0871f r43 = this.f10363b;
        Object r02 = r43.zzh();
        monitor-enter(r02);
        r43.zzi(null);     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        AbstractC0871f r44 = this.f10363b;
        int r03 = this.f10362a;
        Handler r45 = r44.zzb;
        r45.sendMessage(r45.obtainMessage(6, r03, 1));
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
