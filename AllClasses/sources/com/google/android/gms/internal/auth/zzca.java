package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: classes.dex */
final class zzca extends ContentObserver {
    public zzca(Handler r12) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r22) {
        zzcb.zzb().set(true);
    }
}
