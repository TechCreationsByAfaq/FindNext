package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzaak implements zzba {
    private final zzhx zza;
    private final byte[] zzb;

    private zzaak(byte[] r22, byte[] r32) {
        this.zza = new zzhx(r22);
        this.zzb = r32;
    }

    public static zzba zza(zzgb r32) {
        return new zzaak(r32.zze().zza(zzbf.zza()), r32.zzd().zzb());
    }

    private final byte[] zzc(byte[] r42, byte[] r52) {
        if (r42.length < 40) goto L7;
        byte[] r12 = Arrays.copyOf(r42, 24);
        ByteBuffer r43 = ByteBuffer.wrap(r42, 24, r42.length - 24);
        return this.zza.zza(r43, r12, r52);
    L7:
        throw new GeneralSecurityException("ciphertext too short");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r42, byte[] r52) {
        ByteBuffer r02 = ByteBuffer.allocate(r42.length + 40);
        byte[] r12 = zzqd.zza(24);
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
