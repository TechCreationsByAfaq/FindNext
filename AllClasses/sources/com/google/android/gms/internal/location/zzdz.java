package com.google.android.gms.internal.location;

import I2.b;
import Q2.C;
import Q2.C0451f;
import Q2.C0455j;
import Q2.m;
import Q2.n;
import Q2.q;
import Q2.w;
import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.C0855o;
import com.google.android.gms.common.api.internal.C0857q;
import com.google.android.gms.common.api.internal.InterfaceC0848h;
import com.google.android.gms.common.api.internal.InterfaceC0858s;
import com.google.android.gms.common.c;
import com.google.android.gms.common.internal.AbstractC0877l;
import com.google.android.gms.common.internal.C0874i;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.InterfaceC0882q;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import r.C1590H;

/* loaded from: classes.dex */
public final class zzdz extends AbstractC0877l {
    public static final /* synthetic */ int zze = 0;
    private final C1590H zzf;
    private final C1590H zzg;
    private final C1590H zzh;
    private final C1590H zzi;

    public zzdz(Context r8, Looper r9, C0874i r10, InterfaceC0848h r11, InterfaceC0858s r12) {
        super(r8, r9, 23, r10, r11, r12);
        this.zzf = new C1590H(0);
        this.zzg = new C1590H(0);
        this.zzh = new C1590H(0);
        this.zzi = new C1590H(0);
    }

