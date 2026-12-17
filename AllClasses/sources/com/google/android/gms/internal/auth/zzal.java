package com.google.android.gms.internal.auth;

import android.accounts.Account;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.K;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.t;
import p2.AbstractC1523a;

/* loaded from: classes.dex */
public final class zzal {
    private static final Status zza = null;

    static {
        zza = new Status(13, null, null, null);
    }

    public zzal() {
    }

    public static /* bridge */ /* synthetic */ Status zza() {
        return zza;
    }

    public final t addWorkAccount(p r32, String r42) {
        zzae r02 = new zzae(this, AbstractC1523a.f14871a, r32, r42);
        return ((K) r32).f10202b.doWrite(r02);
    }

    public final t removeWorkAccount(p r32, Account r42) {
        zzag r02 = new zzag(this, AbstractC1523a.f14871a, r32, r42);
        return ((K) r32).f10202b.doWrite(r02);
    }

    public final void setWorkAuthenticatorEnabled(p r12, boolean r22) {
        setWorkAuthenticatorEnabledWithResult(r12, r22);
    }

    public final t setWorkAuthenticatorEnabledWithResult(p r32, boolean r42) {
        zzac r02 = new zzac(this, AbstractC1523a.f14871a, r32, r42);
        return ((K) r32).f10202b.doWrite(r02);
    }
}
