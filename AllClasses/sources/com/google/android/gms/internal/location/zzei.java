package com.google.android.gms.internal.location;

import Q2.H;
import Q2.I;
import Q2.K;
import Q2.L;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

@Deprecated
/* loaded from: classes.dex */
public final class zzei extends AbstractC1960a {
    public static final Parcelable.Creator<zzei> CREATOR = null;
    private final int zza;
    private final zzeg zzb;
    private final L zzc;
    private final I zzd;
    private final PendingIntent zze;
    private final zzr zzf;
    private final String zzg;

    static {
        CREATOR = new zzej();
    }

    public zzei(int r12, zzeg r22, IBinder r32, IBinder r42, PendingIntent r52, IBinder r6, String r7) {
        this.zza = r12;
        this.zzb = r22;
        zzr r13 = null;
        if (r32 == null) goto L5;
        L r23 = K.zzb(r32);
    L6:
        this.zzc = r23;
        this.zze = r52;
        if (r42 == null) goto L9;
        I r24 = H.zzb(r42);
    L10:
        this.zzd = r24;
        if (r6 == null) goto L16;
        IInterface r14 = r6.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
        if ((r14 instanceof zzr) == false) goto L15;
        r13 = (zzr) r14;
        goto L16
    L15:
        r13 = new zzp(r6);
    L16:
        this.zzf = r13;
        this.zzg = r7;
        return;
    L9:
        r24 = null;
        goto L10
    L5:
        r23 = null;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        int r02 = this.zza;
        int r12 = AbstractC1812s.s(20293, r7);
        AbstractC1812s.r(r7, 1, 4);
        r7.writeInt(r02);
        AbstractC1812s.l(r7, 2, this.zzb, r8, false);
        L r03 = this.zzc;
        IBinder r22 = null;
        if (r03 != null) goto L5;
        IBinder r04 = null;
    L6:
        AbstractC1812s.h(r7, 3, r04);
        AbstractC1812s.l(r7, 4, this.zze, r8, false);
        I r82 = this.zzd;
        if (r82 != null) goto L9;
        IBinder r83 = null;
    L10:
        AbstractC1812s.h(r7, 5, r83);
        zzr r84 = this.zzf;
        if (r84 == null) goto L14;
        r22 = r84.asBinder();
    L14:
        AbstractC1812s.h(r7, 6, r22);
        AbstractC1812s.m(r7, 8, this.zzg, false);
        AbstractC1812s.t(r12, r7);
        return;
    L9:
        r83 = r82.asBinder();
        goto L10
    L5:
        r04 = r03.asBinder();
        goto L6
    }
}
