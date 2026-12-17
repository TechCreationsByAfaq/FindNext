package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
final class zzlz implements zzmc {
    private final String zza;

    public zzlz(String r12) {
        this.zza = r12;
    }

    public final int zza() {
        return Mac.getInstance(this.zza).getMacLength();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmc
    public final byte[] zzb() {
        String r02 = this.zza;
        r02.getClass();
        char r12 = 65535;
        switch(r02.hashCode()) {
            case 984523022: goto L14;
            case 984524074: goto L10;
            case 984525777: goto L6;
            default: goto L17;
        };
    L17:
        switch(r12) {
            case 0: goto L25;
            case 1: goto L23;
            case 2: goto L21;
            default: goto L19;
        };
    L19:
        throw new GeneralSecurityException("Could not determine HPKE KDF ID");
    L21:
        return zzmk.zzh;
    L23:
        return zzmk.zzg;
    L25:
        return zzmk.zzf;
    L6:
        if (r02.equals("HmacSha512") == false) goto L17;
        r12 = 2;
        goto L17
    L10:
        if (r02.equals("HmacSha384") == false) goto L17;
        r12 = 1;
        goto L17
    L14:
        if (r02.equals("HmacSha256") == false) goto L17;
        r12 = 0;
        goto L17
    }

    private final byte[] zza(byte[] r7, byte[] r8, int r9) {
        Mac r02 = zzzj.zzb.zza(this.zza);
        if (r9 > (r02.getMacLength() * 255)) goto L11;
        byte[] r12 = new byte[r9];
        r02.init(new SecretKeySpec(r7, this.zza));
        byte[] r22 = new byte[0];
        int r32 = 1;
        int r42 = 0;
    L5:
        r02.update(r22);
        r02.update(r8);
        r02.update((byte) r32);
        r22 = r02.doFinal();
        if ((r22.length + r42) >= r9) goto L8;
        System.arraycopy(r22, 0, r12, r42, r22.length);
        r42 = r42 + r22.length;
        r32 = r32 + 1;
        goto L5
    L8:
        System.arraycopy(r22, 0, r12, r42, r9 - r42);
        return r12;
    L11:
        throw new GeneralSecurityException("size too large");
    }

    private final byte[] zza(byte[] r42, byte[] r52) {
        Mac r02 = zzzj.zzb.zza(this.zza);
        if (r52 != null) goto L5;
    L8:
        r02.init(new SecretKeySpec(new byte[r02.getMacLength()], this.zza));
    L10:
        return r02.doFinal(r42);
    L5:
        if (r52.length == 0) goto L8;
        r02.init(new SecretKeySpec(r52, this.zza));
        goto L10
    }

    public final byte[] zza(byte[] r12, byte[] r22, String r32, byte[] r42, String r52, byte[] r6, int r7) {
        return zza(zza(zzmk.zza(r32, r22, r6), null), zzmk.zza(r52, r42, r6, r7), r7);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmc
    public final byte[] zza(byte[] r12, byte[] r22, String r32, byte[] r42, int r52) {
        return zza(r12, zzmk.zza(r32, r22, r42, r52), r52);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmc
    public final byte[] zza(byte[] r12, byte[] r22, String r32, byte[] r42) {
        return zza(zzmk.zza(r32, r22, r42), r12);
    }
}
