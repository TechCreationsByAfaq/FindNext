package com.google.android.recaptcha.internal;

import java.util.List;

/* loaded from: classes.dex */
final class zzlo implements zzpy {
    private final zzln zza;

    private zzlo(zzln r22) {
        byte[] r02 = zznl.zzb;
        this.zza = r22;
        r22.zza = this;
    }

    public static zzlo zza(zzln r12) {
        zzlo r02 = r12.zza;
        if (r02 == null) goto L6;
        return r02;
    L6:
        return new zzlo(r12);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzA(int r42, List r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zznx) == false) goto L17;
        zznx r53 = (zznx) r52;
        if (r6 == false) goto L15;
        this.zza.zzr(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r53.zze(r43);
        r62 = r62 + 8;
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzt(r62);
    L12:
        if (r22 >= r53.size()) goto L29;
        this.zza.zzi(r53.zze(r22));
        r22 = r22 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r22 >= r53.size()) goto L36;
        this.zza.zzh(r42, r53.zze(r22));
        r22 = r22 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzr(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L20:
        if (r44 >= r52.size()) goto L22;
        ((Long) r52.get(r44)).getClass();
        r63 = r63 + 8;
        r44 = r44 + 1;
        goto L20
    L22:
        this.zza.zzt(r63);
    L24:
        if (r22 >= r52.size()) goto L37;
        this.zza.zzi(((Long) r52.get(r22)).longValue());
        r22 = r22 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r22 >= r52.size()) goto L38;
        this.zza.zzh(r42, ((Long) r52.get(r22)).longValue());
        r22 = r22 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzB(int r22, int r32) {
        int r02 = r32 + r32;
        int r33 = (r32 >> 31) ^ r02;
        this.zza.zzs(r22, r33);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzC(int r42, List r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzne) == false) goto L17;
        zzne r53 = (zzne) r52;
        if (r6 == false) goto L15;
        this.zza.zzr(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        int r02 = r53.zze(r43);
        r62 = r62 + zzln.zzA((r02 >> 31) ^ (r02 + r02));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzt(r62);
    L12:
        if (r22 >= r53.size()) goto L29;
        zzln r44 = this.zza;
        int r63 = r53.zze(r22);
        r44.zzt((r63 >> 31) ^ (r63 + r63));
        r22 = r22 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r22 >= r53.size()) goto L36;
        zzln r64 = this.zza;
        int r03 = r53.zze(r22);
        r64.zzs(r42, (r03 >> 31) ^ (r03 + r03));
        r22 = r22 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzr(r42, 2);
        int r45 = 0;
        int r65 = 0;
    L20:
        if (r45 >= r52.size()) goto L22;
        int r04 = ((Integer) r52.get(r45)).intValue();
        r65 = r65 + zzln.zzA((r04 >> 31) ^ (r04 + r04));
        r45 = r45 + 1;
        goto L20
    L22:
        this.zza.zzt(r65);
    L24:
        if (r22 >= r52.size()) goto L37;
        zzln r46 = this.zza;
        int r66 = ((Integer) r52.get(r22)).intValue();
        r46.zzt((r66 >> 31) ^ (r66 + r66));
        r22 = r22 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r22 >= r52.size()) goto L38;
        zzln r67 = this.zza;
        int r05 = ((Integer) r52.get(r22)).intValue();
        r67.zzs(r42, (r05 >> 31) ^ (r05 + r05));
        r22 = r22 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzD(int r42, long r52) {
        long r02 = r52 + r52;
        long r53 = (r52 >> 63) ^ r02;
        this.zza.zzu(r42, r53);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzE(int r7, List r8, boolean r9) {
        int r32 = 0;
        if ((r8 instanceof zznx) == false) goto L17;
        zznx r82 = (zznx) r8;
        if (r9 == false) goto L15;
        this.zza.zzr(r7, 2);
        int r72 = 0;
        int r92 = 0;
    L8:
        if (r72 >= r82.size()) goto L10;
        long r02 = r82.zze(r72);
        r92 = r92 + zzln.zzB((r02 >> 63) ^ (r02 + r02));
        r72 = r72 + 1;
        goto L8
    L10:
        this.zza.zzt(r92);
    L12:
        if (r32 >= r82.size()) goto L29;
        zzln r73 = this.zza;
        long r03 = r82.zze(r32);
        r73.zzv((r03 >> 63) ^ (r03 + r03));
        r32 = r32 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r32 >= r82.size()) goto L36;
        zzln r93 = this.zza;
        long r04 = r82.zze(r32);
        r93.zzu(r7, (r04 >> 63) ^ (r04 + r04));
        r32 = r32 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r9 == false) goto L27;
        this.zza.zzr(r7, 2);
        int r74 = 0;
        int r94 = 0;
    L20:
        if (r74 >= r8.size()) goto L22;
        long r05 = ((Long) r8.get(r74)).longValue();
        r94 = r94 + zzln.zzB((r05 >> 63) ^ (r05 + r05));
        r74 = r74 + 1;
        goto L20
    L22:
        this.zza.zzt(r94);
    L24:
        if (r32 >= r8.size()) goto L37;
        zzln r75 = this.zza;
        long r06 = ((Long) r8.get(r32)).longValue();
        r75.zzv((r06 >> 63) ^ (r06 + r06));
        r32 = r32 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r32 >= r8.size()) goto L38;
        zzln r95 = this.zza;
        long r07 = ((Long) r8.get(r32)).longValue();
        r95.zzu(r7, (r07 >> 63) ^ (r07 + r07));
        r32 = r32 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    @Deprecated
    public final void zzF(int r32) {
        this.zza.zzr(r32, 3);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzG(int r22, String r32) {
        this.zza.zzp(r22, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzH(int r52, List r6) {
        int r12 = 0;
        if ((r6 instanceof zznu) == false) goto L13;
        zznu r02 = (zznu) r6;
    L6:
        if (r12 >= r6.size()) goto L15;
        Object r22 = r02.zzc();
        if ((r22 instanceof String) == false) goto L10;
        this.zza.zzp(r52, (String) r22);
    L11:
        r12 = r12 + 1;
        goto L6
    L10:
        this.zza.zze(r52, (zzle) r22);
        goto L11
    L15:
        return;
    L13:
        if (r12 >= r6.size()) goto L20;
        this.zza.zzp(r52, (String) r6.get(r12));
        r12 = r12 + 1;
        goto L13
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzI(int r22, int r32) {
        this.zza.zzs(r22, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzJ(int r42, List r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzne) == false) goto L17;
        zzne r53 = (zzne) r52;
        if (r6 == false) goto L15;
        this.zza.zzr(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzln.zzA(r53.zze(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzt(r62);
    L12:
        if (r22 >= r53.size()) goto L29;
        this.zza.zzt(r53.zze(r22));
        r22 = r22 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r22 >= r53.size()) goto L36;
        this.zza.zzs(r42, r53.zze(r22));
        r22 = r22 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzr(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L20:
        if (r44 >= r52.size()) goto L22;
        r63 = r63 + zzln.zzA(((Integer) r52.get(r44)).intValue());
        r44 = r44 + 1;
        goto L20
    L22:
        this.zza.zzt(r63);
    L24:
        if (r22 >= r52.size()) goto L37;
        this.zza.zzt(((Integer) r52.get(r22)).intValue());
        r22 = r22 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r22 >= r52.size()) goto L38;
        this.zza.zzs(r42, ((Integer) r52.get(r22)).intValue());
        r22 = r22 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzK(int r22, long r32) {
        this.zza.zzu(r22, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzL(int r42, List r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zznx) == false) goto L17;
        zznx r53 = (zznx) r52;
        if (r6 == false) goto L15;
        this.zza.zzr(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzln.zzB(r53.zze(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzt(r62);
    L12:
        if (r22 >= r53.size()) goto L29;
        this.zza.zzv(r53.zze(r22));
        r22 = r22 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r22 >= r53.size()) goto L36;
        this.zza.zzu(r42, r53.zze(r22));
        r22 = r22 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzr(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L20:
        if (r44 >= r52.size()) goto L22;
        r63 = r63 + zzln.zzB(((Long) r52.get(r44)).longValue());
        r44 = r44 + 1;
        goto L20
    L22:
        this.zza.zzt(r63);
    L24:
        if (r22 >= r52.size()) goto L37;
        this.zza.zzv(((Long) r52.get(r22)).longValue());
        r22 = r22 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r22 >= r52.size()) goto L38;
        this.zza.zzu(r42, ((Long) r52.get(r22)).longValue());
        r22 = r22 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzb(int r22, boolean r32) {
        this.zza.zzd(r22, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzc(int r42, List r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzkv) == false) goto L17;
        zzkv r53 = (zzkv) r52;
        if (r6 == false) goto L15;
        this.zza.zzr(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r53.zzf(r43);
        r62 = r62 + 1;
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzt(r62);
    L12:
        if (r22 >= r53.size()) goto L29;
        this.zza.zzb(r53.zzf(r22) ? 1 : 0);
        r22 = r22 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r22 >= r53.size()) goto L36;
        this.zza.zzd(r42, r53.zzf(r22));
        r22 = r22 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzr(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L20:
        if (r44 >= r52.size()) goto L22;
        ((Boolean) r52.get(r44)).getClass();
        r63 = r63 + 1;
        r44 = r44 + 1;
        goto L20
    L22:
        this.zza.zzt(r63);
    L24:
        if (r22 >= r52.size()) goto L37;
        this.zza.zzb(((Boolean) r52.get(r22)).booleanValue() ? 1 : 0);
        r22 = r22 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r22 >= r52.size()) goto L38;
        this.zza.zzd(r42, ((Boolean) r52.get(r22)).booleanValue());
        r22 = r22 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzd(int r22, zzle r32) {
        this.zza.zze(r22, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zze(int r42, List r52) {
        int r02 = 0;
    L4:
        if (r02 >= r52.size()) goto L6;
        this.zza.zze(r42, (zzle) r52.get(r02));
        r02 = r02 + 1;
        goto L4
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzf(int r22, double r32) {
        this.zza.zzh(r22, Double.doubleToRawLongBits(r32));
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzg(int r42, List r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzmi) == false) goto L17;
        zzmi r53 = (zzmi) r52;
        if (r6 == false) goto L15;
        this.zza.zzr(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r53.zze(r43);
        r62 = r62 + 8;
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzt(r62);
    L12:
        if (r22 >= r53.size()) goto L29;
        this.zza.zzi(Double.doubleToRawLongBits(r53.zze(r22)));
        r22 = r22 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r22 >= r53.size()) goto L36;
        this.zza.zzh(r42, Double.doubleToRawLongBits(r53.zze(r22)));
        r22 = r22 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzr(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L20:
        if (r44 >= r52.size()) goto L22;
        ((Double) r52.get(r44)).getClass();
        r63 = r63 + 8;
        r44 = r44 + 1;
        goto L20
    L22:
        this.zza.zzt(r63);
    L24:
        if (r22 >= r52.size()) goto L37;
        this.zza.zzi(Double.doubleToRawLongBits(((Double) r52.get(r22)).doubleValue()));
        r22 = r22 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r22 >= r52.size()) goto L38;
        this.zza.zzh(r42, Double.doubleToRawLongBits(((Double) r52.get(r22)).doubleValue()));
        r22 = r22 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    @Deprecated
    public final void zzh(int r32) {
        this.zza.zzr(r32, 4);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzi(int r22, int r32) {
        this.zza.zzj(r22, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzj(int r42, List r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzne) == false) goto L17;
        zzne r53 = (zzne) r52;
        if (r6 == false) goto L15;
        this.zza.zzr(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzln.zzB(r53.zze(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzt(r62);
    L12:
        if (r22 >= r53.size()) goto L29;
        this.zza.zzk(r53.zze(r22));
        r22 = r22 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r22 >= r53.size()) goto L36;
        this.zza.zzj(r42, r53.zze(r22));
        r22 = r22 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzr(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L20:
        if (r44 >= r52.size()) goto L22;
        r63 = r63 + zzln.zzB(((Integer) r52.get(r44)).intValue());
        r44 = r44 + 1;
        goto L20
    L22:
        this.zza.zzt(r63);
    L24:
        if (r22 >= r52.size()) goto L37;
        this.zza.zzk(((Integer) r52.get(r22)).intValue());
        r22 = r22 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r22 >= r52.size()) goto L38;
        this.zza.zzj(r42, ((Integer) r52.get(r22)).intValue());
        r22 = r22 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzk(int r22, int r32) {
        this.zza.zzf(r22, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzl(int r42, List r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzne) == false) goto L17;
        zzne r53 = (zzne) r52;
        if (r6 == false) goto L15;
        this.zza.zzr(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r53.zze(r43);
        r62 = r62 + 4;
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzt(r62);
    L12:
        if (r22 >= r53.size()) goto L29;
        this.zza.zzg(r53.zze(r22));
        r22 = r22 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r22 >= r53.size()) goto L36;
        this.zza.zzf(r42, r53.zze(r22));
        r22 = r22 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzr(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L20:
        if (r44 >= r52.size()) goto L22;
        ((Integer) r52.get(r44)).getClass();
        r63 = r63 + 4;
        r44 = r44 + 1;
        goto L20
    L22:
        this.zza.zzt(r63);
    L24:
        if (r22 >= r52.size()) goto L37;
        this.zza.zzg(((Integer) r52.get(r22)).intValue());
        r22 = r22 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r22 >= r52.size()) goto L38;
        this.zza.zzf(r42, ((Integer) r52.get(r22)).intValue());
        r22 = r22 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzm(int r22, long r32) {
        this.zza.zzh(r22, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzn(int r42, List r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zznx) == false) goto L17;
        zznx r53 = (zznx) r52;
        if (r6 == false) goto L15;
        this.zza.zzr(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r53.zze(r43);
        r62 = r62 + 8;
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzt(r62);
    L12:
        if (r22 >= r53.size()) goto L29;
        this.zza.zzi(r53.zze(r22));
        r22 = r22 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r22 >= r53.size()) goto L36;
        this.zza.zzh(r42, r53.zze(r22));
        r22 = r22 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzr(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L20:
        if (r44 >= r52.size()) goto L22;
        ((Long) r52.get(r44)).getClass();
        r63 = r63 + 8;
        r44 = r44 + 1;
        goto L20
    L22:
        this.zza.zzt(r63);
    L24:
        if (r22 >= r52.size()) goto L37;
        this.zza.zzi(((Long) r52.get(r22)).longValue());
        r22 = r22 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r22 >= r52.size()) goto L38;
        this.zza.zzh(r42, ((Long) r52.get(r22)).longValue());
        r22 = r22 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzo(int r22, float r32) {
        this.zza.zzf(r22, Float.floatToRawIntBits(r32));
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzp(int r42, List r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzmv) == false) goto L17;
        zzmv r53 = (zzmv) r52;
        if (r6 == false) goto L15;
        this.zza.zzr(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r53.zze(r43);
        r62 = r62 + 4;
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzt(r62);
    L12:
        if (r22 >= r53.size()) goto L29;
        this.zza.zzg(Float.floatToRawIntBits(r53.zze(r22)));
        r22 = r22 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r22 >= r53.size()) goto L36;
        this.zza.zzf(r42, Float.floatToRawIntBits(r53.zze(r22)));
        r22 = r22 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzr(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L20:
        if (r44 >= r52.size()) goto L22;
        ((Float) r52.get(r44)).getClass();
        r63 = r63 + 4;
        r44 = r44 + 1;
        goto L20
    L22:
        this.zza.zzt(r63);
    L24:
        if (r22 >= r52.size()) goto L37;
        this.zza.zzg(Float.floatToRawIntBits(((Float) r52.get(r22)).floatValue()));
        r22 = r22 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r22 >= r52.size()) goto L38;
        this.zza.zzf(r42, Float.floatToRawIntBits(((Float) r52.get(r22)).floatValue()));
        r22 = r22 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzq(int r32, Object r42, zzow r52) {
        zzln r02 = this.zza;
        r02.zzr(r32, 3);
        r52.zzj((zzoi) r42, r02.zza);
        r02.zzr(r32, 4);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzr(int r22, int r32) {
        this.zza.zzj(r22, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzs(int r42, List r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzne) == false) goto L17;
        zzne r53 = (zzne) r52;
        if (r6 == false) goto L15;
        this.zza.zzr(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzln.zzB(r53.zze(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzt(r62);
    L12:
        if (r22 >= r53.size()) goto L29;
        this.zza.zzk(r53.zze(r22));
        r22 = r22 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r22 >= r53.size()) goto L36;
        this.zza.zzj(r42, r53.zze(r22));
        r22 = r22 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzr(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L20:
        if (r44 >= r52.size()) goto L22;
        r63 = r63 + zzln.zzB(((Integer) r52.get(r44)).intValue());
        r44 = r44 + 1;
        goto L20
    L22:
        this.zza.zzt(r63);
    L24:
        if (r22 >= r52.size()) goto L37;
        this.zza.zzk(((Integer) r52.get(r22)).intValue());
        r22 = r22 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r22 >= r52.size()) goto L38;
        this.zza.zzj(r42, ((Integer) r52.get(r22)).intValue());
        r22 = r22 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzt(int r22, long r32) {
        this.zza.zzu(r22, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzu(int r42, List r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zznx) == false) goto L17;
        zznx r53 = (zznx) r52;
        if (r6 == false) goto L15;
        this.zza.zzr(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzln.zzB(r53.zze(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzt(r62);
    L12:
        if (r22 >= r53.size()) goto L29;
        this.zza.zzv(r53.zze(r22));
        r22 = r22 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r22 >= r53.size()) goto L36;
        this.zza.zzu(r42, r53.zze(r22));
        r22 = r22 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzr(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L20:
        if (r44 >= r52.size()) goto L22;
        r63 = r63 + zzln.zzB(((Long) r52.get(r44)).longValue());
        r44 = r44 + 1;
        goto L20
    L22:
        this.zza.zzt(r63);
    L24:
        if (r22 >= r52.size()) goto L37;
        this.zza.zzv(((Long) r52.get(r22)).longValue());
        r22 = r22 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r22 >= r52.size()) goto L38;
        this.zza.zzu(r42, ((Long) r52.get(r22)).longValue());
        r22 = r22 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzv(int r22, Object r32, zzow r42) {
        zzln r02 = this.zza;
        r02.zzm(r22, (zzoi) r32, r42);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzw(int r22, Object r32) {
        if ((r32 instanceof zzle) == false) goto L6;
        this.zza.zzo(r22, (zzle) r32);
        return;
    L6:
        this.zza.zzn(r22, (zzoi) r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzx(int r22, int r32) {
        this.zza.zzf(r22, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzy(int r42, List r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzne) == false) goto L17;
        zzne r53 = (zzne) r52;
        if (r6 == false) goto L15;
        this.zza.zzr(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r53.zze(r43);
        r62 = r62 + 4;
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzt(r62);
    L12:
        if (r22 >= r53.size()) goto L29;
        this.zza.zzg(r53.zze(r22));
        r22 = r22 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r22 >= r53.size()) goto L36;
        this.zza.zzf(r42, r53.zze(r22));
        r22 = r22 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzr(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L20:
        if (r44 >= r52.size()) goto L22;
        ((Integer) r52.get(r44)).getClass();
        r63 = r63 + 4;
        r44 = r44 + 1;
        goto L20
    L22:
        this.zza.zzt(r63);
    L24:
        if (r22 >= r52.size()) goto L37;
        this.zza.zzg(((Integer) r52.get(r22)).intValue());
        r22 = r22 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r22 >= r52.size()) goto L38;
        this.zza.zzf(r42, ((Integer) r52.get(r22)).intValue());
        r22 = r22 + 1;
        goto L27
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzz(int r22, long r32) {
        this.zza.zzh(r22, r32);
    }
}
