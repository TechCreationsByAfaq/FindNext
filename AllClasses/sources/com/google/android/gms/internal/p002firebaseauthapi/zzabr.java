package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzabr implements zzafv<zzajl> {
    private final /* synthetic */ zzael zza;
    private final /* synthetic */ zzabs zzb;

    public zzabr(zzabs r12, zzael r22) {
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
    public final /* synthetic */ void zza(zzajl r11) {
        zzajl r112 = r11;
        if (TextUtils.isEmpty(r112.zza()) == false) goto L5;
    L9:
        this.zza.zza(h.V("INTERNAL_SUCCESS_SIGN_OUT"));
        return;
    L5:
        if (TextUtils.isEmpty(r112.zzb()) == true) goto L9;
        long r02 = zzahx.zza(r112.zza());
        zzahv r32 = new zzahv(r112.zzb(), r112.zza(), Long.valueOf(r02), "Bearer");
        zzaar.zza(this.zzb.zza, r32, null, null, Boolean.FALSE, null, this.zza, this);
    }
}
