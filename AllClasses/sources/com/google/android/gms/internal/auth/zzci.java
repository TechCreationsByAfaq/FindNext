package com.google.android.gms.internal.auth;

import android.net.Uri;
import r.C1590H;

/* loaded from: classes.dex */
public final class zzci {
    private final C1590H zza;

    public zzci(C1590H r12) {
        this.zza = r12;
    }

    public final String zza(Uri r12, String r22, String r32, String r42) {
        if (r12 == null) goto L9;
        String r13 = r12.toString();
        C1590H r14 = (C1590H) this.zza.get(r13);
        if (r14 != null) goto L8;
        return null;
    L8:
        return (String) r14.get("".concat(String.valueOf(r42)));
    L9:
        return null;
    }
}
