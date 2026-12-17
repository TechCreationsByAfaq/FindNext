package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.C0857q;

/* loaded from: classes.dex */
final class zzaz implements zzdr {
    private C0857q zza;

    public zzaz(C0857q r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.location.zzdr
    public final synchronized C0857q zza() {
        monitor-enter(this);
        C0857q r02 = this.zza;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r02;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.location.zzdr
    public final synchronized void zzb(C0857q r22) {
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

    @Override // com.google.android.gms.internal.location.zzdr
    public final void zzc() {
    }
}
