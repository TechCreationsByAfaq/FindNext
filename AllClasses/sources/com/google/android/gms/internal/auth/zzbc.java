package com.google.android.gms.internal.auth;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzbc implements Parcelable.Creator {
    public zzbc() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r8) {
        int r02 = c.A(r8);
        int r12 = 0;
        String r22 = null;
        PendingIntent r32 = null;
    L4:
        if (r8.dataPosition() >= r02) goto L15;
        int r42 = r8.readInt();
        char r52 = (char) r42;
        if (r52 != 1) goto L8;
        r12 = c.u(r42, r8);
        goto L4
    L8:
        if (r52 != 2) goto L10;
        r22 = c.h(r42, r8);
        goto L4
    L10:
        if (r52 != 3) goto L11;
        r32 = (PendingIntent) c.g(r8, r42, PendingIntent.CREATOR);
        goto L4
    L11:
        c.z(r42, r8);
        goto L4
    L15:
        c.n(r02, r8);
        return new zzbb(r12, r22, r32);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzbb[r12];
    }
}
