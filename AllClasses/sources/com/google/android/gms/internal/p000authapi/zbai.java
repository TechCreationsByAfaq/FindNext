package com.google.android.gms.internal.p000authapi;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import t2.k;

/* loaded from: classes.dex */
public abstract class zbai extends zbb implements zbaj {
    public zbai() {
        super("com.google.android.gms.auth.api.identity.internal.ISaveAccountLinkingTokenCallback");
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    public final boolean zba(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L6;
        Status r13 = (Status) zbc.zba(r22, Status.CREATOR);
        k r43 = (k) zbc.zba(r22, k.CREATOR);
        zbc.zbb(r22);
        zbb(r13, r43);
        return true;
    L6:
        return false;
    }
}
