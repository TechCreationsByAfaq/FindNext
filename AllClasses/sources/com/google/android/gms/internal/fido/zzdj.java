package com.google.android.gms.internal.fido;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzdj extends zzdr {
    private final boolean zza;

    public zzdj(boolean r12) {
        this.zza = r12;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r52) {
        zzdr r53 = (zzdr) r52;
        if (zzdr.zzd((byte) -32) != r53.zza()) goto L14;
        zzdj r54 = (zzdj) r53;
        int r12 = 21;
        if (true == this.zza) goto L8;
        int r02 = 20;
    L10:
        if (true == r54.zza) goto L13;
        r12 = 20;
    L13:
        return r02 - r12;
    L8:
        r02 = 21;
        goto L10
    L14:
        return zzdr.zzd((byte) -32) - r53.zza();
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L9;
        return false;
    L9:
        if (zzdj.class == r52.getClass()) goto L12;
        return false;
    L12:
        if (this.zza != ((zzdj) r52).zza) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zzdr.zzd((byte) -32)), Boolean.valueOf(this.zza)});
    }

    public final String toString() {
        return Boolean.toString(this.zza);
    }

    @Override // com.google.android.gms.internal.fido.zzdr
    public final int zza() {
        return zzdr.zzd((byte) -32);
    }
}
