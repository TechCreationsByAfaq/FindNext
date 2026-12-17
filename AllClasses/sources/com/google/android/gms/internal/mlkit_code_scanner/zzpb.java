package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzpb implements Parcelable.Creator {
    public zzpb() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r13) {
        int r02 = c.A(r13);
        String r11 = null;
        int r42 = 0;
        int r52 = 0;
        int r6 = 0;
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
        boolean r10 = false;
    L4:
        if (r13.dataPosition() >= r02) goto L16;
        int r12 = r13.readInt();
        switch(((char) r12)) {
            case 1: goto L15;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L8;
            default: goto L7;
        };
    L8:
        r11 = c.h(r12, r13);
        goto L4
    L9:
        r10 = c.p(r12, r13);
        goto L4
    L10:
        r9 = c.u(r12, r13);
        goto L4
    L11:
        r8 = c.u(r12, r13);
        goto L4
    L12:
        r7 = c.u(r12, r13);
        goto L4
    L13:
        r6 = c.u(r12, r13);
        goto L4
    L14:
        r52 = c.u(r12, r13);
        goto L4
    L15:
        r42 = c.u(r12, r13);
        goto L4
    L7:
        c.z(r12, r13);
        goto L4
    L16:
        c.n(r02, r13);
        return new zzoo(r42, r52, r6, r7, r8, r9, r10, r11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzoo[r12];
    }
}
