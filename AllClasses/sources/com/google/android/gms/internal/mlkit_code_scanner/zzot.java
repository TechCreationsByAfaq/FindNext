package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzot extends AbstractC1960a {
    public static final Parcelable.Creator<zzot> CREATOR = null;
    private final double zza;
    private final double zzb;

    static {
        CREATOR = new zzpg();
    }

    public zzot(double r12, double r32) {
        this.zza = r12;
        this.zzb = r32;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        double r02 = this.zza;
        AbstractC1812s.r(r52, 1, 8);
        r52.writeDouble(r02);
        double r03 = this.zzb;
        AbstractC1812s.r(r52, 2, 8);
        r52.writeDouble(r03);
        AbstractC1812s.t(r62, r52);
    }

    public final double zza() {
        return this.zza;
    }

    public final double zzb() {
        return this.zzb;
    }
}
