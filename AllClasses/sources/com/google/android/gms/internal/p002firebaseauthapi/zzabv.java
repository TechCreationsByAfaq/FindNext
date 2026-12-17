package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzabv implements zzafv<zzagy> {
    private final /* synthetic */ zzael zza;
    private final /* synthetic */ zzabw zzb;

    public zzabv(zzabw r12, zzael r22) {
        this.zza = r22;
        Objects.requireNonNull(r12);
        this.zzb = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        Status r23 = h.V(r22);
        this.zza.zza(r23);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzagy r11) {
        zzagy r112 = r11;
        long r02 = zzahx.zza(r112.zza());
        zzahv r32 = new zzahv(r112.zzb(), r112.zza(), Long.valueOf(r02), "Bearer");
        zzaar.zza(this.zzb.zza, r32, null, null, Boolean.FALSE, null, this.zza, this);
    }
}
