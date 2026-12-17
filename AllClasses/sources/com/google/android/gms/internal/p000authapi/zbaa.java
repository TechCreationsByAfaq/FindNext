package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;

/* loaded from: classes.dex */
public final class zbaa extends zba implements IInterface {
    public zbaa(IBinder r22) {
        super(r22, "com.google.android.gms.auth.api.identity.internal.IAuthorizationService");
    }

    public final void zbc(zbz r22, AuthorizationRequest r32) {
        Parcel r02 = zba();
        zbc.zbd(r02, r22);
        zbc.zbc(r02, r32);
        zbb(1, r02);
    }
}
