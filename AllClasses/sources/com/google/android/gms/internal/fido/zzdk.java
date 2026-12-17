package com.google.android.gms.internal.fido;

import f5.f;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzdk extends zzdr {
    private final zzcz zza;

    public zzdk(zzcz r12) {
        this.zza = r12;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r52) {
        zzdr r53 = (zzdr) r52;
        int r02 = r53.zza();
        if (zzdr.zzd((byte) 64) == r02) goto L5;
        int r54 = r53.zza();
        return zzdr.zzd((byte) 64) - r54;
    L5:
        zzdk r55 = (zzdk) r53;
        zzcz r03 = this.zza;
        int r12 = r03.zzd();
        zzcz r22 = r55.zza;
        if (r12 != r22.zzd()) goto L11;
        byte[] r04 = r03.zzm();
        byte[] r56 = r55.zza.zzm();
        return zzco.zza().compare(r04, r56);
    L11:
        return r03.zzd() - r22.zzd();
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L9;
        return false;
    L9:
        if (zzdk.class == r42.getClass()) goto L12;
        return false;
    L12:
        return this.zza.equals(((zzdk) r42).zza);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zzdr.zzd((byte) 64)), this.zza});
    }

    public final String toString() {
        zzch r02 = zzch.zzf().zzd();
        byte[] r12 = this.zza.zzm();
        return f.s("h'", r02.zzg(r12, 0, r12.length), "'");
    }

    @Override // com.google.android.gms.internal.fido.zzdr
    public final int zza() {
        return zzdr.zzd((byte) 64);
    }

    public final zzcz zzc() {
        return this.zza;
    }
}
