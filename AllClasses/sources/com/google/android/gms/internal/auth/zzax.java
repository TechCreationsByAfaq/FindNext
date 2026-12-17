package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzax extends AbstractC1960a {
    public static final Parcelable.Creator<zzax> CREATOR = null;
    final int zza;
    public final String zzb;

    static {
        CREATOR = new zzay();
    }

    public zzax(int r12, String r22) {
        this.zza = 1;
        I.g(r22);
        this.zzb = r22;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        int r02 = this.zza;
        AbstractC1812s.r(r42, 1, 4);
        r42.writeInt(r02);
        AbstractC1812s.m(r42, 2, this.zzb, false);
        AbstractC1812s.t(r53, r42);
    }

    public zzax(String r22) {
        this(1, r22);
    }
}
