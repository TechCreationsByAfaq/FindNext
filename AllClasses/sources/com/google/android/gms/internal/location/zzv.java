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
import android.os.IInterface;
import com.google.android.gms.common.api.internal.InterfaceC0851k;
import com.google.android.gms.common.internal.InterfaceC0882q;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;

/* loaded from: classes.dex */
public interface zzv extends IInterface {
    @Deprecated
    void zzA(Location r12);

    void zzB(Location r12, InterfaceC0851k r22);

    void zzC(zzr r12);

    void zzD(s r12, zzab r22, String r32);

    void zzE(zzo r12);

    void zzF(zzj r12);

    @Deprecated
    void zzd(m r12, PendingIntent r22, zzt r32);

    void zze(m r12, PendingIntent r22, InterfaceC0851k r32);

    @Deprecated
    void zzf(zzem r12, zzt r22);

    void zzg(zzem r12, InterfaceC0851k r22);

    void zzh(long r12, boolean r32, PendingIntent r42);

    void zzi(A r12, PendingIntent r22, InterfaceC0851k r32);

    void zzj(C0449d r12, PendingIntent r22, InterfaceC0851k r32);

    void zzk(PendingIntent r12, InterfaceC0851k r22);

    void zzl(PendingIntent r12);

    void zzm(PendingIntent r12, v r22, InterfaceC0851k r32);

    void zzn(PendingIntent r12, InterfaceC0851k r22);

    void zzo(w r12, zzee r22);

    @Deprecated
    LocationAvailability zzp(String r12);

    void zzq(n r12, zzee r22);

    @Deprecated
    void zzr(n r12, zzz r22);

    @Deprecated
    Location zzs();

    InterfaceC0882q zzt(C0451f r12, zzee r22);

    @Deprecated
    InterfaceC0882q zzu(C0451f r12, zzz r22);

    @Deprecated
    void zzv(zzei r12);

    void zzw(zzee r12, LocationRequest r22, InterfaceC0851k r32);

    void zzx(zzee r12, InterfaceC0851k r22);

    @Deprecated
    void zzy(boolean r12);

    void zzz(boolean r12, InterfaceC0851k r22);
}
