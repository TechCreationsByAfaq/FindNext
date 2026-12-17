package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzami implements zzamf {
    public zzami() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamf
    public final int zza(int r12, Object r22, Object r32) {
        zzamg r23 = (zzamg) r22;
        zzame r33 = (zzame) r32;
        if (r23.isEmpty() == false) goto L5;
        return 0;
    L5:
        Iterator r13 = r23.entrySet().iterator();
        if (r13.hasNext() == true) goto L8;
        return 0;
    L8:
        Map.Entry r14 = (Map.Entry) r13.next();
        r14.getKey();
        r14.getValue();
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamf
    public final Object zzb(Object r12) {
        return zzamg.zza().zzb();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamf
    public final Object zzc(Object r22) {
        ((zzamg) r22).zzc();
        return r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamf
    public final Map<?, ?> zzd(Object r12) {
        return (zzamg) r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamf
    public final Map<?, ?> zze(Object r12) {
        return (zzamg) r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamf
    public final boolean zzf(Object r12) {
        if (((zzamg) r12).zzd() == true) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamf
    public final zzamd<?, ?> zza(Object r12) {
        zzame r13 = (zzame) r12;
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamf
    public final Object zza(Object r22, Object r32) {
        zzamg r23 = (zzamg) r22;
        zzamg r33 = (zzamg) r32;
        if (r33.isEmpty() == false) goto L5;
    L8:
        return r23;
    L5:
        if (r23.zzd() == true) goto L7;
        r23 = r23.zzb();
    L7:
        r23.zza(r33);
        goto L8
    }
}
