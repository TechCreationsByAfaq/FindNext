package com.google.android.gms.internal.p002firebaseauthapi;

import java.net.URL;
import java.net.URLConnection;

/* loaded from: classes.dex */
final class zzc extends zza {
    public /* synthetic */ zzc(zzb r12) {
        this();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zza
    public final URLConnection zza(URL r12, String r22) {
        return r12.openConnection();
    }

    private zzc() {
    }
}
