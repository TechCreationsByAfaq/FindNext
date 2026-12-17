package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzzd {
    private ECPrivateKey zza;

    public zzzd(ECPrivateKey r12) {
        this.zza = r12;
    }

    public final byte[] zza(byte[] r52, String r6, byte[] r7, byte[] r8, int r9, zzzh r10) {
        byte[] r102 = zzyz.zza(new byte[][]{r52, zzzf.zza(this.zza, zzzf.zza(this.zza.getParams(), r10, r52))});
        Mac r02 = zzzj.zzb.zza(r6);
        if (r9 > (r02.getMacLength() * 255)) goto L17;
        if (r7 != null) goto L6;
    L9:
        r02.init(new SecretKeySpec(new byte[r02.getMacLength()], r6));
    L10:
        byte[] r72 = r02.doFinal(r102);
        byte[] r103 = new byte[r9];
        r02.init(new SecretKeySpec(r72, r6));
        byte[] r62 = new byte[0];
        int r73 = 1;
        int r22 = 0;
    L11:
        r02.update(r62);
        r02.update(r8);
        r02.update((byte) r73);
        r62 = r02.doFinal();
        if ((r62.length + r22) >= r9) goto L14;
        System.arraycopy(r62, 0, r103, r22, r62.length);
        r22 = r22 + r62.length;
        r73 = r73 + 1;
        goto L11
    L14:
        System.arraycopy(r62, 0, r103, r22, r9 - r22);
        return r103;
    L6:
        if (r7.length == 0) goto L9;
        r02.init(new SecretKeySpec(r7, r6));
        goto L10
    L17:
        throw new GeneralSecurityException("size too large");
    }
}
