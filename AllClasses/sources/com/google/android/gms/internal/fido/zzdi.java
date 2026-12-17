package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzdi extends zzdr {
    private final zzaz zza;
    private final int zzb;

    public zzdi(zzaz r42) {
        r42.getClass();
        this.zza = r42;
        int r43 = 0;
        int r02 = 0;
    L3:
        zzaz r12 = this.zza;
        if (r43 >= r12.size()) goto L9;
        int r13 = ((zzdr) r12.get(r43)).zzb();
        if (r02 >= r13) goto L8;
        r02 = r13;
    L8:
        r43 = r43 + 1;
        goto L3
    L9:
        int r03 = r02 + 1;
        this.zzb = r03;
        if (r03 > 4) goto L13;
        return;
    L13:
        throw new zzdh("Exceeded cutoff limit for max depth of cbor value");
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r52) {
        zzdr r53 = (zzdr) r52;
        if (zzdr.zzd((byte) -128) != r53.zza()) goto L15;
        zzdi r54 = (zzdi) r53;
        zzaz r02 = this.zza;
        int r12 = r02.size();
        zzaz r22 = r54.zza;
        if (r12 != r22.size()) goto L18;
        int r13 = 0;
    L9:
        zzaz r23 = this.zza;
        if (r13 >= r23.size()) goto L20;
        int r24 = ((zzdr) r23.get(r13)).compareTo((zzdr) r54.zza.get(r13));
        if (r24 != 0) goto L19;
        r13 = r13 + 1;
        goto L9
    L19:
        return r24;
    L20:
        return 0;
    L18:
        return r02.size() - r22.size();
    L15:
        return zzdr.zzd((byte) -128) - r53.zza();
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L9;
        return false;
    L9:
        if (zzdi.class == r42.getClass()) goto L12;
        return false;
    L12:
        return this.zza.equals(((zzdi) r42).zza);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zzdr.zzd((byte) -128)), this.zza});
    }

    public final String toString() {
        if (this.zza.isEmpty() == false) goto L6;
        return "[]";
    L6:
        ArrayList r02 = new ArrayList();
        zzaz r12 = this.zza;
        int r22 = r12.size();
        int r32 = 0;
    L7:
        if (r32 >= r22) goto L9;
        r02.add(((zzdr) r12.get(r32)).toString().replace("\n", "\n  "));
        r32 = r32 + 1;
        goto L7
    L9:
        zzag r13 = zzag.zza(",\n  ");
        StringBuilder r23 = new StringBuilder("[\n  ");
        r13.zzb(r23, r02.iterator());     // Catch: IOException -> L13
        r23.append("\n]");
        return r23.toString();
    L13:
        e = move-exception;
        throw new AssertionError(e);
    }

    @Override // com.google.android.gms.internal.fido.zzdr
    public final int zza() {
        return zzdr.zzd((byte) -128);
    }

    @Override // com.google.android.gms.internal.fido.zzdr
    public final int zzb() {
        return this.zzb;
    }
}
