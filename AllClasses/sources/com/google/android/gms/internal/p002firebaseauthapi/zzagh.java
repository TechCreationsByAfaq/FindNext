package com.google.android.gms.internal.p002firebaseauthapi;

import Q2.C;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzagh extends zzael {
    private final String zza;
    private final /* synthetic */ zzagc zzb;

    public zzagh(zzagc r12, zzael r22, String r32) {
        Objects.requireNonNull(r12);
        this.zzb = r12;
        super(r22);
        this.zza = r32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzael, com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(Status r52) {
        int r22 = 0;
        zzagc.zza().c("SMS verification code request failed: " + C.a(r52.f10163a) + " " + r52.f10164b, new Object[0]);
        zzagj r02 = (zzagj) zzagc.zza(this.zzb).get(this.zza);
        if (r02 != null) goto L5;
        return;
    L5:
        ArrayList r12 = new ArrayList();
        r12.addAll(r02.zzb);
        this.zzb.zzb(this.zza);
        int r03 = r12.size();
    L6:
        if (r22 >= r03) goto L8;
        Object r32 = r12.get(r22);
        r22 = r22 + 1;
        ((zzael) r32).zza(r52);
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzael, com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zzb(String r6) {
        zzagc.zza().a("onCodeSent", new Object[0]);
        zzagj r02 = (zzagj) zzagc.zza(this.zzb).get(this.zza);
        if (r02 != null) goto L5;
        return;
    L5:
        Iterator<zzael> r12 = r02.zzb.iterator();
    L7:
        if (r12.hasNext() == false) goto L9;
        r12.next().zzb(r6);
        goto L7
    L9:
        r02.zzg = true;
        r02.zzd = r6;
        if (r02.zza > 0) goto L14;
        zzagc.zzd(this.zzb, this.zza);
        return;
    L14:
        if (r02.zzc == true) goto L18;
        zzagc.zzc(this.zzb, this.zza);
        return;
    L18:
        if (zzac.zzc(r02.zze) == true) goto L22;
        zzagc.zzb(this.zzb, this.zza);
        return;
    }
}
