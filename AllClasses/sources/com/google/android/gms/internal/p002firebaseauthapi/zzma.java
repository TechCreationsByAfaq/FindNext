package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzkg;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzma implements zzbd {
    private static final byte[] zza = null;
    private final zzme zzb;
    private final zzmf zzc;
    private final zzmc zzd;
    private final zzly zze;
    private final int zzf;
    private final byte[] zzg;

    static {
        zza = new byte[0];
    }

    private zzma(zzme r12, zzmf r22, zzmc r32, zzly r42, int r52, zzaaj r6) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
        this.zze = r42;
        this.zzf = r52;
        this.zzg = r6.zzb();
    }

    public static zzbd zza(zzki r9) {
        zzkg r02 = (zzkg) ((zzlg) r9.zza());
        zzmf r42 = zzmh.zza(r02.zze());
        zzmc r52 = zzmh.zza(r02.zzd());
        zzly r6 = zzmh.zza(r02.zzb());
        zzkg.zzf r03 = r02.zze();
        zzkg.zzf r12 = zzkg.zzf.zzd;
        if (r03.equals(r12) == false) goto L7;
        int r04 = 32;
    L5:
        int r7 = r04;
        zzkg.zzf r05 = ((zzkg) ((zzlg) r9.zza())).zze();
        if (r05.equals(r12) == true) goto L27;
        if (r05.equals(zzkg.zzf.zza) == true) goto L27;
        if (r05.equals(zzkg.zzf.zzb) == true) goto L27;
        if (r05.equals(zzkg.zzf.zzc) == true) goto L27;
        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
    L27:
        return new zzma(new zzme(zzaaj.zza(r9.zzf().zza(zzbf.zza())), ((zzkq) ((zzli) r9.zzc())).zze()), r42, r52, r6, r7, r9.zzh());
    L7:
        if (r03.equals(zzkg.zzf.zza) == false) goto L10;
        r04 = 65;
        goto L5
    L10:
        if (r03.equals(zzkg.zzf.zzb) == false) goto L13;
        r04 = 97;
        goto L5
    L13:
        if (r03.equals(zzkg.zzf.zzc) == false) goto L29;
        r04 = 133;
        goto L5
    L29:
        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbd
    public final byte[] zza(byte[] r9, byte[] r10) {
        byte[] r02 = this.zzg;
        int r12 = r02.length + this.zzf;
        if (r9.length < r12) goto L13;
        if (zzqn.zza(r02, r9) == false) goto L11;
        if (r10 != null) goto L8;
        r10 = new byte[0];
    L8:
        byte[] r7 = r10;
        return zzmb.zza(Arrays.copyOfRange(r9, this.zzg.length, r12), this.zzb, this.zzc, this.zzd, this.zze, r7).zza(r9, r12, zza);
    L11:
        throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
    L13:
        throw new GeneralSecurityException("Ciphertext is too short.");
    }
}
