package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import u4.c;

/* loaded from: classes.dex */
public final class zzf implements Parcelable.Creator {
    public zzf() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r11) {
        int r02 = c.A(r11);
        String r52 = null;
        String r6 = null;
        String r7 = null;
        ArrayList r8 = null;
        zze r9 = null;
        int r42 = 0;
    L4:
        if (r11.dataPosition() >= r02) goto L24;
        int r12 = r11.readInt();
        char r22 = (char) r12;
        if (r22 != 1) goto L8;
        r42 = c.u(r12, r11);
        goto L4
    L8:
        if (r22 != 3) goto L10;
        r52 = c.h(r12, r11);
        goto L4
    L10:
        if (r22 != 4) goto L12;
        r6 = c.h(r12, r11);
        goto L4
    L12:
        if (r22 != 6) goto L14;
        r7 = c.h(r12, r11);
        goto L4
    L14:
        if (r22 != 7) goto L16;
        r9 = (zze) c.g(r11, r12, zze.CREATOR);
        goto L4
    L16:
        if (r22 != '\b') goto L17;
        r8 = c.l(r11, r12, com.google.android.gms.common.c.CREATOR);
        goto L4
    L17:
        c.z(r12, r11);
        goto L4
    L24:
        c.n(r02, r11);
        return new zze(r42, r52, r6, r7, r8, r9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zze[r12];
    }
}
