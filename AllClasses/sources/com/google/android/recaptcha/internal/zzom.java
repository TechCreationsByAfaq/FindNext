package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzom implements zzow {
    private final zzoi zza;
    private final zzpl zzb;
    private final boolean zzc;
    private final zzmp zzd;

    private zzom(zzpl r12, zzmp r22, zzoi r32) {
        this.zzb = r12;
        this.zzc = r32 instanceof zzna;
        this.zzd = r22;
        this.zza = r32;
    }

    public static zzom zzc(zzpl r12, zzmp r22, zzoi r32) {
        return new zzom(r12, r22, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final int zza(Object r32) {
        int r02 = ((zznd) r32).zzc.zzb();
        if (this.zzc == true) goto L5;
        return r02;
    L5:
        return r02 + ((zzna) r32).zzb.zzb();
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final int zzb(Object r32) {
        int r02 = ((zznd) r32).zzc.hashCode();
        if (this.zzc == true) goto L5;
        return r02;
    L5:
        return (r02 * 53) + ((zzna) r32).zzb.zza.hashCode();
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final Object zze() {
        zzoi r02 = this.zza;
        if ((r02 instanceof zznd) == false) goto L7;
        return ((zznd) r02).zzv();
    L7:
        return r02.zzad().zzl();
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzf(Object r22) {
        this.zzb.zzi(r22);
        this.zzd.zza(r22);
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzg(Object r22, Object r32) {
        zzoy.zzq(this.zzb, r22, r32);
        if (this.zzc == false) goto L6;
        zzoy.zzp(this.zzd, r22, r32);
        return;
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzh(Object r10, zzov r11, zzmo r12) {
        zzpl r02 = this.zzb;
        Object r13 = r02.zza(r10);
        ((zzna) r10).zzi();
    L45:
    L13:
        th = move-exception;
        r02.zzj(r10, r13);
        throw th;
    L4:
        if (r11.zzc() == Integer.MAX_VALUE) goto L19;
        int r22 = r11.zzd();     // Catch: Throwable -> L13
        int r52 = 0;
        if (r22 != 11) goto L9;
        zznc r23 = null;
        zzle r42 = null;
    L23:
        if (r11.zzc() == Integer.MAX_VALUE) goto L36;
        int r7 = r11.zzd();     // Catch: Throwable -> L13
        if (r7 == 16) goto L27;
        if (r7 == 26) goto L30;
        if (r11.zzO() == true) goto L23;
    L30:
        if (r23 != null) goto L32;
        r42 = r11.zzp();     // Catch: Throwable -> L13
        goto L23
    L32:
        throw null;     // Catch: Throwable -> L13
    L27:
        r52 = r11.zzj();     // Catch: Throwable -> L13
        r23 = r12.zza(this.zza, r52);     // Catch: Throwable -> L13
    L36:
        if (r11.zzd() != 12) goto L42;
        if (r42 == null) goto L45;
        if (r23 != null) goto L40;
        r02.zzg(r13, r52, r42);     // Catch: Throwable -> L13
        goto L45
    L40:
        throw null;     // Catch: Throwable -> L13
    L42:
        throw new zznn("Protocol message end-group tag did not match expected tag.");     // Catch: Throwable -> L13
    L9:
        if ((r22 & 7) == 2) goto L11;
        boolean r24 = r11.zzO();     // Catch: Throwable -> L13
    L17:
        if (r24 == false) goto L19;
    L11:
        if (r12.zza(this.zza, r22 >>> 3) != null) goto L15;
        r24 = r02.zzk(r13, r11, 0);     // Catch: Throwable -> L13
        goto L17
    L15:
        throw null;     // Catch: Throwable -> L13
    L19:
        r02.zzj(r10, r13);
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzi(Object r10, byte[] r11, int r12, int r13, zzkt r14) {
        zznd r15 = (zznd) r10;
        zzpm r22 = r15.zzc;
        if (r22 != zzpm.zzc()) goto L5;
        r22 = zzpm.zzf();
        r15.zzc = r22;
    L5:
        ((zzna) r10).zzi();
        zznc r16 = null;
    L6:
        if (r12 >= r13) goto L36;
        int r52 = zzku.zzi(r11, r12, r14);
        int r32 = r14.zza;
        if (r32 != 11) goto L10;
        int r122 = 0;
        zzle r33 = null;
    L18:
        if (r52 >= r13) goto L33;
        r52 = zzku.zzi(r11, r52, r14);
        int r6 = r14.zza;
        int r7 = r6 >>> 3;
        int r8 = r6 & 7;
        if (r7 != 2) goto L21;
        if (r8 != 0) goto L31;
        r52 = zzku.zzi(r11, r52, r14);
        r122 = r14.zza;
        r16 = r14.zzd.zza(this.zza, r122);
    L31:
        if (r6 == 12) goto L33;
        r52 = zzku.zzo(r6, r11, r52, r13, r14);
        goto L18
    L21:
        if (r7 != 3) goto L31;
        if (r16 != null) goto L26;
        if (r8 != 2) goto L31;
        r52 = zzku.zza(r11, r52, r14);
        r33 = (zzle) r14.zzc;
        goto L18
    L26:
        int r112 = zzos.zza;
        throw null;
    L33:
        if (r33 == null) goto L35;
        r22.zzj((r122 << 3) | 2, r33);
    L35:
        r12 = r52;
        goto L6
    L10:
        if ((r32 & 7) == 2) goto L11;
        r12 = zzku.zzo(r32, r11, r52, r13, r14);
        goto L6
    L11:
        r16 = r14.zzd.zza(this.zza, r32 >>> 3);
        if (r16 != null) goto L14;
        r12 = zzku.zzh(r32, r11, r52, r13, r22, r14);
        goto L6
    L14:
        int r113 = zzos.zza;
        throw null;
    L36:
        if (r12 != r13) goto L39;
        return;
    L39:
        throw new zznn("Failed to parse the message.");
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzj(Object r6, zzpy r7) {
        Iterator r02 = ((zzna) r6).zzb.zzf();
    L4:
        if (r02.hasNext() == false) goto L13;
        Map.Entry r12 = (Map.Entry) r02.next();
        zzms r22 = (zzms) r12.getKey();
        if (r22.zze() != zzpx.zzi) goto L12;
        r22.zzg();
        r22.zzf();
        if ((r12 instanceof zznp) == true) goto L9;
        r7.zzw(r22.zza(), r12.getValue());
        goto L4
    L9:
        r7.zzw(r22.zza(), ((zznp) r12).zza().zzb());
        goto L4
    L12:
        throw new IllegalStateException("Found invalid MessageSet item.");
    L13:
        ((zznd) r6).zzc.zzk(r7);
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final boolean zzk(Object r32, Object r42) {
        if (((zznd) r32).zzc.equals(((zznd) r42).zzc) == true) goto L7;
        return false;
    L7:
        if (this.zzc == true) goto L9;
        return true;
    L9:
        return ((zzna) r32).zzb.equals(((zzna) r42).zzb);
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final boolean zzl(Object r12) {
        return ((zzna) r12).zzb.zzk();
    }
}
