package com.google.android.gms.internal.p000authapi;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import t2.g;

/* loaded from: classes.dex */
public abstract class zbab extends zbb implements zbac {
    public zbab() {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback");
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    public final boolean zba(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L6;
        Status r13 = (Status) zbc.zba(r22, Status.CREATOR);
        g r43 = (g) zbc.zba(r22, g.CREATOR);
        zbc.zbb(r22);
        zbb(r13, r43);
        return true;
    L6:
        return false;
    }
}
