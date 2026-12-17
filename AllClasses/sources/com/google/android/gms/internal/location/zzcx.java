package com.google.android.gms.internal.location;

import Q2.s;
import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.internal.I;

/* loaded from: classes.dex */
final class zzcx extends zzcy {
    final /* synthetic */ s zza;

    public zzcx(zzcz r12, p r22, s r32, String r42) {
        this.zza = r32;
        super(r22);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final /* synthetic */ void doExecute(InterfaceC0839b r42) {
        s r02 = this.zza;
        if (r02 == null) goto L5;
        boolean r12 = true;
    L6:
        I.a("locationSettingsRequest can't be null", r12);
        ((zzv) ((zzdz) r42).getService()).zzD(r02, new zzdf(this), null);
        return;
    L5:
        r12 = false;
        goto L6
    }
}
