package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: classes.dex */
final class zzcf extends ContentObserver {
    final /* synthetic */ zzcg zza;

    public zzcf(zzcg r12, Handler r22) {
        this.zza = r12;
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r12) {
        this.zza.zze();
    }
}
