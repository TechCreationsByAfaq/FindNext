package com.google.android.gms.internal.fido;

import f5.f;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzdp extends zzdr {
    private final String zza;

    public zzdp(String r12) {
        this.zza = r12;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r42) {
        zzdr r43 = (zzdr) r42;
        int r02 = r43.zza();
        if (zzdr.zzd((byte) 96) == r02) goto L6;
        int r44 = r43.zza();
        int r03 = zzdr.zzd((byte) 96);
    L11:
        return r03 - r44;
    L6:
        String r04 = this.zza;
        int r12 = r04.length();
        String r45 = ((zzdp) r43).zza;
        if (r12 == r45.length()) goto L10;
        r03 = r04.length();
        r44 = r45.length();
        goto L11
    L10:
        return r04.compareTo(r45);
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L9;
        return false;
    L9:
        if (zzdp.class == r42.getClass()) goto L12;
        return false;
    L12:
        return this.zza.equals(((zzdp) r42).zza);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zzdr.zzd((byte) 96)), this.zza});
    }

    public final String toString() {
        return f.s("\"", this.zza, "\"");
    }

    @Override // com.google.android.gms.internal.fido.zzdr
    public final int zza() {
        return zzdr.zzd((byte) 96);
    }
}
