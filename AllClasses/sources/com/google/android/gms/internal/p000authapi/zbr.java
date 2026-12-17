package com.google.android.gms.internal.p000authapi;

import android.os.Parcel;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class zbr extends zbb implements zbs {
    public zbr() {
        super("com.google.android.gms.auth.api.credentials.internal.ICredentialsCallbacks");
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    public final boolean zba(int r22, Parcel r32, Parcel r42, int r52) {
        if (r22 != 1) goto L5;
        Status r23 = (Status) zbc.zba(r32, Status.CREATOR);
        Credential r02 = (Credential) zbc.zba(r32, Credential.CREATOR);
        zbc.zbb(r32);
        zbb(r23, r02);
    L13:
        r42.writeNoException();
        return true;
    L5:
        if (r22 != 2) goto L7;
        Status r24 = (Status) zbc.zba(r32, Status.CREATOR);
        zbc.zbb(r32);
        zbc(r24);
        goto L13
    L7:
        if (r22 == 3) goto L10;
        return false;
    L10:
        Status r25 = (Status) zbc.zba(r32, Status.CREATOR);
        String r03 = r32.readString();
        zbc.zbb(r32);
        zbd(r25, r03);
        goto L13
    }
}
