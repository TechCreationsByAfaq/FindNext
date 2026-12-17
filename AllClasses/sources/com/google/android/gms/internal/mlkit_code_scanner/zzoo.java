package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzoo extends AbstractC1960a {
    public static final Parcelable.Creator<zzoo> CREATOR = null;
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final int zze;
    private final int zzf;
    private final boolean zzg;
    private final String zzh;

    static {
        CREATOR = new zzpb();
    }

    public zzoo(int r12, int r22, int r32, int r42, int r52, int r6, boolean r7, String r8) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = r52;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        int r02 = this.zza;
        AbstractC1812s.r(r42, 1, 4);
        r42.writeInt(r02);
        int r03 = this.zzb;
        AbstractC1812s.r(r42, 2, 4);
        r42.writeInt(r03);
        int r04 = this.zzc;
        AbstractC1812s.r(r42, 3, 4);
        r42.writeInt(r04);
        int r05 = this.zzd;
        AbstractC1812s.r(r42, 4, 4);
        r42.writeInt(r05);
        int r06 = this.zze;
        AbstractC1812s.r(r42, 5, 4);
        r42.writeInt(r06);
        int r07 = this.zzf;
        AbstractC1812s.r(r42, 6, 4);
        r42.writeInt(r07);
        boolean r08 = this.zzg;
        AbstractC1812s.r(r42, 7, 4);
        r42.writeInt(r08 ? 1 : 0);
        AbstractC1812s.m(r42, 8, this.zzh, false);
        AbstractC1812s.t(r53, r42);
    }

    public final int zza() {
        return this.zzc;
    }

    public final int zzb() {
        return this.zzd;
    }

    public final int zzc() {
        return this.zze;
    }

    public final int zzd() {
        return this.zzb;
    }

    public final int zze() {
        return this.zzf;
    }

    public final int zzf() {
        return this.zza;
    }

    public final String zzg() {
        return this.zzh;
    }

    public final boolean zzh() {
        return this.zzg;
    }
}
