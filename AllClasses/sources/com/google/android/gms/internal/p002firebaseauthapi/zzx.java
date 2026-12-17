package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzx extends zzaa {
    private final /* synthetic */ zzm zzb;

    public zzx(zzt r12, CharSequence r22, zzm r32) {
        this.zzb = r32;
        super(r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaa
    public final int zza(int r12) {
        return this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaa
    public final int zzb(int r22) {
        if (this.zzb.zza(r22) == true) goto L5;
        return -1;
    L5:
        return this.zzb.zzb();
    }
}
