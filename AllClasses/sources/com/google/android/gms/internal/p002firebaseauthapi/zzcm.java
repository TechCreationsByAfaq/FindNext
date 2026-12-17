package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import com.google.android.gms.internal.p002firebaseauthapi.zzxh;
import com.google.android.gms.internal.p002firebaseauthapi.zzxk;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* loaded from: classes.dex */
final class zzcm {
    static {
        Charset.forName("UTF-8");
    }

    public static zzxk zza(zzxh r42) {
        zzxk.zza r02 = zzxk.zza().zza(r42.zzb());
        Iterator<zzxh.zzb> r43 = r42.zze().iterator();
    L4:
        if (r43.hasNext() == false) goto L7;
        zzxh.zzb r12 = r43.next();
        r02.zza((zzxk.zzb) ((zzalf) zzxk.zzb.zza().zza(r12.zzb().zzf()).zza(r12.zzc()).zza(r12.zzf()).zza(r12.zza()).zze()));
        goto L4
    L7:
        return (zzxk) ((zzalf) r02.zze());
    }

    public static void zzb(zzxh r9) {
        int r02 = r9.zzb();
        Iterator<zzxh.zzb> r92 = r9.zze().iterator();
        int r32 = 0;
        boolean r42 = false;
        boolean r52 = true;
    L4:
        if (r92.hasNext() == false) goto L29;
        zzxh.zzb r6 = r92.next();
        if (r6.zzc() != zzxc.zzb) goto L4;
        if (r6.zzg() == false) goto L28;
        if (r6.zzf() == zzxz.zza) goto L26;
        if (r6.zzc() == zzxc.zza) goto L24;
        if (r6.zza() != r02) goto L20;
        if (r42 == true) goto L18;
        r42 = true;
        goto L20
    L18:
        throw new GeneralSecurityException("keyset contains multiple primary keys");
    L20:
        if (r6.zzb().zzb() == zzwx.zzb.zzd) goto L22;
        r52 = false;
    L22:
        r32 = r32 + 1;
        goto L4
    L24:
        throw new GeneralSecurityException(String.format("key %d has unknown status", new Object[]{Integer.valueOf(r6.zza())}));
    L26:
        throw new GeneralSecurityException(String.format("key %d has unknown prefix", new Object[]{Integer.valueOf(r6.zza())}));
    L28:
        throw new GeneralSecurityException(String.format("key %d has no key data", new Object[]{Integer.valueOf(r6.zza())}));
    L29:
        if (r32 == 0) goto L37;
        if (r42 == true) goto L35;
        if (r52 == false) goto L34;
        return;
    L34:
        throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
    L35:
        return;
    L37:
        throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
    }
}
