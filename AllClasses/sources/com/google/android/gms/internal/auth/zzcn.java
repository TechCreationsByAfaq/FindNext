package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: classes.dex */
final class zzcn extends ContentObserver {
    public zzcn(zzco r12, Handler r22) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r12) {
        zzdc.zzd();
    }
}
