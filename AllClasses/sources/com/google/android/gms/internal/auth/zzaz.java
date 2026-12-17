package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzaz extends AbstractC1960a {
    public static final Parcelable.Creator<zzaz> CREATOR = null;
    final int zza;
    public final String zzb;
    public final byte[] zzc;

    static {
        CREATOR = new zzba();
    }

    public zzaz(int r12, String r22, byte[] r32) {
        this.zza = 1;
        I.g(r22);
        this.zzb = r22;
        I.g(r32);
        this.zzc = r32;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        int r02 = this.zza;
        AbstractC1812s.r(r42, 1, 4);
        r42.writeInt(r02);
        AbstractC1812s.m(r42, 2, this.zzb, false);
        AbstractC1812s.f(r42, 3, this.zzc, false);
        AbstractC1812s.t(r53, r42);
    }

    public zzaz(String r22, byte[] r32) {
        this(1, r22, r32);
    }
}
