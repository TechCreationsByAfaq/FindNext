package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzpf implements Parcelable.Creator {
    public zzpf() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r9) {
        int r02 = c.A(r9);
        String r12 = null;
        String r32 = null;
        int r42 = 0;
        String r22 = null;
    L4:
        if (r9.dataPosition() >= r02) goto L18;
        int r52 = r9.readInt();
        char r6 = (char) r52;
        if (r6 != 1) goto L8;
        r42 = c.u(r52, r9);
        goto L4
    L8:
        if (r6 != 2) goto L10;
        r12 = c.h(r52, r9);
        goto L4
    L10:
        if (r6 != 3) goto L12;
        r22 = c.h(r52, r9);
        goto L4
    L12:
        if (r6 != 4) goto L13;
        r32 = c.h(r52, r9);
        goto L4
    L13:
        c.z(r52, r9);
        goto L4
    L18:
        c.n(r02, r9);
        return new zzos(r42, r12, r22, r32);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzos[r12];
    }
}
