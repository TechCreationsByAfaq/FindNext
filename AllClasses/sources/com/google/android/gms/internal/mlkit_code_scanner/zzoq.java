package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzoq extends AbstractC1960a {
    public static final Parcelable.Creator<zzoq> CREATOR = null;
    private final zzou zza;
    private final String zzb;
    private final String zzc;
    private final zzov[] zzd;
    private final zzos[] zze;
    private final String[] zzf;
    private final zzon[] zzg;

    static {
        CREATOR = new zzpd();
    }

    public zzoq(zzou r12, String r22, String r32, zzov[] r42, zzos[] r52, String[] r6, zzon[] r7) {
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
        AbstractC1812s.l(r52, 1, this.zza, r6, false);
        AbstractC1812s.m(r52, 2, this.zzb, false);
        AbstractC1812s.m(r52, 3, this.zzc, false);
        AbstractC1812s.p(r52, 4, this.zzd, r6);
        AbstractC1812s.p(r52, 5, this.zze, r6);
        AbstractC1812s.n(r52, 6, this.zzf, false);
        AbstractC1812s.p(r52, 7, this.zzg, r6);
        AbstractC1812s.t(r02, r52);
    }

    public final zzou zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzc;
    }

    public final zzon[] zzd() {
        return this.zzg;
    }

    public final zzos[] zze() {
        return this.zze;
    }

    public final zzov[] zzf() {
        return this.zzd;
    }

    public final String[] zzg() {
        return this.zzf;
    }
}
