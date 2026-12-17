package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
abstract class zzaa extends zzd<String> {
    final CharSequence zza;
    private final zzf zzb;
    private final boolean zzc;
    private int zzd;
    private int zze;

    public zzaa(zzt r32, CharSequence r42) {
        this.zzd = 0;
        this.zzb = zzt.zzb(r32);
        this.zzc = false;
        this.zze = zzt.zza(r32);
        this.zza = r42;
    }

    public abstract int zza(int r12);

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzd
    public final /* synthetic */ String zza() {
        int r02 = this.zzd;
    L3:
        int r12 = this.zzd;
        if (r12 == (-1)) goto L32;
        int r13 = zzb(r12);
        if (r13 != (-1)) goto L8;
        r13 = this.zza.length();
        this.zzd = -1;
    L9:
        int r32 = this.zzd;
        if (r32 != r02) goto L14;
        int r33 = r32 + 1;
        this.zzd = r33;
        if (r33 <= this.zza.length()) goto L3;
        this.zzd = -1;
    L14:
        if (r02 >= r13) goto L18;
        if (this.zzb.zza(this.zza.charAt(r02)) == false) goto L18;
        r02 = r02 + 1;
    L18:
        if (r13 <= r02) goto L22;
        if (this.zzb.zza(this.zza.charAt(r13 - 1)) == false) goto L22;
        r13 = r13 - 1;
    L22:
        int r34 = this.zze;
        if (r34 != 1) goto L29;
        r13 = this.zza.length();
        this.zzd = -1;
    L25:
        if (r13 <= r02) goto L31;
        if (this.zzb.zza(this.zza.charAt(r13 - 1)) == false) goto L31;
        r13 = r13 - 1;
    L31:
        return this.zza.subSequence(r02, r13).toString();
    L29:
        this.zze = r34 - 1;
        goto L31
    L8:
        this.zzd = zza(r13);
        goto L9
    L32:
        zzb();
        return null;
    }

    public abstract int zzb(int r12);
}
