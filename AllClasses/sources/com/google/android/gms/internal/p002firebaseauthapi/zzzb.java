package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.EllipticCurve;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzzb implements zzbd {
    private final ECPrivateKey zza;
    private final zzzd zzb;
    private final String zzc;
    private final byte[] zzd;
    private final zzzh zze;
    private final zzlr zzf;
    private final byte[] zzg;

    private zzzb(ECPrivateKey r22, byte[] r32, String r42, zzzh r52, zzlr r6, byte[] r7) {
        this.zza = r22;
        this.zzb = new zzzd(r22);
        this.zzd = r32;
        this.zzc = r42;
        this.zze = r52;
        this.zzf = r6;
        this.zzg = r7;
    }

    public static zzbd zza(zzke r9) {
        ECPrivateKey r32 = zzzf.zza((zzzi) zzze.zza.zza(((zzkb) ((zzlg) r9.zza())).zzd()), zzne.zza(r9.zzf().zza(zzbf.zza())));
        byte[] r02 = new byte[0];
        if (((zzkb) ((zzlg) r9.zza())).zzh() == null) goto L6;
        r02 = ((zzkb) ((zzlg) r9.zza())).zzh().zzb();
    L6:
        return new zzzb(r32, r02, zzze.zza(((zzkb) ((zzlg) r9.zza())).zze()), (zzzh) zzze.zzb.zza(((zzkb) ((zzlg) r9.zza())).zzf()), zzln.zza((zzkb) ((zzlg) r9.zza())), r9.zzh().zzb());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbd
    public final byte[] zza(byte[] r11, byte[] r12) {
        if (zzqn.zza(this.zzg, r11) == false) goto L20;
        int r02 = this.zzg.length;
        EllipticCurve r13 = this.zza.getParams().getCurve();
        zzzh r22 = this.zze;
        int r14 = zzzf.zza(r13);
        int r23 = r22.ordinal();
        if (r23 == 0) goto L12;
        if (r23 == 1) goto L11;
        if (r23 != 2) goto L10;
        int r15 = r14 * 2;
    L13:
        int r16 = r15 + r02;
        if (r11.length < r16) goto L18;
        byte[] r42 = Arrays.copyOfRange(r11, r02, r16);
        byte[] r122 = this.zzb.zza(r42, this.zzc, this.zzd, r12, this.zzf.zza(), this.zze);
        return this.zzf.zza(r122, r11, r16);
    L18:
        throw new GeneralSecurityException("ciphertext too short");
    L10:
        throw new GeneralSecurityException("unknown EC point format");
    L11:
        r15 = r14 + 1;
        goto L13
    L12:
        r14 = r14 * 2;
        goto L11
    L20:
        throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
    }
}
