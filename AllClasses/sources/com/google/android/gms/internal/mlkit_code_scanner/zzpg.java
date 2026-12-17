package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzpg implements Parcelable.Creator {
    public zzpg() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r9) {
        int r02 = c.A(r9);
        double r12 = 0.0d;
        double r32 = 0.0d;
    L4:
        if (r9.dataPosition() >= r02) goto L12;
        int r52 = r9.readInt();
        char r6 = (char) r52;
        if (r6 != 1) goto L8;
        r12 = c.q(r52, r9);
        goto L4
    L8:
        if (r6 != 2) goto L9;
        r32 = c.q(r52, r9);
        goto L4
    L9:
        c.z(r52, r9);
        goto L4
    L12:
        c.n(r02, r9);
        return new zzot(r12, r32);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzot[r12];
    }
}
