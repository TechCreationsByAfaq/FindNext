package com.google.android.gms.internal.fido;

import java.math.RoundingMode;

/* loaded from: classes.dex */
class zzcg extends zzch {
    private volatile zzch zza;
    final zzcd zzb;
    final Character zzc;

    public zzcg(zzcd r32, Character r42) {
        this.zzb = r32;
        if (r42 != null) goto L5;
    L9:
        this.zzc = r42;
        return;
    L5:
        if (r32.zzc('=') == false) goto L9;
        throw new IllegalArgumentException(zzaq.zza("Padding character %s was already in alphabet", new Object[]{r42}));
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzcg) == false) goto L13;
        zzcg r43 = (zzcg) r42;
        if (this.zzb.equals(r43.zzb) == false) goto L13;
        Character r02 = this.zzc;
        Character r44 = r43.zzc;
        if (r02 == r44) goto L11;
        if (r02 == null) goto L13;
        if (r02.equals(r44) == false) goto L13;
        return true;
    L11:
        return true;
    L13:
        return false;
    }

    public final int hashCode() {
        int r02 = this.zzb.hashCode();
        Character r12 = this.zzc;
        if (r12 != null) goto L5;
        int r13 = 0;
    L7:
        return r02 ^ r13;
    L5:
        r13 = r12.hashCode();
        goto L7
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("BaseEncoding.");
        r02.append(this.zzb);
        if ((8 % this.zzb.zzb) == 0) goto L9;
        if (this.zzc != null) goto L7;
        r02.append(".omitPadding()");
        goto L9
    L7:
        r02.append(".withPadChar('");
        r02.append(this.zzc);
        r02.append("')");
    L9:
        return r02.toString();
    }

    public zzch zza(zzcd r22, Character r32) {
        return new zzcg(r22, r32);
    }

    @Override // com.google.android.gms.internal.fido.zzch
    public void zzb(Appendable r32, byte[] r42, int r52, int r6) {
        int r02 = 0;
        zzap.zze(0, r6, r42.length);
    L3:
        if (r02 >= r6) goto L5;
        zze(r32, r42, r02, Math.min(this.zzb.zzd, r6 - r02));
        r02 = r02 + this.zzb.zzd;
        goto L3
    }

    @Override // com.google.android.gms.internal.fido.zzch
    public final int zzc(int r42) {
        zzcd r02 = this.zzb;
        int r12 = r02.zzc;
        return zzcj.zza(r42, r02.zzd, RoundingMode.CEILING) * r12;
    }

    @Override // com.google.android.gms.internal.fido.zzch
    public final zzch zzd() {
        zzch r02 = this.zza;
        if (r02 != null) goto L9;
        zzcd r03 = this.zzb.zzb();
        if (r03 != this.zzb) goto L7;
        r02 = this;
    L8:
        this.zza = r02;
        goto L9
    L7:
        r02 = zza(r03, this.zzc);
    L9:
        return r02;
    }

    public final void zze(Appendable r8, byte[] r9, int r10, int r11) {
        zzap.zze(r10, r10 + r11, r9.length);
        int r12 = 0;
        if (r11 > this.zzb.zzd) goto L5;
        boolean r02 = true;
    L6:
        zzap.zzc(r02);
        long r22 = 0;
        int r03 = 0;
    L8:
        if (r03 >= r11) goto L10;
        r22 = (r22 | (r9[r10 + r03] & 255)) << 8;
        r03 = r03 + 1;
        goto L8
    L10:
        int r92 = ((r11 + 1) * 8) - this.zzb.zzb;
    L12:
        if (r12 >= (r11 * 8)) goto L15;
        zzcd r102 = this.zzb;
        r8.append(r102.zza(r102.zza & ((int) (r22 >>> (r92 - r12)))));
        r12 = r12 + this.zzb.zzb;
        goto L12
    L15:
        if (this.zzc != null) goto L17;
        return;
    L17:
        if (r12 >= (this.zzb.zzd * 8)) goto L23;
        this.zzc.getClass();
        r8.append('=');
        r12 = r12 + this.zzb.zzb;
        goto L17
    L23:
        return;
    L5:
        r02 = false;
        goto L6
    }

    public zzcg(String r22, String r32, Character r42) {
        this(new zzcd(r22, r32.toCharArray()), r42);
    }
}
