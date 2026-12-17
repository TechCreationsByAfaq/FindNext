package com.google.android.gms.internal.location;

import Q2.C0455j;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0872g;
import java.util.List;
import u4.c;

/* loaded from: classes.dex */
public final class zzi implements Parcelable.Creator {
    public zzi() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r8) {
        int r02 = c.A(r8);
        C0455j r12 = zzh.zzb;
        List r22 = zzh.zza;
        String r32 = null;
    L4:
        if (r8.dataPosition() >= r02) goto L15;
        int r42 = r8.readInt();
        char r52 = (char) r42;
        if (r52 != 1) goto L8;
        r12 = (C0455j) c.g(r8, r42, C0455j.CREATOR);
        goto L4
    L8:
        if (r52 != 2) goto L10;
        r22 = c.l(r8, r42, C0872g.CREATOR);
        goto L4
    L10:
        if (r52 != 3) goto L11;
        r32 = c.h(r42, r8);
        goto L4
    L11:
        c.z(r42, r8);
        goto L4
    L15:
        c.n(r02, r8);
        return new zzh(r12, r22, r32);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzh[r12];
    }
}
