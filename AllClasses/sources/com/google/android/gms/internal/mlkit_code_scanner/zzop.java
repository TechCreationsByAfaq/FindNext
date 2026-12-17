package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzop extends AbstractC1960a {
    public static final Parcelable.Creator<zzop> CREATOR = null;
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final zzoo zzf;
    private final zzoo zzg;

    static {
        CREATOR = new zzpc();
    }

    public zzop(String r12, String r22, String r32, String r42, String r52, zzoo r6, zzoo r7) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = r52;
        this.zzf = r6;
        this.zzg = r7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 1, this.zza, false);
        AbstractC1812s.m(r52, 2, this.zzb, false);
        AbstractC1812s.m(r52, 3, this.zzc, false);
        AbstractC1812s.m(r52, 4, this.zzd, false);
        AbstractC1812s.m(r52, 5, this.zze, false);
        AbstractC1812s.l(r52, 6, this.zzf, r6, false);
        AbstractC1812s.l(r52, 7, this.zzg, r6, false);
        AbstractC1812s.t(r02, r52);
    }

    public final zzoo zza() {
        return this.zzg;
    }

    public final zzoo zzb() {
        return this.zzf;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zzc;
    }

    public final String zze() {
        return this.zzd;
    }

    public final String zzf() {
        return this.zze;
    }

    public final String zzg() {
        return this.zza;
    }
}
