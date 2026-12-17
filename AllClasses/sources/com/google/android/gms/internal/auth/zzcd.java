package com.google.android.gms.internal.auth;

import android.content.Context;

/* loaded from: classes.dex */
final class zzcd extends zzda {
    private final Context zza;
    private final zzdj zzb;

    public zzcd(Context r12, zzdj r22) {
        if (r12 == null) goto L7;
        this.zza = r12;
        this.zzb = r22;
        return;
    L7:
        throw new NullPointerException("Null context");
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof zzda) == false) goto L18;
        zzda r53 = (zzda) r52;
        if (this.zza.equals(r53.zza()) == false) goto L18;
        zzdj r12 = this.zzb;
        if (r12 != null) goto L15;
        if (r53.zzb() != null) goto L18;
    L17:
        return true;
    L15:
        if (r12.equals(r53.zzb()) == true) goto L17;
    L18:
        return false;
    }

    public final int hashCode() {
        int r02 = (this.zza.hashCode() ^ 1000003) * 1000003;
        zzdj r12 = this.zzb;
        if (r12 != null) goto L5;
        int r13 = 0;
    L7:
        return r02 ^ r13;
    L5:
        r13 = r12.hashCode();
        goto L7
    }

    public final String toString() {
        return "FlagsContext{context=" + this.zza.toString() + ", hermeticFileOverrides=" + String.valueOf(this.zzb) + "}";
    }

    @Override // com.google.android.gms.internal.auth.zzda
    public final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.auth.zzda
    public final zzdj zzb() {
        return this.zzb;
    }
}
