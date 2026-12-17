package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzaij implements zzafa {
    private final String zza;
    private final long zzb;
    private final boolean zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final String zzh;
    private final boolean zzi;
    private zzagm zzj;

    public zzaij(String r12, long r22, boolean r42, String r52, String r6, String r7, String r8, String r9, boolean r10) {
        I.e(r12);
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r42;
        this.zzd = r52;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
        this.zzh = r9;
        this.zzi = r10;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("phoneNumber", this.zza);
        String r12 = this.zze;
        if (r12 == null) goto L5;
        r02.put("tenantId", r12);
    L5:
        String r13 = this.zzf;
        if (r13 == null) goto L8;
        r02.put("recaptchaToken", r13);
    L8:
        zzagm r14 = this.zzj;
        if (r14 == null) goto L11;
        r02.put("autoRetrievalInfo", r14.zza());
    L11:
        String r15 = this.zzg;
        if (r15 == null) goto L14;
        r02.put("playIntegrityToken", r15);
    L14:
        String r16 = this.zzh;
        if (r16 == null) goto L17;
        zzajk.zza(r02, "captchaResponse", r16);
    L19:
        return r02.toString();
    L17:
        zzajk.zza(r02);
        goto L19
    }

    public final long zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzd;
    }

    public final String zzd() {
        return this.zza;
    }

    public final boolean zze() {
        return this.zzc;
    }

    public final boolean zzf() {
        return this.zzi;
    }

    public final void zza(zzagm r12) {
        this.zzj = r12;
    }
}
