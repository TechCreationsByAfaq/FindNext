package com.google.android.gms.internal.p002firebaseauthapi;

import c3.C0796h;
import i3.r;
import i3.s;
import i3.t;

/* loaded from: classes.dex */
final class zzaga extends t {
    private final /* synthetic */ t zza;
    private final /* synthetic */ String zzb;

    public zzaga(t r12, String r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // i3.t
    public final void onCodeAutoRetrievalTimeOut(String r22) {
        zzagb.zza(this.zzb);
        this.zza.onCodeAutoRetrievalTimeOut(r22);
    }

    @Override // i3.t
    public final void onCodeSent(String r22, s r32) {
        this.zza.onCodeSent(r22, r32);
    }

    @Override // i3.t
    public final void onVerificationCompleted(r r22) {
        zzagb.zza(this.zzb);
        this.zza.onVerificationCompleted(r22);
    }

    @Override // i3.t
    public final void onVerificationFailed(C0796h r22) {
        zzagb.zza(this.zzb);
        this.zza.onVerificationFailed(r22);
    }
}
