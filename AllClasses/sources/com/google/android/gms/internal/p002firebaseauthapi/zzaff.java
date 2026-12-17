package com.google.android.gms.internal.p002firebaseauthapi;

import android.app.Activity;
import c3.C0794f;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC0853m;
import com.google.android.gms.common.api.internal.InterfaceC0854n;
import com.google.android.gms.common.internal.I;
import i3.AbstractC1202c;
import i3.l;
import i3.t;
import j3.i;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
abstract class zzaff<ResultT, CallbackT> implements zzafq<ResultT> {
    protected final int zza;
    protected final zzafh zzb;
    protected C0794f zzc;
    protected l zzd;
    protected CallbackT zze;
    protected i zzf;
    protected zzafg<ResultT> zzg;
    protected final List<t> zzh;
    protected Executor zzi;
    protected zzahv zzj;
    protected zzahk zzk;
    protected zzagv zzl;
    protected zzaif zzm;
    protected AbstractC1202c zzn;
    protected String zzo;
    protected String zzp;
    protected zzaas zzq;
    protected zzahs zzr;
    protected zzahr zzs;
    protected zzair zzt;
    boolean zzu;

    public static class zza extends AbstractC0853m {
        private final List<t> zza;

        private zza(InterfaceC0854n r22, List<t> r32) {
            super(r22);
            this.mLifecycleFragment.c("PhoneAuthActivityStopCallback", this);
            this.zza = r32;
        }

        public static void zza(Activity r22, List<t> r32) {
            InterfaceC0854n r23 = AbstractC0853m.getFragment(r22);
            if (((zza) r23.e(zza.class, "PhoneAuthActivityStopCallback")) != null) goto L6;
            new zza(r23, r32);
            return;
        }

        @Override // com.google.android.gms.common.api.internal.AbstractC0853m
        public void onStop() {
            List<t> r02 = this.zza;
            monitor-enter(r02);
            this.zza.clear();     // Catch: Throwable -> L7
            monitor-exit(r02);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    public zzaff(int r22) {
        this.zzb = new zzafh(this);
        this.zzh = new ArrayList();
        this.zza = r22;
    }

    public final zzaff<ResultT, CallbackT> zza(CallbackT r22) {
        I.h(r22, "external callback cannot be null");
        this.zze = r22;
        return this;
    }

    public abstract void zzb();

    public final void zzb(ResultT r32) {
        this.zzu = true;
        this.zzg.zza(r32, null);
    }

    public final zzaff<ResultT, CallbackT> zza(i r22) {
        I.h(r22, "external failure callback cannot be null");
        this.zzf = r22;
        return this;
    }

    public final zzaff<ResultT, CallbackT> zza(C0794f r22) {
        I.h(r22, "firebaseApp cannot be null");
        this.zzc = r22;
        return this;
    }

    public final zzaff<ResultT, CallbackT> zza(l r22) {
        I.h(r22, "firebaseUser cannot be null");
        this.zzd = r22;
        return this;
    }

    public final zzaff<ResultT, CallbackT> zza(t r22, Activity r32, Executor r42, String r52) {
        t r23 = zzagb.zza(r52, r22, this);
        List<t> r53 = this.zzh;
        monitor-enter(r53);
        List<t> r02 = this.zzh;     // Catch: Throwable -> L10
        I.g(r23);     // Catch: Throwable -> L10
        r02.add(r23);     // Catch: Throwable -> L10
        monitor-exit(r53);     // Catch: Throwable -> L10
        if (r32 == null) goto L8;
        zza.zza(r32, this.zzh);
    L8:
        I.g(r42);
        this.zzi = r42;
        return this;
    L10:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void zza(zzaff r12) {
        r12.zzb();
        I.i("no success or failure set on method implementation", r12.zzu);
    }

    public static /* synthetic */ void zza(zzaff r02, Status r12) {
        i r03 = r02.zzf;
        if (r03 == null) goto L6;
        r03.zza(r12);
        return;
    }

    public final void zza(Status r32) {
        this.zzu = true;
        this.zzg.zza(null, r32);
    }
}