    private final boolean zzG(c r7) {
        c[] r02 = getAvailableFeatures();
        if (r02 == null) goto L18;
        int r22 = 0;
    L6:
        if (r22 >= r02.length) goto L11;
        c r32 = r02[r22];
        if (r7.f10317a.equals(r32.f10317a) == true) goto L12;
        r22 = r22 + 1;
    L12:
        if (r32 != null) goto L15;
        return false;
    L15:
        if (r32.b() < r7.b()) goto L18;
        return true;
    L11:
        r32 = null;
    L18:
        return false;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final /* synthetic */ IInterface createServiceInterface(IBinder r32) {
        if (r32 != null) goto L4;
        return null;
    L4:
        IInterface r02 = r32.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        if ((r02 instanceof zzv) == false) goto L8;
        return (zzv) r02;
    L8:
        return new zzu(r32);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final c[] getApiFeatures() {
        return C.f5766i;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 11717000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getStartServiceAction() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final void onConnectionSuspended(int r22) {
        super.onConnectionSuspended(r22);
        C1590H r23 = this.zzf;
        monitor-enter(r23);
        this.zzf.clear();     // Catch: Throwable -> L21
        monitor-exit(r23);     // Catch: Throwable -> L21
        C1590H r02 = this.zzg;
        monitor-enter(r02);
        this.zzg.clear();     // Catch: Throwable -> L18
        monitor-exit(r02);     // Catch: Throwable -> L18
        C1590H r24 = this.zzh;
        monitor-enter(r24);
        this.zzh.clear();     // Catch: Throwable -> L15
        monitor-exit(r24);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L18:
        th = move-exception;
        throw th;
    L21:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final boolean usesClientTelemetry() {
        return true;
    }

    public final void zzA(Location r42, TaskCompletionSource r52) {
        if (zzG(C.f5763e) == false) goto L6;
        ((zzv) getService()).zzB(r42, new zzdj(null, r52));
        return;
    L6:
        ((zzv) getService()).zzA(r42);
        r52.setResult(null);
    }

    public final void zzB(TaskCompletionSource r42) {
        ((zzv) getService()).zzC(new zzdn(null, r42));
    }

    public final void zzC(C0857q r6, C0455j r7, TaskCompletionSource r8) {
        C0855o r02 = r6.f10296c;
        Objects.requireNonNull(r02);
        C1590H r12 = this.zzh;
        monitor-enter(r12);
        zzdq r22 = (zzdq) this.zzh.get(r02);     // Catch: Throwable -> L7
        if (r22 != null) goto L9;
        r22 = new zzdq(r6);     // Catch: Throwable -> L7
        this.zzh.put(r02, r22);     // Catch: Throwable -> L7
    L10:
        ((zzv) getService()).zzF(new zzj(1, new zzh(r7, zzh.zza, null), r22, new zzdn(null, r8)));     // Catch: Throwable -> L7
        monitor-exit(r12);     // Catch: Throwable -> L7
        return;
    L9:
        r22.zzc(r6);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzD(C0855o r6, TaskCompletionSource r7) {
        C1590H r02 = this.zzh;
        monitor-enter(r02);
        zzdq r62 = (zzdq) this.zzh.remove(r6);     // Catch: Throwable -> L9
        if (r62 != null) goto L11;
        r7.setResult(Boolean.FALSE);     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return;
    L11:
        r62.zze();     // Catch: Throwable -> L9
        ((zzv) getService()).zzF(new zzj(2, null, r62, new zzdn(Boolean.TRUE, r7)));     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final void zzE(m r42, PendingIntent r52, TaskCompletionSource r6) {
        if (zzG(C.f5765h) == false) goto L6;
        ((zzv) getService()).zze(r42, r52, new zzdj(null, r6));
        return;
    L6:
        ((zzv) getService()).zzd(r42, r52, new zzdg(r6));
    }

    public final void zzF(zzem r42, TaskCompletionSource r52) {
        if (zzG(C.f5765h) == false) goto L6;
        ((zzv) getService()).zzg(r42, new zzdj(null, r52));
        return;
    L6:
        ((zzv) getService()).zzf(r42, new zzdg(r52));
    }

    public final void zzp(w r8, TaskCompletionSource r9) {
        if (zzG(C.f5764f) == false) goto L6;
        ((zzv) getService()).zzo(r8, new zzee(5, null, new zzdl(r9), null, null));
        return;
    L6:
        r9.setResult(((zzv) getService()).zzp(getContext().getPackageName()));
    }

    public final void zzq(n r32, TaskCompletionSource r42) {
        if (zzG(C.f5764f) == false) goto L7;
        ((zzv) getService()).zzq(r32, zzee.zzd(new zzdk(r42)));
        return;
    L7:
        if (zzG(C.f5761c) == false) goto L10;
        ((zzv) getService()).zzr(r32, new zzdk(r42));
        return;
    L10:
        r42.setResult(((zzv) getService()).zzs());
    }

    public final void zzr(C0451f r12, CancellationToken r13, final TaskCompletionSource r14) {
        if (zzG(C.f5764f) == false) goto L9;
        final InterfaceC0882q r122 = ((zzv) getService()).zzt(r12, zzee.zzd(new zzdk(r14)));
        if (r13 == null) goto L31;
        r13.onCanceledRequested(new zzed(r122));
        return;
    L31:
        return;
    L9:
        if (zzG(C.f5760b) == false) goto L14;
        final InterfaceC0882q r123 = ((zzv) getService()).zzu(r12, new zzdk(r14));
        if (r13 == null) goto L32;
        r13.onCanceledRequested(new zzeb(r123));
        return;
    L32:
        return;
    L14:
        C0857q r22 = b.w(new zzdh(this, r14), "GetCurrentLocation", zzfc.zza());
        final C0855o r32 = r22.f10296c;
        Objects.requireNonNull(r32);
        zzdi r42 = new zzdi(this, r22, r14);
        TaskCompletionSource r23 = new TaskCompletionSource();
        q r52 = new q(r12.f5781c, 0);
        r52.f5811c = 0;
        long r9 = r12.f5782d;
        if (r9 <= 0) goto L17;
        boolean r6 = true;
    L18:
        I.a("durationMillis must be greater than 0", r6);
        r52.f5813e = r9;
        r52.b(r12.f5780b);
        r52.c(r12.f5779a);
        r52.f5818l = r12.f5783e;
        int r62 = r12.f5784f;
        if (r62 == 0) goto L26;
        if (r62 == 1) goto L26;
        int r7 = 2;
        if (r62 != 2) goto L24;
        boolean r8 = true;
    L27:
        I.c(r8, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", new Object[]{Integer.valueOf(r7)});
        r52.f5817k = r62;
        r52.f5815h = true;
        r52.f5819m = r12.f5785l;
        zzt(r42, r52.a(), r23);
        r23.getTask().addOnCompleteListener(new zzea(r14));
        if (r13 == null) goto L33;
        r13.onCanceledRequested(new zzec(this, r32));
        return;
    L33:
        return;
    L24:
        r8 = false;
    L25:
        r7 = r62;
    L26:
        r8 = true;
        goto L25
    L17:
        r6 = false;
        goto L18
    }

    public final void zzs(zzdr r18, LocationRequest r19, TaskCompletionSource r20) {
        C0857q r32 = r18.zza();
        C0855o r42 = r32.f10296c;
        Objects.requireNonNull(r42);
        boolean r52 = zzG(C.f5764f);
        C1590H r6 = this.zzf;
        monitor-enter(r6);
        zzdy r7 = (zzdy) this.zzf.get(r42);     // Catch: Throwable -> L9
        if (r7 == null) goto L11;
        if (r52 == true) goto L11;
        r7.zzc(r32);     // Catch: Throwable -> L9
        zzdy r12 = r7;
        r7 = null;
    L12:
        if (r52 == false) goto L14;
        ((zzv) getService()).zzw(zzee.zza(r7, r12, r42.a()), r19, new zzdj(null, r20));     // Catch: Throwable -> L9
    L15:
        monitor-exit(r6);     // Catch: Throwable -> L9
        return;
    L14:
        ((zzv) getService()).zzv(new zzei(1, zzeg.zza(null, r19), r12, null, null, new zzdo(r20, r12), r42.a()));     // Catch: Throwable -> L9
    L11:
        zzdy r33 = new zzdy(r18);     // Catch: Throwable -> L9
        this.zzf.put(r42, r33);     // Catch: Throwable -> L9
        r12 = r33;
    L9:
        th = move-exception;
        throw th;
    }

    public final void zzt(zzdr r18, LocationRequest r19, TaskCompletionSource r20) {
        C0857q r32 = r18.zza();
        C0855o r42 = r32.f10296c;
        Objects.requireNonNull(r42);
        boolean r52 = zzG(C.f5764f);
        C1590H r6 = this.zzg;
        monitor-enter(r6);
        zzdv r7 = (zzdv) this.zzg.get(r42);     // Catch: Throwable -> L9
        if (r7 == null) goto L11;
        if (r52 == true) goto L11;
        r7.zzc(r32);     // Catch: Throwable -> L9
        zzdv r13 = r7;
        r7 = null;
    L12:
        if (r52 == false) goto L14;
        ((zzv) getService()).zzw(zzee.zzb(r7, r13, r42.a()), r19, new zzdj(null, r20));     // Catch: Throwable -> L9
    L15:
        monitor-exit(r6);     // Catch: Throwable -> L9
        return;
    L14:
        ((zzv) getService()).zzv(new zzei(1, zzeg.zza(null, r19), null, r13, null, new zzdd(r20, r13), r42.a()));     // Catch: Throwable -> L9
    L11:
        zzdv r33 = new zzdv(r18);     // Catch: Throwable -> L9
        this.zzg.put(r42, r33);     // Catch: Throwable -> L9
        r13 = r33;
    L9:
        th = move-exception;
        throw th;
    }

    public final void zzu(PendingIntent r11, LocationRequest r12, TaskCompletionSource r13) {
        if (zzG(C.f5764f) == false) goto L6;
        ((zzv) getService()).zzw(zzee.zzc(r11), r12, new zzdj(null, r13));
        return;
    L6:
        zzv r02 = (zzv) getService();
        zzeg r42 = zzeg.zza(null, r12);
        zzdn r8 = new zzdn(null, r13);
        int r132 = r11.hashCode();
        StringBuilder r22 = new StringBuilder(String.valueOf(r132).length() + 14);
        r22.append("PendingIntent@");
        r22.append(r132);
        r02.zzv(new zzei(1, r42, null, null, r11, r8, r22.toString()));
    }

    public final void zzv(C0855o r10, boolean r11, TaskCompletionSource r12) {
        C1590H r02 = this.zzf;
        monitor-enter(r02);
        zzdy r42 = (zzdy) this.zzf.remove(r10);     // Catch: Throwable -> L9
        if (r42 != null) goto L11;
        r12.setResult(Boolean.FALSE);     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return;
    L11:
        r42.zzf();     // Catch: Throwable -> L9
        if (r11 == true) goto L14;
        r12.setResult(Boolean.TRUE);     // Catch: Throwable -> L9
    L18:
        monitor-exit(r02);     // Catch: Throwable -> L9
        return;
    L14:
        if (zzG(C.f5764f) == false) goto L16;
        zzv r102 = (zzv) getService();     // Catch: Throwable -> L9
        int r13 = System.identityHashCode(r42);     // Catch: Throwable -> L9
        StringBuilder r32 = new StringBuilder(String.valueOf(r13).length() + 18);     // Catch: Throwable -> L9
        r32.append("ILocationListener@");     // Catch: Throwable -> L9
        r32.append(r13);     // Catch: Throwable -> L9
        r102.zzx(zzee.zza(null, r42, r32.toString()), new zzdj(Boolean.TRUE, r12));     // Catch: Throwable -> L9
        goto L18
    L16:
        ((zzv) getService()).zzv(new zzei(2, null, r42, null, null, new zzdn(Boolean.TRUE, r12), null));     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public final void zzw(C0855o r10, boolean r11, TaskCompletionSource r12) {
        C1590H r02 = this.zzg;
        monitor-enter(r02);
        zzdv r52 = (zzdv) this.zzg.remove(r10);     // Catch: Throwable -> L9
        if (r52 != null) goto L11;
        r12.setResult(Boolean.FALSE);     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return;
    L11:
        r52.zzg();     // Catch: Throwable -> L9
        if (r11 == true) goto L14;
        r12.setResult(Boolean.TRUE);     // Catch: Throwable -> L9
    L18:
        monitor-exit(r02);     // Catch: Throwable -> L9
        return;
    L14:
        if (zzG(C.f5764f) == false) goto L16;
        zzv r102 = (zzv) getService();     // Catch: Throwable -> L9
        int r13 = System.identityHashCode(r52);     // Catch: Throwable -> L9
        StringBuilder r32 = new StringBuilder(String.valueOf(r13).length() + 18);     // Catch: Throwable -> L9
        r32.append("ILocationCallback@");     // Catch: Throwable -> L9
        r32.append(r13);     // Catch: Throwable -> L9
        r102.zzx(zzee.zzb(null, r52, r32.toString()), new zzdj(Boolean.TRUE, r12));     // Catch: Throwable -> L9
        goto L18
    L16:
        ((zzv) getService()).zzv(new zzei(2, null, null, r52, null, new zzdn(Boolean.TRUE, r12), null));     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public final void zzx(PendingIntent r10, TaskCompletionSource r11, Object r12) {
        if (zzG(C.f5764f) == false) goto L6;
        ((zzv) getService()).zzx(zzee.zzc(r10), new zzdj(null, r11));
        return;
    L6:
        ((zzv) getService()).zzv(new zzei(2, null, null, null, r10, new zzdn(null, r11), null));
    }

    public final void zzy(TaskCompletionSource r52) {
        if (zzG(C.f5762d) == false) goto L6;
        ((zzv) getService()).zzz(true, new zzdj(null, r52));
        return;
    L6:
        ((zzv) getService()).zzy(true);
        r52.setResult(null);
    }

    public final void zzz(TaskCompletionSource r52) {
        if (zzG(C.f5762d) == false) goto L6;
        ((zzv) getService()).zzz(false, new zzdj(Boolean.TRUE, r52));
        return;
    L6:
        ((zzv) getService()).zzy(false);
        r52.setResult(Boolean.TRUE);
    }
}
