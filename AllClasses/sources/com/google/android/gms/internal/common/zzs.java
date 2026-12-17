package com.google.android.gms.internal.common;

/* loaded from: classes.dex */
final class zzs extends zzv {
    final /* synthetic */ zzp zza;

    public zzs(zzw r12, CharSequence r22, zzp r32) {
        this.zza = r32;
        super(r12, r22);
    }

    @Override // com.google.android.gms.internal.common.zzv
    public final int zzc(int r52) {
        CharSequence r02 = this.zzb;
        int r12 = r02.length();
        zzr.zzc(r52, r12, "index");
    L3:
        if (r52 >= r12) goto L8;
        if (this.zza.zza(r02.charAt(r52)) == true) goto L12;
        r52 = r52 + 1;
        goto L3
    L12:
        return r52;
    L8:
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzv
    public final int zzd(int r12) {
        return r12 + 1;
    }
}
