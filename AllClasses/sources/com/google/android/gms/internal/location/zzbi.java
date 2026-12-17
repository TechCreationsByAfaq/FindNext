package com.google.android.gms.internal.location;

import I2.b;
import Q2.C;
import Q2.C0451f;
import Q2.C0455j;
import Q2.InterfaceC0454i;
import Q2.n;
import Q2.o;
import Q2.p;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.os.WorkSource;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.api.internal.C0857q;
import com.google.android.gms.common.api.internal.C0860u;
import com.google.android.gms.common.api.internal.C0861v;
import com.google.android.gms.common.api.internal.InterfaceC0862w;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.c;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zzbi extends m implements FusedLocationProviderClient {
    static final h zza = null;
    public static final i zzb = null;
    private static final Object zzc = null;
    private static Object zzd;

    static {
        h r02 = new h();
        zza = r02;
        zzb = new i("LocationServices.API", new zzbf(), r02);
        zzc = new Object();
    }

    public zzbi(Activity r7) {
        super(r7, r7, zzb, e.j, l.f10309c);
    }

    private final Task zza(final LocationRequest r32, C0857q r42) {
        final zzbh r02 = new zzbh(this, r42, zzcd.zza);
        InterfaceC0862w r12 = new zzbt(r02, r32);
        C0860u r33 = C0861v.a();
        r33.f10300a = r12;
        r33.f10301b = r02;
        r33.f10302c = r42;
        r33.f10304e = 2435;
        return doRegisterEventListener(r33.a());
    }

    private final Task zzb(final LocationRequest r32, C0857q r42) {
        final zzbh r02 = new zzbh(this, r42, zzbz.zza);
        InterfaceC0862w r12 = new zzbu(r02, r32);
        C0860u r33 = C0861v.a();
        r33.f10300a = r12;
        r33.f10301b = r02;
        r33.f10302c = r42;
        r33.f10304e = 2436;
        return doRegisterEventListener(r33.a());
    }

    private final Task zzc(final C0455j r32, final C0857q r42) {
        InterfaceC0862w r02 = new zzbm(r42, r32);
        InterfaceC0862w r33 = new zzbn(r42);
        C0860u r12 = C0861v.a();
        r12.f10300a = r02;
        r12.f10301b = r33;
        r12.f10302c = r42;
        r12.f10304e = 2434;
        return doRegisterEventListener(r12.a());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> flushLocations() {
        A r02 = B.a();
        r02.f10170a = zzca.zza;
        r02.f10173d = 2422;
        return doWrite(r02.a());
    }

    @Override // com.google.android.gms.common.api.m
    public final String getApiFallbackAttributionTag(Context r12) {
        return null;
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Location> getCurrentLocation(int r13, CancellationToken r14) {
        C.b(r13);
        C0451f r11 = new C0451f(10000, 0, r13, Long.MAX_VALUE, false, 0, new WorkSource(null), null);
        if (r14 == null) goto L5;
        I.a("cancellationToken may not be already canceled", !r14.isCancellationRequested());
    L5:
        A r132 = B.a();
        r132.f10170a = new zzbp(r11, r14);
        r132.f10173d = 2415;
        Task<Location> r133 = doRead(r132.a());
        if (r14 == null) goto L9;
        TaskCompletionSource r02 = new TaskCompletionSource(r14);
        r133.continueWith(new zzbq(r02));
        return r02.getTask();
    L9:
        return r133;
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Location> getLastLocation() {
        A r02 = B.a();
        r02.f10170a = zzby.zza;
        r02.f10173d = 2414;
        return doRead(r02.a());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<LocationAvailability> getLocationAvailability() {
        A r02 = B.a();
        r02.f10170a = zzbr.zza;
        r02.f10173d = 2416;
        return doRead(r02.a());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> removeDeviceOrientationUpdates(InterfaceC0454i r32) {
        return doUnregisterEventListener(b.x(r32, InterfaceC0454i.class.getSimpleName()), 2440).continueWith(zzcg.zza, zzbo.zza);
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> removeLocationUpdates(final PendingIntent r32) {
        A r02 = B.a();
        r02.f10170a = new zzbx(r32);
        r02.f10173d = 2418;
        return doWrite(r02.a());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> requestDeviceOrientationUpdates(C0455j r22, InterfaceC0454i r32, Looper r42) {
        if (r42 != null) goto L5;
        r42 = Looper.myLooper();
        I.h(r42, "invalid null looper");
    L5:
        return zzc(r22, b.v(r42, r32, InterfaceC0454i.class.getSimpleName()));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> requestLocationUpdates(final LocationRequest r32, final PendingIntent r42) {
        A r02 = B.a();
        r02.f10170a = new zzbs(r42, r32);
        r02.f10173d = 2417;
        return doWrite(r02.a());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> setMockLocation(final Location r32) {
        if (r32 == null) goto L4;
        boolean r02 = true;
    L5:
        I.b(r02);
        A r03 = B.a();
        r03.f10170a = new zzbl(r32);
        r03.f10173d = 2421;
        return doWrite(r03.a());
    L4:
        r02 = false;
        goto L5
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> setMockMode(boolean r6) {
        Object r02 = zzc;
        monitor-enter(r02);
        if (r6 == true) goto L7;
        Object r62 = zzd;     // Catch: Throwable -> L11
        if (r62 == null) goto L18;
        zzd = null;     // Catch: Throwable -> L11
        Task r63 = doUnregisterEventListener(b.x(r62, "Object"), 2420).continueWith(zzcf.zza, zzbk.zza);     // Catch: Throwable -> L11
        monitor-exit(r02);     // Catch: Throwable -> L11
        return r63;
    L18:
        monitor-exit(r02);     // Catch: Throwable -> L11
        return Tasks.forResult(null);
    L7:
        if (zzd != null) goto L18;
        Object r64 = new Object();     // Catch: Throwable -> L11
        zzd = r64;     // Catch: Throwable -> L11
        C0860u r12 = C0861v.a();     // Catch: Throwable -> L11
        r12.f10300a = zzcb.zza;     // Catch: Throwable -> L11
        r12.f10301b = zzcc.zza;     // Catch: Throwable -> L11
        r12.f10302c = b.v(Looper.getMainLooper(), r64, "Object");     // Catch: Throwable -> L11
        r12.f10304e = 2420;     // Catch: Throwable -> L11
        Task<Void> r65 = doRegisterEventListener(r12.a());     // Catch: Throwable -> L11
        monitor-exit(r02);     // Catch: Throwable -> L11
        return r65;
    L11:
        th = move-exception;
        throw th;
    }

    public zzbi(Context r7) {
        super(r7, null, zzb, e.j, l.f10309c);
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Location> getLastLocation(final n r42) {
        A r02 = B.a();
        r02.f10170a = new zzbj(r42);
        r02.f10173d = 2414;
        r02.f10172c = new c[]{C.f5761c};
        return doRead(r02.a());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> removeLocationUpdates(o r32) {
        return doUnregisterEventListener(b.x(r32, o.class.getSimpleName()), 2418).continueWith(zzce.zza, zzbw.zza);
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> requestDeviceOrientationUpdates(C0455j r22, Executor r32, InterfaceC0454i r42) {
        return zzc(r22, b.w(r42, InterfaceC0454i.class.getSimpleName(), r32));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> requestLocationUpdates(LocationRequest r22, o r32, Looper r42) {
        if (r42 != null) goto L5;
        r42 = Looper.myLooper();
        I.h(r42, "invalid null looper");
    L5:
        return zzb(r22, b.v(r42, r32, o.class.getSimpleName()));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> removeLocationUpdates(p r32) {
        return doUnregisterEventListener(b.x(r32, p.class.getSimpleName()), 2418).continueWith(zzch.zza, zzbv.zza);
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> requestLocationUpdates(LocationRequest r22, p r32, Looper r42) {
        if (r42 != null) goto L5;
        r42 = Looper.myLooper();
        I.h(r42, "invalid null looper");
    L5:
        return zza(r22, b.v(r42, r32, p.class.getSimpleName()));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Location> getCurrentLocation(C0451f r32, CancellationToken r42) {
        if (r42 == null) goto L4;
        I.a("cancellationToken may not be already canceled", !r42.isCancellationRequested());
    L4:
        A r02 = B.a();
        r02.f10170a = new zzbp(r32, r42);
        r02.f10173d = 2415;
        Task<Location> r33 = doRead(r02.a());
        if (r42 == null) goto L8;
        TaskCompletionSource r03 = new TaskCompletionSource(r42);
        r33.continueWith(new zzbq(r03));
        return r03.getTask();
    L8:
        return r33;
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> requestLocationUpdates(LocationRequest r22, Executor r32, o r42) {
        return zzb(r22, b.w(r42, o.class.getSimpleName(), r32));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task<Void> requestLocationUpdates(LocationRequest r22, Executor r32, p r42) {
        return zza(r22, b.w(r42, p.class.getSimpleName(), r32));
    }
}
