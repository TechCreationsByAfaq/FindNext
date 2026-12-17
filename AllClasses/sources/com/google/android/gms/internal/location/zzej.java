package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzej implements Parcelable.Creator {
    public zzej() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r12) {
        int r02 = c.A(r12);
        zzeg r52 = null;
        IBinder r6 = null;
        IBinder r7 = null;
        PendingIntent r8 = null;
        IBinder r9 = null;
        String r10 = null;
        int r42 = 1;
    L4:
        if (r12.dataPosition() >= r02) goto L15;
        int r13 = r12.readInt();
        switch(((char) r13)) {
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L12;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L9;
            case 7: goto L7;
            case 8: goto L8;
            default: goto L7;
        };
    L8:
        r10 = c.h(r13, r12);
        goto L4
    L9:
        r9 = c.t(r13, r12);
        goto L4
    L10:
        r7 = c.t(r13, r12);
        goto L4
    L11:
        r8 = (PendingIntent) c.g(r12, r13, PendingIntent.CREATOR);
        goto L4
    L12:
        r6 = c.t(r13, r12);
        goto L4
    L13:
        r52 = (zzeg) c.g(r12, r13, zzeg.CREATOR);
        goto L4
    L14:
        r42 = c.u(r13, r12);
        goto L4
    L7:
        c.z(r13, r12);
        goto L4
    L15:
        c.n(r02, r12);
        return new zzei(r42, r52, r6, r7, r8, r9, r10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzei[r12];
    }
}
