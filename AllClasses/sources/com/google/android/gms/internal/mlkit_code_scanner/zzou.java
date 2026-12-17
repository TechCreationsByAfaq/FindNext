package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzou extends AbstractC1960a {
    public static final Parcelable.Creator<zzou> CREATOR = null;
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;

    static {
        CREATOR = new zzph();
    }

    public zzou(String r12, String r22, String r32, String r42, String r52, String r6, String r7) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = r52;
        this.zzf = r6;
        this.zzg = r7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.zza, false);
        AbstractC1812s.m(r42, 2, this.zzb, false);
        AbstractC1812s.m(r42, 3, this.zzc, false);
        AbstractC1812s.m(r42, 4, this.zzd, false);
        AbstractC1812s.m(r42, 5, this.zze, false);
        AbstractC1812s.m(r42, 6, this.zzf, false);
        AbstractC1812s.m(r42, 7, this.zzg, false);
        AbstractC1812s.t(r53, r42);
    }

    public final String zza() {
        return this.zzd;
    }

    public final String zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzf;
    }

    public final String zzd() {
        return this.zze;
    }

    public final String zze() {
        return this.zzc;
    }

    public final String zzf() {
        return this.zzb;
    }

    public final String zzg() {
        return this.zzg;
    }
}
