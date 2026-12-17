package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzzk implements zzba {
    private final zzaaa zza;
    private final zzcc zzb;
    private final int zzc;
    private final byte[] zzd;

    private zzzk(zzaaa r12, zzcc r22, int r32, byte[] r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
    }

    public static zzba zza(zzdd r9) {
        return new zzzk(new zzyu(r9.zzf().zza(zzbf.zza()), ((zzdi) ((zzcy) r9.zza())).zzd()), new zzaag(new zzaae("HMAC".concat(String.valueOf(((zzdi) ((zzcy) r9.zza())).zzg())), new SecretKeySpec(r9.zzg().zza(zzbf.zza()), "HMAC")), ((zzdi) ((zzcy) r9.zza())).zze()), ((zzdi) ((zzcy) r9.zza())).zze(), r9.zzd().zzb());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r11, byte[] r12) {
        byte[] r112 = this.zza.zzb(r11);
        if (r12 != null) goto L6;
        r12 = new byte[0];
    L6:
        return zzyz.zza(new byte[][]{this.zzd, r112, this.zzb.zza(zzyz.zza(new byte[][]{r12, r112, Arrays.copyOf(ByteBuffer.allocate(8).putLong(r12.length * 8).array(), 8)}))});
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r9, byte[] r10) {
        int r12 = r9.length;
        int r22 = this.zzc;
        byte[] r32 = this.zzd;
        if (r12 < (r22 + r32.length)) goto L14;
        if (zzqn.zza(r32, r9) == false) goto L12;
        byte[] r13 = Arrays.copyOfRange(r9, this.zzd.length, r9.length - this.zzc);
        byte[] r92 = Arrays.copyOfRange(r9, r9.length - this.zzc, r9.length);
        if (r10 != null) goto L9;
        r10 = new byte[0];
    L9:
        this.zzb.zza(r92, zzyz.zza(new byte[][]{r10, r13, Arrays.copyOf(ByteBuffer.allocate(8).putLong(r10.length * 8).array(), 8)}));
        return this.zza.zza(r13);
    L12:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L14:
        throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
    }
}
