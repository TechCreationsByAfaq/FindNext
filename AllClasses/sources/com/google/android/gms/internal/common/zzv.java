package com.google.android.gms.internal.common;

import com.google.android.gms.common.api.f;

/* loaded from: classes.dex */
abstract class zzv extends zzk {
    final CharSequence zzb;
    final zzp zzc;
    final boolean zzd;
    int zze;
    int zzf;

    public zzv(zzw r22, CharSequence r32) {
        this.zze = 0;
        this.zzc = r22.zzf();
        this.zzd = r22.zzg();
        this.zzf = f.API_PRIORITY_OTHER;
        this.zzb = r32;
    }

    @Override // com.google.android.gms.internal.common.zzk
    public final /* bridge */ /* synthetic */ Object zza() {
        int r02 = this.zze;
    L3:
        int r12 = this.zze;
        if (r12 == (-1)) goto L29;
        int r13 = zzc(r12);
        if (r13 != (-1)) goto L8;
        r13 = this.zzb.length();
        this.zze = -1;
        int r32 = -1;
    L9:
        if (r32 == r02) goto L10;
        if (r02 >= r13) goto L15;
        this.zzb.charAt(r02);
    L15:
        if (r02 >= r13) goto L18;
        this.zzb.charAt(r13 - 1);
    L18:
        if (this.zzd == false) goto L21;
        if (r02 != r13) goto L21;
        r02 = this.zze;
    L21:
        int r33 = this.zzf;
        if (r33 != 1) goto L27;
        CharSequence r14 = this.zzb;
        int r34 = r14.length();
        this.zze = -1;
        if (r34 <= r02) goto L26;
        r14.charAt(r34 - 1);
    L26:
        r13 = r34;
    L41:
        return this.zzb.subSequence(r02, r13).toString();
    L27:
        this.zzf = r33 - 1;
        goto L41
    L10:
        int r35 = r32 + 1;
        this.zze = r35;
        if (r35 <= this.zzb.length()) goto L3;
        this.zze = -1;
        goto L3
    L8:
        r32 = zzd(r13);
        this.zze = r32;
        goto L9
    L29:
        zzb();
        return null;
    }

    public abstract int zzc(int r12);

    public abstract int zzd(int r12);
}
