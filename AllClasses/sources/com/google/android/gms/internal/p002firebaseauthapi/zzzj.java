package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzzp;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* loaded from: classes.dex */
public final class zzzj<T_WRAPPER extends zzzp<JcePrimitiveT>, JcePrimitiveT> {
    public static final zzzj<zzzs, Cipher> zza = null;
    public static final zzzj<zzzw, Mac> zzb = null;
    public static final zzzj<zzzr, KeyAgreement> zzc = null;
    public static final zzzj<zzzt, KeyPairGenerator> zzd = null;
    public static final zzzj<zzzu, KeyFactory> zze = null;
    private final zzzn<JcePrimitiveT> zzf;

    static {
        zza = new zzzj(new zzzs());
        zzb = new zzzj(new zzzw());
        new zzzj(new zzzy());
        new zzzj(new zzzv());
        zzc = new zzzj(new zzzr());
        zzd = new zzzj(new zzzt());
        zze = new zzzj(new zzzu());
    }

    private zzzj(T_WRAPPER r32) {
        if (zziv.zzb() == false) goto L7;
        this.zzf = new zzzo(r32, null);
        return;
    L7:
        if (zzaaf.zza() == false) goto L10;
        this.zzf = new zzzm(r32, null);
        return;
    L10:
        this.zzf = new zzzl(r32, null);
    }

    public final JcePrimitiveT zza(String r22) {
        return this.zzf.zza(r22);
    }

    public static List<Provider> zza(String... r42) {
        ArrayList r02 = new ArrayList();
        int r12 = r42.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L8;
        Provider r32 = Security.getProvider(r42[r22]);
        if (r32 == null) goto L7;
        r02.add(r32);
    L7:
        r22 = r22 + 1;
        goto L3
    L8:
        return r02;
    }
}
