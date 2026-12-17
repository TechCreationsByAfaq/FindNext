package com.google.android.gms.internal.auth;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzbb extends AbstractC1960a {
    public static final Parcelable.Creator<zzbb> CREATOR = null;
    final int zza;
    public final String zzb;
    public final PendingIntent zzc;

    static {
        CREATOR = new zzbc();
    }

    public zzbb(int r12, String r22, PendingIntent r32) {
        this.zza = 1;
        I.g(r22);
        this.zzb = r22;
        I.g(r32);
        this.zzc = r32;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        int r12 = this.zza;
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(r12);
        AbstractC1812s.m(r52, 2, this.zzb, false);
        AbstractC1812s.l(r52, 3, this.zzc, r6, false);
        AbstractC1812s.t(r02, r52);
    }

    public zzbb(String r22, PendingIntent r32) {
        this(1, r22, r32);
    }
}
