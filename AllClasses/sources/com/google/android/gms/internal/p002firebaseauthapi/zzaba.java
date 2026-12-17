package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.common.internal.I;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzaba implements zzafv<zzaik> {
    private final /* synthetic */ zzail zza;
    private final /* synthetic */ zzahk zzb;
    private final /* synthetic */ zzael zzc;
    private final /* synthetic */ zzahv zzd;
    private final /* synthetic */ zzafs zze;
    private final /* synthetic */ zzaar zzf;

    public zzaba(zzaar r12, zzail r22, zzahk r32, zzael r42, zzahv r52, zzafs r6) {
        this.zza = r22;
        this.zzb = r32;
        this.zzc = r42;
        this.zzd = r52;
        this.zze = r6;
        Objects.requireNonNull(r12);
        this.zzf = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        this.zze.zza(r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final void zza(zzaik r7) {
        zzaik r72 = r7;
        String r12 = null;
        if (this.zza.zzi("EMAIL") == false) goto L6;
        this.zzb.zzb(null);
    L9:
        if (this.zza.zzi("DISPLAY_NAME") == false) goto L12;
        this.zzb.zza(null);
    L15:
        if (this.zza.zzi("PHOTO_URL") == false) goto L18;
        this.zzb.zzc(null);
    L21:
        if (TextUtils.isEmpty(this.zza.zzd()) == true) goto L28;
        byte[] r02 = "redacted".getBytes();
        if (r02 == null) goto L26;
        r12 = Base64.encodeToString(r02, 0);
    L26:
        I.e(r12);
    L28:
        if (this.zza.zzi("delete_passkey") == false) goto L30;
        this.zzb.zza(zzah.zzg());
    L30:
        List<zzaib> r03 = r72.zze();
        if (r03 != null) goto L34;
        r03 = new ArrayList();
    L34:
        this.zzb.zza(r03);
        zzael r04 = this.zzc;
        zzahv r13 = this.zzd;
        I.g(r13);
        String r22 = r72.zzc();
        String r32 = r72.zzd();
        if (TextUtils.isEmpty(r22) == false) goto L37;
    L39:
        r04.zza(r13, this.zzb);
        return;
    L37:
        if (TextUtils.isEmpty(r32) == true) goto L39;
        r13 = new zzahv(r32, r22, Long.valueOf(r72.zza()), r13.zze());
        goto L39
    L18:
        if (this.zza.zze() == null) goto L21;
        this.zzb.zzc(this.zza.zze());
        goto L21
    L12:
        if (this.zza.zzb() == null) goto L15;
        this.zzb.zza(this.zza.zzb());
        goto L15
    L6:
        if (this.zza.zzc() == null) goto L9;
        this.zzb.zzb(this.zza.zzc());
        goto L9
    }
}
