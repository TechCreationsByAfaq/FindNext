package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzpd implements Parcelable.Creator {
    public zzpd() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r11) {
        int r02 = c.A(r11);
        zzou r32 = null;
        String r42 = null;
        String r52 = null;
        zzov[] r6 = null;
        zzos[] r7 = null;
        String[] r8 = null;
        zzon[] r9 = null;
    L4:
        if (r11.dataPosition() >= r02) goto L15;
        int r12 = r11.readInt();
        switch(((char) r12)) {
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L12;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L9;
            case 7: goto L8;
            default: goto L7;
        };
    L8:
        r9 = (zzon[]) c.k(r11, r12, zzon.CREATOR);
        goto L4
    L9:
        r8 = c.i(r12, r11);
        goto L4
    L10:
        r7 = (zzos[]) c.k(r11, r12, zzos.CREATOR);
        goto L4
    L11:
        r6 = (zzov[]) c.k(r11, r12, zzov.CREATOR);
        goto L4
    L12:
        r52 = c.h(r12, r11);
        goto L4
    L13:
        r42 = c.h(r12, r11);
        goto L4
    L14:
        r32 = (zzou) c.g(r11, r12, zzou.CREATOR);
        goto L4
    L7:
        c.z(r12, r11);
        goto L4
    L15:
        c.n(r02, r11);
        return new zzoq(r32, r42, r52, r6, r7, r8, r9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzoq[r12];
    }
}
