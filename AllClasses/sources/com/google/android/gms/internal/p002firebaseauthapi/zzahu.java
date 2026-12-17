package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzahu implements Parcelable.Creator<zzahv> {
    public zzahu() {
    }

    @Override // android.os.Parcelable.Creator
    public final zzahv createFromParcel(Parcel r10) {
        int r02 = c.A(r10);
        String r32 = null;
        String r42 = null;
        Long r52 = null;
        String r6 = null;
        Long r7 = null;
    L4:
        if (r10.dataPosition() >= r02) goto L21;
        int r12 = r10.readInt();
        char r22 = (char) r12;
        if (r22 != 2) goto L8;
        r32 = c.h(r12, r10);
        goto L4
    L8:
        if (r22 != 3) goto L10;
        r42 = c.h(r12, r10);
        goto L4
    L10:
        if (r22 != 4) goto L12;
        r52 = c.x(r12, r10);
        goto L4
    L12:
        if (r22 != 5) goto L14;
        r6 = c.h(r12, r10);
        goto L4
    L14:
        if (r22 != 6) goto L15;
        r7 = c.x(r12, r10);
        goto L4
    L15:
        c.z(r12, r10);
        goto L4
    L21:
        c.n(r02, r10);
        return new zzahv(r32, r42, r52, r6, r7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzahv[] newArray(int r12) {
        return new zzahv[r12];
    }
}
