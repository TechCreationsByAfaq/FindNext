package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzy extends zzaa {
    private final /* synthetic */ zzf zzb;

    public zzy(zzt r12, CharSequence r22, zzf r32) {
        this.zzb = r32;
        super(r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaa
    public final int zza(int r12) {
        return r12 + 1;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaa
    public final int zzb(int r32) {
        return this.zzb.zza(this.zza, r32);
    }
}
