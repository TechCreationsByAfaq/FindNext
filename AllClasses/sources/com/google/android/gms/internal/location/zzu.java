package com.google.android.gms.internal.location;

import Q2.A;
import Q2.C0449d;
import Q2.C0451f;
import Q2.m;
import Q2.n;
import Q2.s;
import Q2.v;
import Q2.w;
import android.app.PendingIntent;
import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.InterfaceC0851k;
import com.google.android.gms.common.internal.AbstractBinderC0881p;
import com.google.android.gms.common.internal.InterfaceC0882q;
import com.google.android.gms.common.internal.Y;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;

/* loaded from: classes.dex */
public final class zzu extends zza implements zzv {
    public zzu(IBinder r22) {
        super(r22, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzA(Location r22) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc(13, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzB(Location r22, InterfaceC0851k r32) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzc(r02, r32);
        zzc(85, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzC(zzr r22) {
        Parcel r02 = zza();
        zzc.zzc(r02, r22);
        zzc(67, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzD(s r12, zzab r22, String r32) {
        Parcel r33 = zza();
        zzc.zzb(r33, r12);
        zzc.zzc(r33, r22);
        r33.writeString(null);
        zzc(63, r33);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzE(zzo r22) {
        Parcel r02 = zza();
        zzc.zzc(r02, r22);
        zzc(95, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzF(zzj r22) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc(75, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzd(m r22, PendingIntent r32, zzt r42) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzb(r02, r32);
        zzc.zzc(r02, r42);
        zzc(57, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zze(m r22, PendingIntent r32, InterfaceC0851k r42) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzb(r02, r32);
        zzc.zzc(r02, r42);
        zzc(97, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzf(zzem r22, zzt r32) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzc(r02, r32);
        zzc(74, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzg(zzem r22, InterfaceC0851k r32) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzc(r02, r32);
        zzc(98, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzh(long r12, boolean r32, PendingIntent r42) {
        Parcel r33 = zza();
        r33.writeLong(r12);
        int r13 = zzc.zza;
        r33.writeInt(1);
        zzc.zzb(r33, r42);
        zzc(5, r33);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzi(A r22, PendingIntent r32, InterfaceC0851k r42) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzb(r02, r32);
        zzc.zzc(r02, r42);
        zzc(70, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzj(C0449d r22, PendingIntent r32, InterfaceC0851k r42) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzb(r02, r32);
        zzc.zzc(r02, r42);
        zzc(72, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzk(PendingIntent r22, InterfaceC0851k r32) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzc(r02, r32);
        zzc(73, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzl(PendingIntent r22) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc(6, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzm(PendingIntent r22, v r32, InterfaceC0851k r42) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzb(r02, r32);
        zzc.zzc(r02, r42);
        zzc(79, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzn(PendingIntent r22, InterfaceC0851k r32) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzc(r02, r32);
        zzc(69, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzo(w r22, zzee r32) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzb(r02, r32);
        zzc(91, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final LocationAvailability zzp(String r22) {
        Parcel r02 = zza();
        r02.writeString(r22);
        Parcel r23 = zzb(34, r02);
        LocationAvailability r03 = (LocationAvailability) zzc.zza(r23, LocationAvailability.CREATOR);
        r23.recycle();
        return r03;
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzq(n r22, zzee r32) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzb(r02, r32);
        zzc(90, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzr(n r22, zzz r32) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzc(r02, r32);
        zzc(82, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final Location zzs() {
        Parcel r02 = zzb(7, zza());
        Location r12 = (Location) zzc.zza(r02, Location.CREATOR);
        r02.recycle();
        return r12;
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final InterfaceC0882q zzt(C0451f r42, zzee r52) {
        Parcel r02 = zza();
        zzc.zzb(r02, r42);
        zzc.zzb(r02, r52);
        Parcel r43 = zzb(92, r02);
        IBinder r53 = r43.readStrongBinder();
        int r03 = AbstractBinderC0881p.f10426a;
        if (r53 != null) goto L5;
        InterfaceC0882q r54 = null;
    L9:
        r43.recycle();
        return r54;
    L5:
        IInterface r12 = r53.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
        if ((r12 instanceof InterfaceC0882q) == false) goto L8;
        r54 = (InterfaceC0882q) r12;
        goto L9
    L8:
        r54 = new Y(r53, "com.google.android.gms.common.internal.ICancelToken");
        goto L9
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final InterfaceC0882q zzu(C0451f r42, zzz r52) {
        Parcel r02 = zza();
        zzc.zzb(r02, r42);
        zzc.zzc(r02, r52);
        Parcel r43 = zzb(87, r02);
        IBinder r53 = r43.readStrongBinder();
        int r03 = AbstractBinderC0881p.f10426a;
        if (r53 != null) goto L5;
        InterfaceC0882q r54 = null;
    L9:
        r43.recycle();
        return r54;
    L5:
        IInterface r12 = r53.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
        if ((r12 instanceof InterfaceC0882q) == false) goto L8;
        r54 = (InterfaceC0882q) r12;
        goto L9
    L8:
        r54 = new Y(r53, "com.google.android.gms.common.internal.ICancelToken");
        goto L9
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzv(zzei r22) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc(59, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzw(zzee r22, LocationRequest r32, InterfaceC0851k r42) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzb(r02, r32);
        zzc.zzc(r02, r42);
        zzc(88, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzx(zzee r22, InterfaceC0851k r32) {
        Parcel r02 = zza();
        zzc.zzb(r02, r22);
        zzc.zzc(r02, r32);
        zzc(89, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzy(boolean r32) {
        Parcel r02 = zza();
        int r12 = zzc.zza;
        r02.writeInt(r32 ? 1 : 0);
        zzc(12, r02);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void zzz(boolean r32, InterfaceC0851k r42) {
        Parcel r02 = zza();
        int r12 = zzc.zza;
        r02.writeInt(r32 ? 1 : 0);
        zzc.zzc(r02, r42);
        zzc(84, r02);
    }
}
