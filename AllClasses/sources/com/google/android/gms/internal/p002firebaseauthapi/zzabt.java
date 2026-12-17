package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import f5.f;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzabt implements zzafv<zzair> {
    private final /* synthetic */ zzaio zza;
    private final /* synthetic */ zzael zzb;

    public zzabt(zzaar r12, zzaio r22, zzael r32) {
        this.zza = r22;
        this.zzb = r32;
        Objects.requireNonNull(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        Status r23 = h.V(r22);
        this.zzb.zza(r23);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzair r42) {
        zzair r43 = r42;
        zzaio r02 = this.zza;
        if ((r02 instanceof zzais) == false) goto L7;
        this.zzb.zzb(r43.zza());
        return;
    L7:
        if ((r02 instanceof zzaiu) == false) goto L11;
        this.zzb.zza(r43);
        return;
    L11:
        throw new IllegalArgumentException(f.s("startMfaEnrollmentRequest must be an instance of either StartPhoneMfaEnrollmentRequest or StartTotpMfaEnrollmentRequest but was ", this.zza.getClass().getName(), "."));
    }
}
