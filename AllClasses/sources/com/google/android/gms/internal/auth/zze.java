package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public abstract class zze extends zzb implements zzf {
    public static zzf zzb(IBinder r22) {
        if (r22 != null) goto L5;
        return null;
    L5:
        IInterface r02 = r22.queryLocalInterface("com.google.android.auth.IAuthManagerService");
        if ((r02 instanceof zzf) == false) goto L10;
        return (zzf) r02;
    L10:
        return new zzd(r22);
    }
}
