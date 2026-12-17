package com.google.android.gms.internal.auth;

import A2.a;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.api.AbstractC0838a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.c;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import o2.AbstractC1498d;
import o2.C1496b;

/* loaded from: classes.dex */
final class zzab extends m implements zzg {
    private static final h zza = null;
    private static final AbstractC0838a zzb = null;
    private static final i zzc = null;
    private static final a zzd = null;
    private final Context zze;

    static {
        h r02 = new h();
        zza = r02;
        zzv r12 = new zzv();
        zzb = r12;
        zzc = new i("GoogleAuthService.API", r12, r02);
        zzd = new a("Auth", new String[]{"GoogleAuthServiceClient"});
    }

    public zzab(Context r7) {
        super(r7, null, zzc, e.j, l.f10309c);
        this.zze = r7;
    }

    public static /* bridge */ /* synthetic */ void zzf(Status r02, Object r12, TaskCompletionSource r22) {
        if (K2.h.T(r02, r12, r22) == true) goto L6;
        zzd.f("The task is already complete.", new Object[0]);
        return;
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zza(final zzbw r52) {
        A r02 = B.a();
        r02.f10172c = new c[]{AbstractC1498d.f14117c};
        r02.f10170a = new zzt(this, r52);
        r02.f10173d = 1513;
        return doWrite(r02.a());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzb(final C1496b r52) {
        I.h(r52, "request cannot be null.");
        A r02 = B.a();
        r02.f10172c = new c[]{AbstractC1498d.f14116b};
        r02.f10170a = new zzu(this, r52);
        r02.f10173d = 1515;
        return doWrite(r02.a());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzc(final Account r52, final String r6, final Bundle r7) {
        I.h(r52, "Account name cannot be null!");
        I.f(r6, "Scope cannot be null!");
        A r02 = B.a();
        r02.f10172c = new c[]{AbstractC1498d.f14117c};
        r02.f10170a = new zzs(this, r52, r6, r7);
        r02.f10173d = 1512;
        return doWrite(r02.a());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzd(final Account r52) {
        I.h(r52, "account cannot be null.");
        A r02 = B.a();
        r02.f10172c = new c[]{AbstractC1498d.f14116b};
        r02.f10170a = new zzr(this, r52);
        r02.f10173d = 1517;
        return doWrite(r02.a());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zze(final String r52) {
        I.h(r52, "Client package name cannot be null!");
        A r02 = B.a();
        r02.f10172c = new c[]{AbstractC1498d.f14116b};
        r02.f10170a = new zzq(this, r52);
        r02.f10173d = 1514;
        return doWrite(r02.a());
    }
}
