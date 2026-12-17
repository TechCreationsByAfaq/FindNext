package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import i3.B;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzack implements zzafv<zzahv> {
    private final /* synthetic */ B zza;
    private final /* synthetic */ zzael zzb;
    private final /* synthetic */ zzaar zzc;

    public zzack(zzaar r12, B r22, zzael r32) {
        this.zza = r22;
        this.zzb = r32;
        Objects.requireNonNull(r12);
        this.zzc = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        Status r23 = h.V(r22);
        this.zzb.zza(r23);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final void zza(zzahv r42) {
        zzahv r43 = r42;
        zzail r02 = new zzail();
        r02.zzd(r43.zzc());
        B r12 = this.zza;
        if (r12.f12538c == false) goto L5;
    L6:
        r02.zzb(r12.f12536a);
    L7:
        B r13 = this.zza;
        if (r13.f12539d == false) goto L10;
    L11:
        r02.zzg(r13.f12537b);
    L12:
        zzaar.zza(this.zzc, this.zzb, r43, r02, this);
        return;
    L10:
        if (r13.f12540e == null) goto L12;
    L5:
        if (r12.f12536a == null) goto L7;
        goto L6
    }
}
