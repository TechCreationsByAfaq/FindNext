package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzox extends AbstractC1960a {
    public static final Parcelable.Creator<zzox> CREATOR = null;
    private final String zza;
    private final String zzb;

    static {
        CREATOR = new zzpk();
    }

    public zzox(String r12, String r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.zza, false);
        AbstractC1812s.m(r42, 2, this.zzb, false);
        AbstractC1812s.t(r53, r42);
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
