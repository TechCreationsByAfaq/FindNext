package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzpc implements Parcelable.Creator {
    public zzpc() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r11) {
        int r02 = c.A(r11);
        String r32 = null;
        String r42 = null;
        String r52 = null;
        String r6 = null;
        String r7 = null;
        zzoo r8 = null;
        zzoo r9 = null;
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
        r9 = (zzoo) c.g(r11, r12, zzoo.CREATOR);
        goto L4
    L9:
        r8 = (zzoo) c.g(r11, r12, zzoo.CREATOR);
        goto L4
    L10:
        r7 = c.h(r12, r11);
        goto L4
    L11:
        r6 = c.h(r12, r11);
        goto L4
    L12:
        r52 = c.h(r12, r11);
        goto L4
    L13:
        r42 = c.h(r12, r11);
        goto L4
    L14:
        r32 = c.h(r12, r11);
        goto L4
    L7:
        c.z(r12, r11);
        goto L4
    L15:
        c.n(r02, r11);
        return new zzop(r32, r42, r52, r6, r7, r8, r9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzop[r12];
    }
}
