package com.google.android.gms.internal.location;

import Q2.C0453h;
import Q2.E;
import com.google.android.gms.common.api.internal.C0857q;

/* loaded from: classes.dex */
final class zzdq extends E {
    private C0857q zza;

    public zzdq(C0857q r22) {
        super("com.google.android.gms.location.IDeviceOrientationListener");
        this.zza = r22;
    }

    public final synchronized void zzc(C0857q r22) {
        monitor-enter(this);
        C0857q r02 = this.zza;     // Catch: Throwable -> L8
        if (r02 == r22) goto L10;
        r02.a();     // Catch: Throwable -> L8
        this.zza = r22;     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // Q2.F
    public final void zzd(C0453h r32) {
        monitor-enter(this);
        C0857q r02 = this.zza;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        r02.b(new zzdp(this, r32));
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void zze() {
        monitor-enter(this);
        this.zza.a();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
