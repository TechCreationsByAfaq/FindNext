package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzaiy implements Parcelable.Creator<zzaiz> {
    public zzaiy() {
    }

    @Override // android.os.Parcelable.Creator
    public final zzaiz createFromParcel(Parcel r32) {
        int r02 = c.A(r32);
    L4:
        if (r32.dataPosition() >= r02) goto L6;
        c.z(r32.readInt(), r32);
        goto L4
    L6:
        c.n(r02, r32);
        return new zzaiz();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaiz[] newArray(int r12) {
        return new zzaiz[r12];
    }
}
