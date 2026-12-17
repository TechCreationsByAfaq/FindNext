package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzav extends AbstractC1960a {
    public static final Parcelable.Creator<zzav> CREATOR = null;
    final int zza;
    public final String zzb;
    public final int zzc;

    static {
        CREATOR = new zzaw();
    }

    public zzav(int r12, String r22, int r32) {
        this.zza = 1;
        I.g(r22);
        this.zzb = r22;
        this.zzc = r32;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        int r02 = this.zza;
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(r02);
        AbstractC1812s.m(r52, 2, this.zzb, false);
        int r03 = this.zzc;
        AbstractC1812s.r(r52, 3, 4);
        r52.writeInt(r03);
        AbstractC1812s.t(r62, r52);
    }

    public zzav(String r22, int r32) {
        this(1, r22, r32);
    }
}
