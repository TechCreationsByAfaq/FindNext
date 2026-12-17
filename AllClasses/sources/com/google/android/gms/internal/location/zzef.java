package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzef implements Parcelable.Creator {
    public zzef() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r10) {
        int r02 = c.A(r10);
        IBinder r52 = null;
        IBinder r6 = null;
        PendingIntent r7 = null;
        String r8 = null;
        int r42 = 0;
    L4:
        if (r10.dataPosition() >= r02) goto L21;
        int r12 = r10.readInt();
        char r22 = (char) r12;
        if (r22 != 1) goto L8;
        r42 = c.u(r12, r10);
        goto L4
    L8:
        if (r22 != 2) goto L10;
        r52 = c.t(r12, r10);
        goto L4
    L10:
        if (r22 != 3) goto L12;
        r6 = c.t(r12, r10);
        goto L4
    L12:
        if (r22 != 4) goto L14;
        r7 = (PendingIntent) c.g(r10, r12, PendingIntent.CREATOR);
        goto L4
    L14:
        if (r22 != 6) goto L15;
        r8 = c.h(r12, r10);
        goto L4
    L15:
        c.z(r12, r10);
        goto L4
    L21:
        c.n(r02, r10);
        return new zzee(r42, r52, r6, r7, r8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzee[r12];
    }
}
