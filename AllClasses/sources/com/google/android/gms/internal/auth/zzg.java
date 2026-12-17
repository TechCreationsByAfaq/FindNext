package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import com.google.android.gms.common.api.internal.C0842b;
import com.google.android.gms.common.api.q;
import com.google.android.gms.tasks.Task;
import o2.C1496b;

/* loaded from: classes.dex */
public interface zzg extends q {
    @Override // com.google.android.gms.common.api.q
    /* synthetic */ C0842b getApiKey();

    Task zza(zzbw r12);

    Task zzb(C1496b r12);

    Task zzc(Account r12, String r22, Bundle r32);

    Task zzd(Account r12);

    Task zze(String r12);
}
