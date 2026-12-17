package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.C0855o;
import com.google.android.gms.common.api.internal.C0857q;
import com.google.android.gms.common.api.internal.InterfaceC0862w;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzbh implements InterfaceC0862w, zzdr {
    final /* synthetic */ zzbi zza;
    private final zzbg zzb;
    private C0857q zzc;
    private boolean zzd;

    public zzbh(zzbi r12, C0857q r22, zzbg r32) {
        this.zza = r12;
        this.zzd = true;
        this.zzc = r22;
        this.zzb = r32;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0862w
    public final void accept(Object r42, Object r52) {
        zzdz r43 = (zzdz) r42;
        TaskCompletionSource r53 = (TaskCompletionSource) r52;
        monitor-enter(this);
        C0855o r02 = this.zzc.f10296c;     // Catch: Throwable -> L11
        boolean r12 = this.zzd;     // Catch: Throwable -> L11
        this.zzc.a();     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        if (r02 != null) goto L9;
        r53.setResult(Boolean.FALSE);
        return;
    L9:
        this.zzb.zza(r43, r02, r12, r53);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.location.zzdr
    public final synchronized C0857q zza() {
        monitor-enter(this);
        C0857q r02 = this.zzc;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r02;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.location.zzdr
    public final synchronized void zzb(C0857q r22) {
        monitor-enter(this);
        C0857q r02 = this.zzc;     // Catch: Throwable -> L8
        if (r02 == r22) goto L10;
        r02.a();     // Catch: Throwable -> L8
        this.zzc = r22;     // Catch: Throwable -> L8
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
        monitor-enter(this);
        this.zzd = false;     // Catch: Throwable -> L9
        C0855o r02 = this.zzc.f10296c;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        if (r02 == null) goto L14;
        this.zza.doUnregisterEventListener(r02, 2441);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
