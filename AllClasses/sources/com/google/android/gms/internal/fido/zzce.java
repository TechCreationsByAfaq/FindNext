package com.google.android.gms.internal.fido;

/* loaded from: classes.dex */
final class zzce extends zzcg {
    final char[] zza;

    private zzce(zzcd r52) {
        super(r52, null);
        this.zza = new char[512];
        int r22 = 0;
        if (zzcd.zzd(r52).length != 16) goto L5;
        boolean r02 = true;
    L6:
        zzap.zzc(r02);
    L8:
        if (r22 >= 256) goto L10;
        this.zza[r22] = r52.zza(r22 >>> 4);
        this.zza[r22 | 256] = r52.zza(r22 & 15);
        r22 = r22 + 1;
        goto L8
    L10:
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.fido.zzcg
    public final zzch zza(zzcd r12, Character r22) {
        return new zzce(r12);
    }

    @Override // com.google.android.gms.internal.fido.zzcg, com.google.android.gms.internal.fido.zzch
    public final void zzb(Appendable r32, byte[] r42, int r52, int r6) {
        int r02 = 0;
        zzap.zze(0, r6, r42.length);
    L3:
        if (r02 >= r6) goto L5;
        int r53 = r42[r02] & 255;
        r32.append(this.zza[r53]);
        r32.append(this.zza[r53 | 256]);
        r02 = r02 + 1;
        goto L3
    }

    public zzce(String r22, String r32) {
        this(new zzcd("base16()", "0123456789ABCDEF".toCharArray()));
    }
}
