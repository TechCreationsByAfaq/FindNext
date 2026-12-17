package com.google.android.gms.internal.auth;

import S0.r;
import android.util.Base64;
import android.util.Log;

/* loaded from: classes.dex */
final class zzcy extends zzdc {
    final /* synthetic */ zzhu zza;

    public zzcy(zzcz r7, String r8, Object r9, boolean r10, zzhu r11, byte[] r12) {
        this.zza = r11;
        super(r7, "getTokenRefactor__blocked_packages", r9, true, null);
    }

    @Override // com.google.android.gms.internal.auth.zzdc
    public final Object zza(Object r42) {
        return zzhr.zzk(Base64.decode((String) r42, 3));
    L4:
        StringBuilder r02 = r.v("Invalid byte[] value for ", zzc(), ": ");
        r02.append((String) r42);
        Log.e("PhenotypeFlag", r02.toString());
        return null;
    }
}
