package com.google.android.gms.internal.location;

import Q2.I;
import Q2.L;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzee extends AbstractC1960a {
    public static final Parcelable.Creator<zzee> CREATOR = null;
    private final int zza;
    private final IBinder zzb;
    private final IBinder zzc;
    private final PendingIntent zzd;
    private final String zze;

    static {
        CREATOR = new zzef();
    }

    public zzee(int r12, IBinder r22, IBinder r32, PendingIntent r42, String r52) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = r52;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r8v0, types: [Q2.L, android.os.IBinder] */
    public static zzee zza(IInterface r7, L r8, String r9) {
        if (r7 != null) goto L6;
        r7 = null;
    L6:
        return new zzee(1, r7, r8, null, r9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r8v0, types: [Q2.I, android.os.IBinder] */
    public static zzee zzb(IInterface r7, I r8, String r9) {
        if (r7 != null) goto L6;
        r7 = null;
    L6:
        return new zzee(2, r7, r8, null, r9);
    }

    public static zzee zzc(PendingIntent r7) {
        return new zzee(3, null, null, r7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzee zzd(zzz r7) {
        return new zzee(4, null, r7, null, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = this.zza;
        int r12 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(r02);
        AbstractC1812s.h(r52, 2, this.zzb);
        AbstractC1812s.h(r52, 3, this.zzc);
        AbstractC1812s.l(r52, 4, this.zzd, r6, false);
        AbstractC1812s.m(r52, 6, this.zze, false);
        AbstractC1812s.t(r12, r52);
    }
}
