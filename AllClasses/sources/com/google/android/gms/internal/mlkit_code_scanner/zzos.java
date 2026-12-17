package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzos extends AbstractC1960a {
    public static final Parcelable.Creator<zzos> CREATOR = null;
    private final int zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;

    static {
        CREATOR = new zzpf();
    }

    public zzos(int r12, String r22, String r32, String r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        int r02 = this.zza;
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(r02);
        AbstractC1812s.m(r52, 2, this.zzb, false);
        AbstractC1812s.m(r52, 3, this.zzc, false);
        AbstractC1812s.m(r52, 4, this.zzd, false);
        AbstractC1812s.t(r62, r52);
    }

    public final int zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzd;
    }

    public final String zzd() {
        return this.zzc;
    }
}
