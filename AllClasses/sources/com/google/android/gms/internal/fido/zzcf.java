package com.google.android.gms.internal.fido;

/* loaded from: classes.dex */
final class zzcf extends zzcg {
    private zzcf(zzcd r12, Character r22) {
        super(r12, r22);
        if (zzcd.zzd(r12).length != 64) goto L5;
        boolean r13 = true;
    L6:
        zzap.zzc(r13);
        return;
    L5:
        r13 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.fido.zzcg
    public final zzch zza(zzcd r22, Character r32) {
        return new zzcf(r22, r32);
    }

    @Override // com.google.android.gms.internal.fido.zzcg, com.google.android.gms.internal.fido.zzch
    public final void zzb(Appendable r6, byte[] r7, int r8, int r9) {
        int r02 = 0;
        zzap.zze(0, r9, r7.length);
        int r82 = r9;
    L4:
        if (r82 < 3) goto L6;
        int r22 = r7[r02] & 255;
        int r12 = r7[r02 + 1] & 255;
        int r13 = ((r12 << 8) | (r22 << 16)) | (r7[r02 + 2] & 255);
        r6.append(this.zzb.zza(r13 >>> 18));
        r6.append(this.zzb.zza((r13 >>> 12) & 63));
        r6.append(this.zzb.zza((r13 >>> 6) & 63));
        r6.append(this.zzb.zza(r13 & 63));
        r02 = r02 + 3;
        r82 = r82 - 3;
        goto L4
    L6:
        if (r02 >= r9) goto L10;
        zze(r6, r7, r02, r9 - r02);
        return;
    }

    public zzcf(String r22, String r32, Character r42) {
        this(new zzcd(r22, r32.toCharArray()), r42);
    }
}
