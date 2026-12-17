package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzpj implements Parcelable.Creator {
    public zzpj() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r7) {
        int r02 = c.A(r7);
        String r12 = null;
        String r22 = null;
    L4:
        if (r7.dataPosition() >= r02) goto L12;
        int r32 = r7.readInt();
        char r42 = (char) r32;
        if (r42 != 1) goto L8;
        r12 = c.h(r32, r7);
        goto L4
    L8:
        if (r42 != 2) goto L9;
        r22 = c.h(r32, r7);
        goto L4
    L9:
        c.z(r32, r7);
        goto L4
    L12:
        c.n(r02, r7);
        return new zzow(r12, r22);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzow[r12];
    }
}
