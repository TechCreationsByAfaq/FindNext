package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import i3.F;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzaaz implements zzafv<zzahl> {
    private final /* synthetic */ zzafs zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ Boolean zzd;
    private final /* synthetic */ F zze;
    private final /* synthetic */ zzael zzf;
    private final /* synthetic */ zzahv zzg;

    public zzaaz(zzaar r12, zzafs r22, String r32, String r42, Boolean r52, F r6, zzael r7, zzahv r8) {
        this.zza = r22;
        this.zzb = r32;
        this.zzc = r42;
        this.zzd = r52;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
        Objects.requireNonNull(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        this.zza.zza(r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzahl r6) {
        List<zzahk> r62 = r6.zza();
        if (r62 != null) goto L5;
    L33:
        this.zza.zza("No users.");
        return;
    L5:
        if (r62.isEmpty() == true) goto L33;
        boolean r02 = false;
        zzahk r63 = r62.get(0);
        zzaia r12 = r63.zzf();
        if (r12 == null) goto L10;
        List<zzaib> r13 = r12.zza();
    L11:
        if (r13 != null) goto L13;
    L24:
        Boolean r14 = this.zzd;
        if (r14 == null) goto L28;
        r63.zza(r14.booleanValue());
    L31:
        r63.zza(this.zze);
        this.zzf.zza(this.zzg, r63);
        return;
    L28:
        if ((r63.zzb() - r63.zza()) >= 1000) goto L30;
        r02 = true;
    L30:
        r63.zza(r02);
        goto L31
    L13:
        if (r13.isEmpty() == true) goto L24;
        if (TextUtils.isEmpty(this.zzb) == true) goto L23;
        int r22 = 0;
    L18:
        if (r22 >= r13.size()) goto L24;
        if (r13.get(r22).zzf().equals(this.zzb) == true) goto L21;
        r22 = r22 + 1;
        goto L18
    L21:
        r13.get(r22).zza(this.zzc);
        goto L24
    L23:
        r13.get(0).zza(this.zzc);
        goto L24
    L10:
        r13 = null;
        goto L11
    }
}
