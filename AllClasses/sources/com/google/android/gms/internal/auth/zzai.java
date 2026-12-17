package com.google.android.gms.internal.auth;

import android.accounts.Account;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.v;

/* loaded from: classes.dex */
final class zzai implements v {
    private static final Account zza = null;
    private final Status zzb;
    private final Account zzc;

    static {
        zza = new Account("DUMMY_NAME", "com.google");
    }

    public zzai(Status r12, Account r22) {
        this.zzb = r12;
        if (r22 != null) goto L5;
        r22 = zza;
    L5:
        this.zzc = r22;
    }

    public final Account getAccount() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.api.v
    public final Status getStatus() {
        return this.zzb;
    }
}
