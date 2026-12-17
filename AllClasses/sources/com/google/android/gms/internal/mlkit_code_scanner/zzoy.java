package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzoy extends AbstractC1960a {
    public static final Parcelable.Creator<zzoy> CREATOR = null;
    private final String zza;
    private final String zzb;
    private final int zzc;

    static {
        CREATOR = new zzpl();
    }

    public zzoy(String r12, String r22, int r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.zza, false);
        AbstractC1812s.m(r42, 2, this.zzb, false);
        int r02 = this.zzc;
        AbstractC1812s.r(r42, 3, 4);
        r42.writeInt(r02);
        AbstractC1812s.t(r53, r42);
    }

    public final int zza() {
        return this.zzc;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zza;
    }
}
