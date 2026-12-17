package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzk implements Parcelable.Creator {
    public zzk() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r10) {
        int r02 = c.A(r10);
        zzh r12 = null;
        IBinder r32 = null;
        IBinder r42 = null;
        int r52 = 1;
    L4:
        if (r10.dataPosition() >= r02) goto L18;
        int r6 = r10.readInt();
        char r7 = (char) r6;
        if (r7 != 1) goto L8;
        r52 = c.u(r6, r10);
        goto L4
    L8:
        if (r7 != 2) goto L10;
        r12 = (zzh) c.g(r10, r6, zzh.CREATOR);
        goto L4
    L10:
        if (r7 != 3) goto L12;
        r32 = c.t(r6, r10);
        goto L4
    L12:
        if (r7 != 4) goto L13;
        r42 = c.t(r6, r10);
        goto L4
    L13:
        c.z(r6, r10);
        goto L4
    L18:
        c.n(r02, r10);
        return new zzj(r52, r12, r32, r42);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzj[r12];
    }
}
