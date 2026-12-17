package com.google.android.gms.internal.auth;

import S0.r;
import android.util.Log;

/* loaded from: classes.dex */
final class zzcv extends zzdc {
    public zzcv(zzcz r7, String r8, Long r9, boolean r10) {
        super(r7, r8, r9, true, null);
    }

    @Override // com.google.android.gms.internal.auth.zzdc
    public final /* bridge */ /* synthetic */ Object zza(Object r42) {
        return Long.valueOf(Long.parseLong((String) r42));
    L4:
        StringBuilder r02 = r.v("Invalid long value for ", zzc(), ": ");
        r02.append((String) r42);
        Log.e("PhenotypeFlag", r02.toString());
        return null;
    }
}
