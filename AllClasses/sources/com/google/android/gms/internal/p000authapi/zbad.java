package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import t2.l;

/* loaded from: classes.dex */
public final class zbad extends zba implements IInterface {
    public zbad(IBinder r22) {
        super(r22, "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService");
    }

    public final void zbc(zbaj r22, SaveAccountLinkingTokenRequest r32) {
        Parcel r02 = zba();
        zbc.zbd(r02, r22);
        zbc.zbc(r02, r32);
        zbb(1, r02);
    }

    public final void zbd(zbal r22, l r32) {
        Parcel r02 = zba();
        zbc.zbd(r02, r22);
        zbc.zbc(r02, r32);
        zbb(2, r02);
    }
}
