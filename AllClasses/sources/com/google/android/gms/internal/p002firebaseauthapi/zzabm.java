package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import i3.r;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzabm implements zzafv<zzajj> {
    private final /* synthetic */ zzael zza;
    private final /* synthetic */ zzafv zzb;
    private final /* synthetic */ zzabj zzc;

    public zzabm(zzabj r12, zzael r22, zzafv r32) {
        this.zza = r22;
        this.zzb = r32;
        Objects.requireNonNull(r12);
        this.zzc = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        this.zzb.zza(r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final void zza(zzajj r19) {
        zzajj r12 = r19;
        if (TextUtils.isEmpty(r12.zze()) == true) goto L6;
        Status r22 = new Status(17025, null, null, null);
        this.zza.zza(r22, new r(null, null, r12.zzc(), r12.zze(), true));
        return;
    L6:
        zzahv r11 = new zzahv(r12.zzd(), r12.zzb(), Long.valueOf(r12.zza()), "Bearer");
        zzaar.zza(this.zzc.zza, r11, null, "phone", Boolean.valueOf(r12.zzf()), null, this.zza, this.zzb);
    }
}
