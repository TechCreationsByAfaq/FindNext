package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzzc implements zzba {
    private final zzht zza;
    private final byte[] zzb;

    private zzzc(byte[] r22, byte[] r32) {
        this.zza = new zzht(r22);
        this.zzb = r32;
    }

    public static zzba zza(zzej r32) {
        return new zzzc(r32.zze().zza(zzbf.zza()), r32.zzd().zzb());
    }

    private final byte[] zzc(byte[] r42, byte[] r52) {
        if (r42.length < 28) goto L7;
        byte[] r12 = Arrays.copyOf(r42, 12);
        ByteBuffer r43 = ByteBuffer.wrap(r42, 12, r42.length - 12);
        return this.zza.zza(r43, r12, r52);
    L7:
        throw new GeneralSecurityException("ciphertext too short");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r42, byte[] r52) {
        ByteBuffer r02 = ByteBuffer.allocate(r42.length + 28);
        byte[] r12 = zzqd.zza(12);
        r02.put(r12);
        this.zza.zza(r02, r12, r42, r52);
        byte[] r43 = r02.array();
        byte[] r53 = this.zzb;
        if (r53.length != 0) goto L6;
        return r43;
    L6:
        return zzyz.zza(new byte[][]{r53, r43});
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r32, byte[] r42) {
        byte[] r02 = this.zzb;
        if (r02.length != 0) goto L7;
        return zzc(r32, r42);
    L7:
        if (zzqn.zza(r02, r32) == false) goto L11;
        return zzc(Arrays.copyOfRange(r32, this.zzb.length, r32.length), r42);
    L11:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }
}
