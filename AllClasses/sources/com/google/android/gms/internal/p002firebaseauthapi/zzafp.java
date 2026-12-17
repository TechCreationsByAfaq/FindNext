package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import i3.AbstractC1202c;
import i3.l;

/* loaded from: classes.dex */
public final class zzafp<ResultT, CallbackT> implements zzafg<ResultT> {
    private final zzaff<ResultT, CallbackT> zza;
    private final TaskCompletionSource<ResultT> zzb;

    public zzafp(zzaff<ResultT, CallbackT> r12, TaskCompletionSource<ResultT> r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafg
    public final void zza(ResultT r42, Status r52) {
        I.h(this.zzb, "completion source cannot be null");
        if (r52 == null) goto L21;
        zzaff<ResultT, CallbackT> r43 = this.zza;
        if (r43.zzq == null) goto L15;
        TaskCompletionSource<ResultT> r53 = this.zzb;
        FirebaseAuth r44 = FirebaseAuth.getInstance(r43.zzc);
        zzaff<ResultT, CallbackT> r02 = this.zza;
        zzaas r12 = r02.zzq;
        if ("reauthenticateWithCredential".equals(r02.zza()) == false) goto L9;
    L12:
        l r03 = this.zza.zzd;
    L13:
        r53.setException(zzaen.zza(r44, r12, r03));
        return;
    L9:
        if ("reauthenticateWithCredentialWithData".equals(this.zza.zza()) == true) goto L12;
        r03 = null;
        goto L13
    L15:
        AbstractC1202c r04 = r43.zzn;
        if (r04 == null) goto L19;
        this.zzb.setException(zzaen.zza(r52, r04, r43.zzo, r43.zzp));
        return;
    L19:
        this.zzb.setException(zzaen.zza(r52));
        return;
    L21:
        this.zzb.setResult(r42);
    }
}
