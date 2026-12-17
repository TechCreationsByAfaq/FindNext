package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzdo extends zzdr {
    private final int zza;
    private final zzbg zzb;

    public zzdo(zzbg r42) {
        r42.getClass();
        this.zzb = r42;
        zzcb r43 = r42.zzc().zzd();
        int r02 = 0;
    L4:
        if (r43.hasNext() == false) goto L11;
        Map.Entry r12 = (Map.Entry) r43.next();
        int r22 = ((zzdr) r12.getKey()).zzb();
        if (r02 >= r22) goto L8;
        r02 = r22;
    L8:
        int r13 = ((zzdr) r12.getValue()).zzb();
        if (r02 >= r13) goto L4;
        r02 = r13;
        goto L4
    L11:
        int r03 = r02 + 1;
        this.zza = r03;
        if (r03 > 4) goto L15;
        return;
    L15:
        throw new zzdh("Exceeded cutoff limit for max depth of cbor value");
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r6) {
        zzdr r62 = (zzdr) r6;
        int r02 = r62.zza();
        if (zzdr.zzd((byte) -96) == r02) goto L6;
        int r63 = r62.zza();
        int r03 = zzdr.zzd((byte) -96);
    L27:
        return r03 - r63;
    L6:
        zzdo r64 = (zzdo) r62;
        if (this.zzb.size() == r64.zzb.size()) goto L9;
        r03 = this.zzb.size();
        r63 = r64.zzb.size();
        goto L27
    L9:
        zzcb r04 = this.zzb.zzc().zzd();
        zzcb r65 = r64.zzb.zzc().zzd();
    L11:
        if (r04.hasNext() == false) goto L13;
    L16:
        Map.Entry r12 = (Map.Entry) r04.next();
        Map.Entry r22 = (Map.Entry) r65.next();
        int r32 = ((zzdr) r12.getKey()).compareTo((zzdr) r22.getKey());
        if (r32 != 0) goto L29;
        int r13 = ((zzdr) r12.getValue()).compareTo((zzdr) r22.getValue());
        if (r13 == 0) goto L11;
        return r13;
    L29:
        return r32;
    L13:
        if (r65.hasNext() == true) goto L16;
        return 0;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L9;
        return false;
    L9:
        if (zzdo.class == r42.getClass()) goto L12;
        return false;
    L12:
        return this.zzb.equals(((zzdo) r42).zzb);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zzdr.zzd((byte) -96)), this.zzb});
    }

    public final String toString() {
        if (this.zzb.isEmpty() == false) goto L6;
        return "{}";
    L6:
        LinkedHashMap r02 = new LinkedHashMap();
        zzcb r12 = this.zzb.zzc().zzd();
    L8:
        if (r12.hasNext() == false) goto L10;
        Map.Entry r22 = (Map.Entry) r12.next();
        r02.put(((zzdr) r22.getKey()).toString().replace("\n", "\n  "), ((zzdr) r22.getValue()).toString().replace("\n", "\n  "));
        goto L8
    L10:
        zzag r13 = zzag.zza(",\n  ");
        StringBuilder r23 = new StringBuilder("{\n  ");
        zzaf.zza(r23, r02.entrySet().iterator(), r13, " : ");     // Catch: IOException -> L14
        r23.append("\n}");
        return r23.toString();
    L14:
        e = move-exception;
        throw new AssertionError(e);
    }

    @Override // com.google.android.gms.internal.fido.zzdr
    public final int zza() {
        return zzdr.zzd((byte) -96);
    }

    @Override // com.google.android.gms.internal.fido.zzdr
    public final int zzb() {
        return this.zza;
    }

    public final zzbg zzc() {
        return this.zzb;
    }
}
