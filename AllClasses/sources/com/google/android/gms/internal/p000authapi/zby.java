package com.google.android.gms.internal.p000authapi;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import t2.C1710a;

/* loaded from: classes.dex */
public abstract class zby extends zbb implements zbz {
    public zby() {
        super("com.google.android.gms.auth.api.identity.internal.IAuthorizationCallback");
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    public final boolean zba(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L6;
        Status r13 = (Status) zbc.zba(r22, Status.CREATOR);
        C1710a r43 = (C1710a) zbc.zba(r22, C1710a.CREATOR);
        zbc.zbb(r22);
        zbb(r13, r43);
        return true;
    L6:
        return false;
    }
}
