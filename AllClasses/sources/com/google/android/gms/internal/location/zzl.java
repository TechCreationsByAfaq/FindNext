package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.v;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzl extends AbstractC1960a implements v {
    public static final Parcelable.Creator<zzl> CREATOR = null;
    public static final zzl zza = null;
    private final Status zzb;

    static {
        zza = new zzl(Status.f10158e);
        CREATOR = new zzm();
    }

    public zzl(Status r12) {
        this.zzb = r12;
    }

    @Override // com.google.android.gms.common.api.v
    public final Status getStatus() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.zzb, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
