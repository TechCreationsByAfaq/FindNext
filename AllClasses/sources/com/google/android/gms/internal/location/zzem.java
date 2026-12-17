package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import java.util.List;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzem extends AbstractC1960a {
    public static final Parcelable.Creator<zzem> CREATOR = null;
    private final List zza;
    private final PendingIntent zzb;
    private final String zzc;

    static {
        CREATOR = new zzen();
    }

    public zzem(List r12, PendingIntent r22, String r32) {
        if (r12 != null) goto L5;
        zzex r13 = zzex.zzi();
    L6:
        this.zza = r13;
        this.zzb = r22;
        this.zzc = r32;
        return;
    L5:
        r13 = zzex.zzj(r12);
        goto L6
    }

    public static zzem zza(List r32) {
        I.h(r32, "geofence can't be null.");
        I.a("Geofences must contains at least one id.", !r32.isEmpty());
        return new zzem(r32, null, "");
    }

    public static zzem zzb(PendingIntent r32) {
        I.h(r32, "PendingIntent can not be null.");
        return new zzem(null, r32, "");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        List r02 = this.zza;
        int r12 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.o(r52, 1, r02);
        AbstractC1812s.l(r52, 2, this.zzb, r6, false);
        AbstractC1812s.m(r52, 3, this.zzc, false);
        AbstractC1812s.t(r12, r52);
    }
}
