package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzor extends AbstractC1960a {
    public static final Parcelable.Creator<zzor> CREATOR = null;
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final String zzh;
    private final String zzi;
    private final String zzj;
    private final String zzk;
    private final String zzl;
    private final String zzm;
    private final String zzn;

    static {
        CREATOR = new zzpe();
    }

    public zzor(String r12, String r22, String r32, String r42, String r52, String r6, String r7, String r8, String r9, String r10, String r11, String r122, String r13, String r14) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = r52;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
        this.zzk = r11;
        this.zzl = r122;
        this.zzm = r13;
        this.zzn = r14;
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
        AbstractC1812s.m(r42, 8, this.zzh, false);
        AbstractC1812s.m(r42, 9, this.zzi, false);
        AbstractC1812s.m(r42, 10, this.zzj, false);
        AbstractC1812s.m(r42, 11, this.zzk, false);
        AbstractC1812s.m(r42, 12, this.zzl, false);
        AbstractC1812s.m(r42, 13, this.zzm, false);
        AbstractC1812s.m(r42, 14, this.zzn, false);
        AbstractC1812s.t(r53, r42);
    }

    public final String zza() {
        return this.zzg;
    }

    public final String zzb() {
        return this.zzh;
    }

    public final String zzc() {
        return this.zzf;
    }

    public final String zzd() {
        return this.zzi;
    }

    public final String zze() {
        return this.zzm;
    }

    public final String zzf() {
        return this.zza;
    }

    public final String zzg() {
        return this.zzl;
    }

    public final String zzh() {
        return this.zzb;
    }

    public final String zzi() {
        return this.zze;
    }

    public final String zzj() {
        return this.zzk;
    }

    public final String zzk() {
        return this.zzn;
    }

    public final String zzl() {
        return this.zzd;
    }

    public final String zzm() {
        return this.zzj;
    }

    public final String zzn() {
        return this.zzc;
    }
}
