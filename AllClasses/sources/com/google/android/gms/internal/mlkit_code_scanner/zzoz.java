package com.google.android.gms.internal.mlkit_code_scanner;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzoz extends AbstractC1960a {
    public static final Parcelable.Creator<zzoz> CREATOR = null;
    private final int zza;
    private final String zzb;
    private final String zzc;
    private final byte[] zzd;
    private final Point[] zze;
    private final int zzf;
    private final zzos zzg;
    private final zzov zzh;
    private final zzow zzi;
    private final zzoy zzj;
    private final zzox zzk;
    private final zzot zzl;
    private final zzop zzm;
    private final zzoq zzn;
    private final zzor zzo;

    static {
        CREATOR = new zzpa();
    }

    public zzoz(int r32, String r42, String r52, byte[] r6, Point[] r7, int r8, zzos r9, zzov r10, zzow r11, zzoy r12, zzox r13, zzot r14, zzop r15, zzoq r16, zzor r17) {
        this.zza = r32;
        this.zzb = r42;
        this.zzc = r52;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r11;
        this.zzj = r12;
        this.zzk = r13;
        this.zzl = r14;
        this.zzm = r15;
        this.zzn = r16;
        this.zzo = r17;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        int r12 = this.zza;
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(r12);
        AbstractC1812s.m(r6, 2, this.zzb, false);
        AbstractC1812s.m(r6, 3, this.zzc, false);
        AbstractC1812s.f(r6, 4, this.zzd, false);
        AbstractC1812s.p(r6, 5, this.zze, r7);
        int r13 = this.zzf;
        AbstractC1812s.r(r6, 6, 4);
        r6.writeInt(r13);
        AbstractC1812s.l(r6, 7, this.zzg, r7, false);
        AbstractC1812s.l(r6, 8, this.zzh, r7, false);
        AbstractC1812s.l(r6, 9, this.zzi, r7, false);
        AbstractC1812s.l(r6, 10, this.zzj, r7, false);
        AbstractC1812s.l(r6, 11, this.zzk, r7, false);
        AbstractC1812s.l(r6, 12, this.zzl, r7, false);
        AbstractC1812s.l(r6, 13, this.zzm, r7, false);
        AbstractC1812s.l(r6, 14, this.zzn, r7, false);
        AbstractC1812s.l(r6, 15, this.zzo, r7, false);
        AbstractC1812s.t(r02, r6);
    }

    public final int zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzf;
    }

    public final zzop zzc() {
        return this.zzm;
    }

    public final zzoq zzd() {
        return this.zzn;
    }

    public final zzor zze() {
        return this.zzo;
    }

    public final zzos zzf() {
        return this.zzg;
    }

    public final zzot zzg() {
        return this.zzl;
    }

    public final zzov zzh() {
        return this.zzh;
    }

    public final zzow zzi() {
        return this.zzi;
    }

    public final zzox zzj() {
        return this.zzk;
    }

    public final zzoy zzk() {
        return this.zzj;
    }

    public final String zzl() {
        return this.zzb;
    }

    public final String zzm() {
        return this.zzc;
    }

    public final byte[] zzn() {
        return this.zzd;
    }
}
