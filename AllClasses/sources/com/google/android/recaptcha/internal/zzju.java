package com.google.android.recaptcha.internal;

import java.io.Serializable;

/* loaded from: classes.dex */
final class zzju extends zzjv implements Serializable {
    final byte[] zza;

    public zzju(byte[] r12) {
        r12.getClass();
        this.zza = r12;
    }

    @Override // com.google.android.recaptcha.internal.zzjv
    public final int zza() {
        byte[] r22 = this.zza;
        int r32 = r22.length;
        if (r32 < 4) goto L7;
        return ((((r22[1] & 255) << 8) | (r22[0] & 255)) | ((r22[2] & 255) << 16)) | ((r22[3] & 255) << 24);
    L7:
        throw new IllegalStateException(zzji.zza("HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", new Object[]{Integer.valueOf(r32)}));
    }

    @Override // com.google.android.recaptcha.internal.zzjv
    public final int zzb() {
        return this.zza.length * 8;
    }

    @Override // com.google.android.recaptcha.internal.zzjv
    public final boolean zzc(zzjv r7) {
        if (this.zza.length != r7.zze().length) goto L13;
        boolean r32 = true;
        int r12 = 0;
    L5:
        byte[] r42 = this.zza;
        if (r12 >= r42.length) goto L12;
        if (r42[r12] != r7.zze()[r12]) goto L10;
        boolean r43 = true;
    L11:
        r32 = r32 & r43;
        r12 = r12 + 1;
        goto L5
    L10:
        r43 = false;
        goto L11
    L12:
        return r32;
    L13:
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzjv
    public final byte[] zzd() {
        return (byte[]) this.zza.clone();
    }

    @Override // com.google.android.recaptcha.internal.zzjv
    public final byte[] zze() {
        return this.zza;
    }
}
