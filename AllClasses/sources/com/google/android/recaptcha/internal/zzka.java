package com.google.android.recaptcha.internal;

import java.security.MessageDigest;
import java.util.Arrays;

/* loaded from: classes.dex */
final class zzka extends zzjr {
    private final MessageDigest zza;
    private final int zzb;
    private boolean zzc;

    public /* synthetic */ zzka(MessageDigest r12, int r22, zzkb r32) {
        this.zza = r12;
        this.zzb = r22;
    }

    private final void zzc() {
        zzjf.zze(!this.zzc, "Cannot re-use a Hasher after calling hash() on it");
    }

    @Override // com.google.android.recaptcha.internal.zzjr
    public final void zza(byte[] r22, int r32, int r42) {
        zzc();
        this.zza.update(r22, 0, r42);
    }

    @Override // com.google.android.recaptcha.internal.zzjx
    public final zzjv zzb() {
        zzc();
        this.zzc = true;
        int r02 = this.zzb;
        if (r02 != this.zza.getDigestLength()) goto L5;
        byte[] r03 = this.zza.digest();
        int r12 = zzjv.zzb;
        return new zzju(r03);
    L5:
        byte[] r04 = Arrays.copyOf(this.zza.digest(), r02);
        int r13 = zzjv.zzb;
        return new zzju(r04);
    }
}
