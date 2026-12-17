package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzib implements zzba {
    private final byte[] zza;
    private final int zzb;
    private final zzsq zzc;

    private zzib(byte[] r32, zzaaj r42, int r52) {
        this.zzc = zzzz.zza(zzso.zza(zzsr.zza(r32.length), zzaal.zza(r32, zzbf.zza())));
        this.zza = r42.zzb();
        this.zzb = r52;
    }

    public static zzba zza(zzfw r32) {
        if (((zzfz) ((zzcy) r32.zza())).zzb() < 8) goto L9;
        if (((zzfz) ((zzcy) r32.zza())).zzb() > 12) goto L9;
        return new zzib(r32.zze().zza(zzbf.zza()), r32.zzd(), ((zzfz) ((zzcy) r32.zza())).zzb());
    L9:
        throw new GeneralSecurityException("invalid salt size");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r6, byte[] r7) {
        if (r6 == null) goto L6;
        byte[] r02 = zzqd.zza(this.zzb + 12);
        byte[] r12 = Arrays.copyOf(r02, this.zzb);
        int r22 = this.zzb;
        byte[] r23 = Arrays.copyOfRange(r02, r22, r22 + 12);
        byte[] r62 = new zzhs(zza(r12)).zzb(r23, r6, (this.zza.length + this.zzb) + r23.length, r7);
        byte[] r72 = this.zza;
        System.arraycopy(r72, 0, r62, 0, r72.length);
        System.arraycopy(r02, 0, r62, this.zza.length, r02.length);
        return r62;
    L6:
        throw new NullPointerException("plaintext is null");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r52, byte[] r6) {
        if (r52 == null) goto L14;
        int r02 = r52.length;
        byte[] r12 = this.zza;
        if (r02 < ((r12.length + this.zzb) + 28)) goto L12;
        if (zzqn.zza(r12, r52) == false) goto L10;
        int r03 = this.zza.length + this.zzb;
        zzhs r13 = new zzhs(zza(Arrays.copyOfRange(r52, this.zza.length, r03)));
        int r22 = r03 + 12;
        return r13.zza(Arrays.copyOfRange(r52, r03, r22), r52, r22, r6);
    L10:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L12:
        throw new GeneralSecurityException("ciphertext too short");
    L14:
        throw new NullPointerException("ciphertext is null");
    }

    private final byte[] zza(byte[] r7) {
        byte[] r22 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] r32 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        if (r7.length > 12) goto L9;
        if (r7.length < 8) goto L9;
        System.arraycopy(r7, 0, r22, 4, r7.length);
        System.arraycopy(r7, 0, r32, 4, r7.length);
        byte[] r72 = new byte[32];
        System.arraycopy(this.zzc.zza(r22, 16), 0, r72, 0, 16);
        System.arraycopy(this.zzc.zza(r32, 16), 0, r72, 16, 16);
        return r72;
    L9:
        throw new GeneralSecurityException("invalid salt size");
    }
}
