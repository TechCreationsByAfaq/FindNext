package com.google.android.gms.internal.auth;

import S0.r;
import android.util.Log;

/* loaded from: classes.dex */
final class zzcw extends zzdc {
    public zzcw(zzcz r7, String r8, Boolean r9, boolean r10) {
        super(r7, r8, r9, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.zzdc
    public final /* bridge */ /* synthetic */ Object zza(Object r42) {
        if (zzcb.zzc.matcher(r42).matches() == false) goto L6;
        return Boolean.TRUE;
    L6:
        if (zzcb.zzd.matcher(r42).matches() == true) goto L11;
        StringBuilder r02 = r.v("Invalid boolean value for ", zzc(), ": ");
        r02.append((String) r42);
        Log.e("PhenotypeFlag", r02.toString());
        return null;
    L11:
        return Boolean.FALSE;
    }
}
