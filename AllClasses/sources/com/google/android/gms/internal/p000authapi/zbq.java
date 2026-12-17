package com.google.android.gms.internal.p000authapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.Credential;
import u4.c;

/* loaded from: classes.dex */
public final class zbq implements Parcelable.Creator {
    public zbq() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r6) {
        int r02 = c.A(r6);
        Credential r12 = null;
    L4:
        if (r6.dataPosition() >= r02) goto L9;
        int r22 = r6.readInt();
        if (((char) r22) != 1) goto L7;
        r12 = (Credential) c.g(r6, r22, Credential.CREATOR);
        goto L4
    L7:
        c.z(r22, r6);
        goto L4
    L9:
        c.n(r02, r6);
        return new zbp(r12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zbp[r12];
    }
}
