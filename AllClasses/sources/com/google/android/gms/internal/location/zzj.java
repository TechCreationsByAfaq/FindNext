package com.google.android.gms.internal.location;

import Q2.E;
import Q2.F;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzj extends AbstractC1960a {
    public static final Parcelable.Creator<zzj> CREATOR = null;
    final int zza;
    final zzh zzb;
    final F zzc;
    final zzr zzd;

    static {
        CREATOR = new zzk();
    }

    public zzj(int r12, zzh r22, IBinder r32, IBinder r42) {
        this.zza = r12;
        this.zzb = r22;
        zzr r13 = null;
        if (r32 != null) goto L5;
        F r23 = null;
    L6:
        this.zzc = r23;
        if (r42 == null) goto L13;
        IInterface r14 = r42.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
        if ((r14 instanceof zzr) == false) goto L12;
        r13 = (zzr) r14;
        goto L13
    L12:
        r13 = new zzp(r42);
    L13:
        this.zzd = r13;
        return;
    L5:
        r23 = E.zzb(r32);
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        int r12 = this.zza;
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(r12);
        AbstractC1812s.l(r6, 2, this.zzb, r7, false);
        F r72 = this.zzc;
        IBinder r13 = null;
        if (r72 != null) goto L5;
        IBinder r73 = null;
    L6:
        AbstractC1812s.h(r6, 3, r73);
        zzr r74 = this.zzd;
        if (r74 == null) goto L10;
        r13 = r74.asBinder();
    L10:
        AbstractC1812s.h(r6, 4, r13);
        AbstractC1812s.t(r02, r6);
        return;
    L5:
        r73 = r72.asBinder();
        goto L6
    }
}
